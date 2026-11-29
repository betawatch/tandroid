// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class fdf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fdf(Object obj, byte b) {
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
        lff lffVar = (lff) this.b;
        synchronized (lffVar) {
            SparseArray sparseArray = lffVar.e;
            djf djfVar = (djf) sparseArray.get(i);
            if (djfVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            lffVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                djfVar.c(new v40("Not supported by GmsCore", null));
                return true;
            }
            switch (djfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        djfVar.b(null);
                        return true;
                    }
                    djfVar.c(new v40("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    djfVar.b(bundle);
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
                    jhf jhfVar = (jhf) this.b;
                    synchronized (jhfVar.a) {
                        xaf xafVar = (xaf) message.obj;
                        hdf hdfVar = (hdf) jhfVar.a.get(xafVar);
                        if (hdfVar != null && hdfVar.a.isEmpty()) {
                            if (hdfVar.c) {
                                xaf xafVar2 = hdfVar.e;
                                jhf jhfVar2 = hdfVar.h;
                                jhfVar2.c.removeMessages(1, xafVar2);
                                jhfVar2.d.K(jhfVar2.b, hdfVar);
                                hdfVar.c = false;
                                hdfVar.b = (byte) 2;
                            }
                            jhfVar.a.remove(xafVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    jhf jhfVar3 = (jhf) this.b;
                    synchronized (jhfVar3.a) {
                        xaf xafVar3 = (xaf) message.obj;
                        hdf hdfVar2 = (hdf) jhfVar3.a.get(xafVar3);
                        if (hdfVar2 != null && hdfVar2.b == 3) {
                            String valueOf = String.valueOf(xafVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = hdfVar2.f;
                            if (componentName == null) {
                                xafVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = xafVar3.b;
                                hze.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            hdfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
