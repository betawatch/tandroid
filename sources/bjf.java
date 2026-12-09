// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class bjf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bjf(Object obj, byte b) {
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
        hlf hlfVar = (hlf) this.b;
        synchronized (hlfVar) {
            SparseArray sparseArray = hlfVar.e;
            zof zofVar = (zof) sparseArray.get(i);
            if (zofVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            hlfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                zofVar.c(new d50("Not supported by GmsCore", null));
                return true;
            }
            switch (zofVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        zofVar.b(null);
                        return true;
                    }
                    zofVar.c(new d50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    zofVar.b(bundle);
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
                    fnf fnfVar = (fnf) this.b;
                    synchronized (fnfVar.a) {
                        tgf tgfVar = (tgf) message.obj;
                        djf djfVar = (djf) fnfVar.a.get(tgfVar);
                        if (djfVar != null && djfVar.a.isEmpty()) {
                            if (djfVar.c) {
                                tgf tgfVar2 = djfVar.e;
                                fnf fnfVar2 = djfVar.h;
                                fnfVar2.c.removeMessages(1, tgfVar2);
                                fnfVar2.d.b(fnfVar2.b, djfVar);
                                djfVar.c = false;
                                djfVar.b = (byte) 2;
                            }
                            fnfVar.a.remove(tgfVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    fnf fnfVar3 = (fnf) this.b;
                    synchronized (fnfVar3.a) {
                        tgf tgfVar3 = (tgf) message.obj;
                        djf djfVar2 = (djf) fnfVar3.a.get(tgfVar3);
                        if (djfVar2 != null && djfVar2.b == 3) {
                            String valueOf = String.valueOf(tgfVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = djfVar2.f;
                            if (componentName == null) {
                                tgfVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = tgfVar3.b;
                                o5f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            djfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
