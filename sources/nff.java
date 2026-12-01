// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nff implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nff(Object obj, byte b) {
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
        thf thfVar = (thf) this.b;
        synchronized (thfVar) {
            SparseArray sparseArray = thfVar.e;
            llf llfVar = (llf) sparseArray.get(i);
            if (llfVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            thfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                llfVar.c(new f40("Not supported by GmsCore", null));
                return true;
            }
            switch (llfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        llfVar.b(null);
                        return true;
                    }
                    llfVar.c(new f40("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    llfVar.b(bundle);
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
                    rjf rjfVar = (rjf) this.b;
                    synchronized (rjfVar.a) {
                        fdf fdfVar = (fdf) message.obj;
                        pff pffVar = (pff) rjfVar.a.get(fdfVar);
                        if (pffVar != null && pffVar.a.isEmpty()) {
                            if (pffVar.c) {
                                fdf fdfVar2 = pffVar.e;
                                rjf rjfVar2 = pffVar.h;
                                rjfVar2.c.removeMessages(1, fdfVar2);
                                rjfVar2.d.Q(rjfVar2.b, pffVar);
                                pffVar.c = false;
                                pffVar.b = (byte) 2;
                            }
                            rjfVar.a.remove(fdfVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    rjf rjfVar3 = (rjf) this.b;
                    synchronized (rjfVar3.a) {
                        fdf fdfVar3 = (fdf) message.obj;
                        pff pffVar2 = (pff) rjfVar3.a.get(fdfVar3);
                        if (pffVar2 != null && pffVar2.b == 3) {
                            String valueOf = String.valueOf(fdfVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = pffVar2.f;
                            if (componentName == null) {
                                fdfVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = fdfVar3.b;
                                w1f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            pffVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
