// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lef implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lef(Object obj, byte b) {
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
        rgf rgfVar = (rgf) this.b;
        synchronized (rgfVar) {
            SparseArray sparseArray = rgfVar.e;
            jkf jkfVar = (jkf) sparseArray.get(i);
            if (jkfVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            rgfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                jkfVar.c(new v30("Not supported by GmsCore", null));
                return true;
            }
            switch (jkfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        jkfVar.b(null);
                        return true;
                    }
                    jkfVar.c(new v30("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    jkfVar.b(bundle);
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
                    pif pifVar = (pif) this.b;
                    synchronized (pifVar.a) {
                        dcf dcfVar = (dcf) message.obj;
                        nef nefVar = (nef) pifVar.a.get(dcfVar);
                        if (nefVar != null && nefVar.a.isEmpty()) {
                            if (nefVar.c) {
                                dcf dcfVar2 = nefVar.e;
                                pif pifVar2 = nefVar.h;
                                pifVar2.c.removeMessages(1, dcfVar2);
                                pifVar2.d.K(pifVar2.b, nefVar);
                                nefVar.c = false;
                                nefVar.b = (byte) 2;
                            }
                            pifVar.a.remove(dcfVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    pif pifVar3 = (pif) this.b;
                    synchronized (pifVar3.a) {
                        dcf dcfVar3 = (dcf) message.obj;
                        nef nefVar2 = (nef) pifVar3.a.get(dcfVar3);
                        if (nefVar2 != null && nefVar2.b == 3) {
                            String valueOf = String.valueOf(dcfVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = nefVar2.f;
                            if (componentName == null) {
                                dcfVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = dcfVar3.b;
                                r0f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            nefVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
