// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class lkf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lkf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        rmf rmfVar = (rmf) this.b;
        synchronized (rmfVar) {
            SparseArray sparseArray = rmfVar.e;
            kqf kqfVar = (kqf) sparseArray.get(i);
            if (kqfVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            rmfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                kqfVar.c(new e50("Not supported by GmsCore", null));
                return true;
            }
            switch (kqfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        kqfVar.b(null);
                        return true;
                    }
                    kqfVar.c(new e50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    kqfVar.b(bundle);
                    return true;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                return a(message);
            default:
                int i = message.what;
                if (i == 0) {
                    pof pofVar = (pof) this.b;
                    synchronized (pofVar.a) {
                        dif difVar = (dif) message.obj;
                        nkf nkfVar = (nkf) pofVar.a.get(difVar);
                        if (nkfVar != null && nkfVar.a.isEmpty()) {
                            if (nkfVar.c) {
                                dif difVar2 = nkfVar.e;
                                pof pofVar2 = nkfVar.h;
                                pofVar2.c.removeMessages(1, difVar2);
                                pofVar2.d.X(pofVar2.b, nkfVar);
                                nkfVar.c = false;
                                nkfVar.b = (byte) 2;
                            }
                            pofVar.a.remove(difVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    pof pofVar3 = (pof) this.b;
                    synchronized (pofVar3.a) {
                        dif difVar3 = (dif) message.obj;
                        nkf nkfVar2 = (nkf) pofVar3.a.get(difVar3);
                        if (nkfVar2 != null && nkfVar2.b == 3) {
                            String valueOf = String.valueOf(difVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = nkfVar2.f;
                            if (componentName == null) {
                                difVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = difVar3.b;
                                z6f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            nkfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
