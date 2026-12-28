// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class h7i implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h7i(Object obj, byte b) {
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
        m9i m9iVar = (m9i) this.b;
        synchronized (m9iVar) {
            SparseArray sparseArray = m9iVar.e;
            edi ediVar = (edi) sparseArray.get(i);
            if (ediVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            m9iVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                ediVar.c(new y50("Not supported by GmsCore", null));
                return true;
            }
            switch (ediVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        ediVar.b(null);
                        return true;
                    }
                    ediVar.c(new y50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    ediVar.b(bundle);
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
                    kbi kbiVar = (kbi) this.b;
                    synchronized (kbiVar.a) {
                        z4i z4iVar = (z4i) message.obj;
                        j7i j7iVar = (j7i) kbiVar.a.get(z4iVar);
                        if (j7iVar != null && j7iVar.a.isEmpty()) {
                            if (j7iVar.c) {
                                z4i z4iVar2 = j7iVar.e;
                                kbi kbiVar2 = j7iVar.h;
                                kbiVar2.c.removeMessages(1, z4iVar2);
                                kbiVar2.d.Q(kbiVar2.b, j7iVar);
                                j7iVar.c = false;
                                j7iVar.b = (byte) 2;
                            }
                            kbiVar.a.remove(z4iVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    kbi kbiVar3 = (kbi) this.b;
                    synchronized (kbiVar3.a) {
                        z4i z4iVar3 = (z4i) message.obj;
                        j7i j7iVar2 = (j7i) kbiVar3.a.get(z4iVar3);
                        if (j7iVar2 != null && j7iVar2.b == 3) {
                            String valueOf = String.valueOf(z4iVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = j7iVar2.f;
                            if (componentName == null) {
                                z4iVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = z4iVar3.b;
                                dvh.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            j7iVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
