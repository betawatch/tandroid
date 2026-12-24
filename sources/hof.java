// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class hof implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hof(Object obj, byte b) {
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
        nqf nqfVar = (nqf) this.b;
        synchronized (nqfVar) {
            SparseArray sparseArray = nqfVar.e;
            guf gufVar = (guf) sparseArray.get(i);
            if (gufVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            nqfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                gufVar.c(new e50("Not supported by GmsCore", null));
                return true;
            }
            switch (gufVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        gufVar.b(null);
                        return true;
                    }
                    gufVar.c(new e50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    gufVar.b(bundle);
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
                    lsf lsfVar = (lsf) this.b;
                    synchronized (lsfVar.a) {
                        zlf zlfVar = (zlf) message.obj;
                        jof jofVar = (jof) lsfVar.a.get(zlfVar);
                        if (jofVar != null && jofVar.a.isEmpty()) {
                            if (jofVar.c) {
                                zlf zlfVar2 = jofVar.e;
                                lsf lsfVar2 = jofVar.h;
                                lsfVar2.c.removeMessages(1, zlfVar2);
                                lsfVar2.d.F(lsfVar2.b, jofVar);
                                jofVar.c = false;
                                jofVar.b = (byte) 2;
                            }
                            lsfVar.a.remove(zlfVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    lsf lsfVar3 = (lsf) this.b;
                    synchronized (lsfVar3.a) {
                        zlf zlfVar3 = (zlf) message.obj;
                        jof jofVar2 = (jof) lsfVar3.a.get(zlfVar3);
                        if (jofVar2 != null && jofVar2.b == 3) {
                            String valueOf = String.valueOf(zlfVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = jofVar2.f;
                            if (componentName == null) {
                                zlfVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = zlfVar3.b;
                                raf.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            jofVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
