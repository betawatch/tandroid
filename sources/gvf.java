// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gvf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gvf(Object obj, byte b) {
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
        lxf lxfVar = (lxf) this.b;
        synchronized (lxfVar) {
            SparseArray sparseArray = lxfVar.e;
            e1g e1gVar = (e1g) sparseArray.get(i);
            if (e1gVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            lxfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                e1gVar.c(new p50("Not supported by GmsCore", null));
                return true;
            }
            switch (e1gVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        e1gVar.b(null);
                        return true;
                    }
                    e1gVar.c(new p50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    e1gVar.b(bundle);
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
                    kzf kzfVar = (kzf) this.b;
                    synchronized (kzfVar.a) {
                        xsf xsfVar = (xsf) message.obj;
                        ivf ivfVar = (ivf) kzfVar.a.get(xsfVar);
                        if (ivfVar != null && ivfVar.a.isEmpty()) {
                            if (ivfVar.c) {
                                xsf xsfVar2 = ivfVar.e;
                                kzf kzfVar2 = ivfVar.h;
                                kzfVar2.c.removeMessages(1, xsfVar2);
                                kzfVar2.d.C(kzfVar2.b, ivfVar);
                                ivfVar.c = false;
                                ivfVar.b = (byte) 2;
                            }
                            kzfVar.a.remove(xsfVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    kzf kzfVar3 = (kzf) this.b;
                    synchronized (kzfVar3.a) {
                        xsf xsfVar3 = (xsf) message.obj;
                        ivf ivfVar2 = (ivf) kzfVar3.a.get(xsfVar3);
                        if (ivfVar2 != null && ivfVar2.b == 3) {
                            String valueOf = String.valueOf(xsfVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = ivfVar2.f;
                            if (componentName == null) {
                                xsfVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = xsfVar3.b;
                                mif.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            ivfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
