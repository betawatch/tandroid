// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class cif implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cif(Object obj, byte b) {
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
        ikf ikfVar = (ikf) this.b;
        synchronized (ikfVar) {
            SparseArray sparseArray = ikfVar.e;
            aof aofVar = (aof) sparseArray.get(i);
            if (aofVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            ikfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                aofVar.c(new t40("Not supported by GmsCore", null));
                return true;
            }
            switch (aofVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        aofVar.b(null);
                        return true;
                    }
                    aofVar.c(new t40("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    aofVar.b(bundle);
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
                    gmf gmfVar = (gmf) this.b;
                    synchronized (gmfVar.a) {
                        uff uffVar = (uff) message.obj;
                        eif eifVar = (eif) gmfVar.a.get(uffVar);
                        if (eifVar != null && eifVar.a.isEmpty()) {
                            if (eifVar.c) {
                                uff uffVar2 = eifVar.e;
                                gmf gmfVar2 = eifVar.h;
                                gmfVar2.c.removeMessages(1, uffVar2);
                                gmfVar2.d.Q(gmfVar2.b, eifVar);
                                eifVar.c = false;
                                eifVar.b = (byte) 2;
                            }
                            gmfVar.a.remove(uffVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    gmf gmfVar3 = (gmf) this.b;
                    synchronized (gmfVar3.a) {
                        uff uffVar3 = (uff) message.obj;
                        eif eifVar2 = (eif) gmfVar3.a.get(uffVar3);
                        if (eifVar2 != null && eifVar2.b == 3) {
                            String valueOf = String.valueOf(uffVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = eifVar2.f;
                            if (componentName == null) {
                                uffVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = uffVar3.b;
                                n4f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            eifVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
