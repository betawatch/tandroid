// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class ngf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ngf(Object obj, byte b) {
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
        tif tifVar = (tif) this.b;
        synchronized (tifVar) {
            SparseArray sparseArray = tifVar.e;
            lmf lmfVar = (lmf) sparseArray.get(i);
            if (lmfVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            tifVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                lmfVar.c(new t40("Not supported by GmsCore", null));
                return true;
            }
            switch (lmfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        lmfVar.b(null);
                        return true;
                    }
                    lmfVar.c(new t40("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    lmfVar.b(bundle);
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
                    rkf rkfVar = (rkf) this.b;
                    synchronized (rkfVar.a) {
                        fef fefVar = (fef) message.obj;
                        pgf pgfVar = (pgf) rkfVar.a.get(fefVar);
                        if (pgfVar != null && pgfVar.a.isEmpty()) {
                            if (pgfVar.c) {
                                fef fefVar2 = pgfVar.e;
                                rkf rkfVar2 = pgfVar.h;
                                rkfVar2.c.removeMessages(1, fefVar2);
                                rkfVar2.d.L(rkfVar2.b, pgfVar);
                                pgfVar.c = false;
                                pgfVar.b = (byte) 2;
                            }
                            rkfVar.a.remove(fefVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    rkf rkfVar3 = (rkf) this.b;
                    synchronized (rkfVar3.a) {
                        fef fefVar3 = (fef) message.obj;
                        pgf pgfVar2 = (pgf) rkfVar3.a.get(fefVar3);
                        if (pgfVar2 != null && pgfVar2.b == 3) {
                            String valueOf = String.valueOf(fefVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = pgfVar2.f;
                            if (componentName == null) {
                                fefVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = fefVar3.b;
                                u2f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            pgfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
