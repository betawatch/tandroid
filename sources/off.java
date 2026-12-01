// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class off implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ off(Object obj, byte b) {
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
        uhf uhfVar = (uhf) this.b;
        synchronized (uhfVar) {
            SparseArray sparseArray = uhfVar.e;
            mlf mlfVar = (mlf) sparseArray.get(i);
            if (mlfVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            uhfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                mlfVar.c(new f40("Not supported by GmsCore", null));
                return true;
            }
            switch (mlfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        mlfVar.b(null);
                        return true;
                    }
                    mlfVar.c(new f40("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    mlfVar.b(bundle);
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
                    sjf sjfVar = (sjf) this.b;
                    synchronized (sjfVar.a) {
                        gdf gdfVar = (gdf) message.obj;
                        qff qffVar = (qff) sjfVar.a.get(gdfVar);
                        if (qffVar != null && qffVar.a.isEmpty()) {
                            if (qffVar.c) {
                                gdf gdfVar2 = qffVar.e;
                                sjf sjfVar2 = qffVar.h;
                                sjfVar2.c.removeMessages(1, gdfVar2);
                                sjfVar2.d.Q(sjfVar2.b, qffVar);
                                qffVar.c = false;
                                qffVar.b = (byte) 2;
                            }
                            sjfVar.a.remove(gdfVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    sjf sjfVar3 = (sjf) this.b;
                    synchronized (sjfVar3.a) {
                        gdf gdfVar3 = (gdf) message.obj;
                        qff qffVar2 = (qff) sjfVar3.a.get(gdfVar3);
                        if (qffVar2 != null && qffVar2.b == 3) {
                            String valueOf = String.valueOf(gdfVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = qffVar2.f;
                            if (componentName == null) {
                                gdfVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = gdfVar3.b;
                                x1f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            qffVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
