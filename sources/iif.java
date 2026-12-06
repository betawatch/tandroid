// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class iif implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iif(Object obj, byte b) {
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
        okf okfVar = (okf) this.b;
        synchronized (okfVar) {
            SparseArray sparseArray = okfVar.e;
            gof gofVar = (gof) sparseArray.get(i);
            if (gofVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            okfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                gofVar.c(new y40("Not supported by GmsCore", null));
                return true;
            }
            switch (gofVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        gofVar.b(null);
                        return true;
                    }
                    gofVar.c(new y40("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    gofVar.b(bundle);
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
                    mmf mmfVar = (mmf) this.b;
                    synchronized (mmfVar.a) {
                        agf agfVar = (agf) message.obj;
                        kif kifVar = (kif) mmfVar.a.get(agfVar);
                        if (kifVar != null && kifVar.a.isEmpty()) {
                            if (kifVar.c) {
                                agf agfVar2 = kifVar.e;
                                mmf mmfVar2 = kifVar.h;
                                mmfVar2.c.removeMessages(1, agfVar2);
                                mmfVar2.d.b(mmfVar2.b, kifVar);
                                kifVar.c = false;
                                kifVar.b = (byte) 2;
                            }
                            mmfVar.a.remove(agfVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    mmf mmfVar3 = (mmf) this.b;
                    synchronized (mmfVar3.a) {
                        agf agfVar3 = (agf) message.obj;
                        kif kifVar2 = (kif) mmfVar3.a.get(agfVar3);
                        if (kifVar2 != null && kifVar2.b == 3) {
                            String valueOf = String.valueOf(agfVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = kifVar2.f;
                            if (componentName == null) {
                                agfVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = agfVar3.b;
                                r4f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            kifVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
