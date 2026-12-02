// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ogf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ogf(Object obj, byte b) {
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
        uif uifVar = (uif) this.b;
        synchronized (uifVar) {
            SparseArray sparseArray = uifVar.e;
            mmf mmfVar = (mmf) sparseArray.get(i);
            if (mmfVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            uifVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                mmfVar.c(new s40("Not supported by GmsCore", null));
                return true;
            }
            switch (mmfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        mmfVar.b(null);
                        return true;
                    }
                    mmfVar.c(new s40("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    mmfVar.b(bundle);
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
                    skf skfVar = (skf) this.b;
                    synchronized (skfVar.a) {
                        gef gefVar = (gef) message.obj;
                        qgf qgfVar = (qgf) skfVar.a.get(gefVar);
                        if (qgfVar != null && qgfVar.a.isEmpty()) {
                            if (qgfVar.c) {
                                gef gefVar2 = qgfVar.e;
                                skf skfVar2 = qgfVar.h;
                                skfVar2.c.removeMessages(1, gefVar2);
                                skfVar2.d.L(skfVar2.b, qgfVar);
                                qgfVar.c = false;
                                qgfVar.b = (byte) 2;
                            }
                            skfVar.a.remove(gefVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    skf skfVar3 = (skf) this.b;
                    synchronized (skfVar3.a) {
                        gef gefVar3 = (gef) message.obj;
                        qgf qgfVar2 = (qgf) skfVar3.a.get(gefVar3);
                        if (qgfVar2 != null && qgfVar2.b == 3) {
                            String valueOf = String.valueOf(gefVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = qgfVar2.f;
                            if (componentName == null) {
                                gefVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = gefVar3.b;
                                v2f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            qgfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
