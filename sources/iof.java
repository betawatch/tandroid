// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class iof implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iof(Object obj, byte b) {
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
        oqf oqfVar = (oqf) this.b;
        synchronized (oqfVar) {
            SparseArray sparseArray = oqfVar.e;
            guf gufVar = (guf) sparseArray.get(i);
            if (gufVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            oqfVar.d();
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
                    msf msfVar = (msf) this.b;
                    synchronized (msfVar.a) {
                        amf amfVar = (amf) message.obj;
                        kof kofVar = (kof) msfVar.a.get(amfVar);
                        if (kofVar != null && kofVar.a.isEmpty()) {
                            if (kofVar.c) {
                                amf amfVar2 = kofVar.e;
                                msf msfVar2 = kofVar.h;
                                msfVar2.c.removeMessages(1, amfVar2);
                                msfVar2.d.F(msfVar2.b, kofVar);
                                kofVar.c = false;
                                kofVar.b = (byte) 2;
                            }
                            msfVar.a.remove(amfVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    msf msfVar3 = (msf) this.b;
                    synchronized (msfVar3.a) {
                        amf amfVar3 = (amf) message.obj;
                        kof kofVar2 = (kof) msfVar3.a.get(amfVar3);
                        if (kofVar2 != null && kofVar2.b == 3) {
                            String valueOf = String.valueOf(amfVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = kofVar2.f;
                            if (componentName == null) {
                                amfVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = amfVar3.b;
                                saf.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            kofVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
