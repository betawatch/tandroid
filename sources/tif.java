// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class tif implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tif(Object obj, byte b) {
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
        zkf zkfVar = (zkf) this.b;
        synchronized (zkfVar) {
            SparseArray sparseArray = zkfVar.e;
            rof rofVar = (rof) sparseArray.get(i);
            if (rofVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            zkfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                rofVar.c(new d50("Not supported by GmsCore", null));
                return true;
            }
            switch (rofVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        rofVar.b(null);
                        return true;
                    }
                    rofVar.c(new d50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    rofVar.b(bundle);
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
                    xmf xmfVar = (xmf) this.b;
                    synchronized (xmfVar.a) {
                        lgf lgfVar = (lgf) message.obj;
                        vif vifVar = (vif) xmfVar.a.get(lgfVar);
                        if (vifVar != null && vifVar.a.isEmpty()) {
                            if (vifVar.c) {
                                lgf lgfVar2 = vifVar.e;
                                xmf xmfVar2 = vifVar.h;
                                xmfVar2.c.removeMessages(1, lgfVar2);
                                xmfVar2.d.J(xmfVar2.b, vifVar);
                                vifVar.c = false;
                                vifVar.b = (byte) 2;
                            }
                            xmfVar.a.remove(lgfVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    xmf xmfVar3 = (xmf) this.b;
                    synchronized (xmfVar3.a) {
                        lgf lgfVar3 = (lgf) message.obj;
                        vif vifVar2 = (vif) xmfVar3.a.get(lgfVar3);
                        if (vifVar2 != null && vifVar2.b == 3) {
                            String valueOf = String.valueOf(lgfVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = vifVar2.f;
                            if (componentName == null) {
                                lgfVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = lgfVar3.b;
                                f5f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            vifVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
