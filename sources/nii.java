// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class nii implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nii(Object obj, byte b) {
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
        ski skiVar = (ski) this.b;
        synchronized (skiVar) {
            SparseArray sparseArray = skiVar.e;
            joi joiVar = (joi) sparseArray.get(i);
            if (joiVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            skiVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                joiVar.c(new t50("Not supported by GmsCore", null));
                return true;
            }
            switch (joiVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        joiVar.b(null);
                        return true;
                    }
                    joiVar.c(new t50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    joiVar.b(bundle);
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
                    pmi pmiVar = (pmi) this.b;
                    synchronized (pmiVar.a) {
                        fgi fgiVar = (fgi) message.obj;
                        pii piiVar = (pii) pmiVar.a.get(fgiVar);
                        if (piiVar != null && piiVar.a.isEmpty()) {
                            if (piiVar.c) {
                                fgi fgiVar2 = piiVar.e;
                                pmi pmiVar2 = piiVar.h;
                                pmiVar2.c.removeMessages(1, fgiVar2);
                                pmiVar2.d.v(pmiVar2.b, piiVar);
                                piiVar.c = false;
                                piiVar.b = (byte) 2;
                            }
                            pmiVar.a.remove(fgiVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    pmi pmiVar3 = (pmi) this.b;
                    synchronized (pmiVar3.a) {
                        fgi fgiVar3 = (fgi) message.obj;
                        pii piiVar2 = (pii) pmiVar3.a.get(fgiVar3);
                        if (piiVar2 != null && piiVar2.b == 3) {
                            String valueOf = String.valueOf(fgiVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = piiVar2.f;
                            if (componentName == null) {
                                fgiVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = fgiVar3.b;
                                z6i.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            piiVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
