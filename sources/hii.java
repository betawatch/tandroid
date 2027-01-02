// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hii implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hii(Object obj, byte b) {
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
        mki mkiVar = (mki) this.b;
        synchronized (mkiVar) {
            SparseArray sparseArray = mkiVar.e;
            coi coiVar = (coi) sparseArray.get(i);
            if (coiVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            mkiVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                coiVar.c(new s50("Not supported by GmsCore", null));
                return true;
            }
            switch (coiVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        coiVar.b(null);
                        return true;
                    }
                    coiVar.c(new s50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    coiVar.b(bundle);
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
                    jmi jmiVar = (jmi) this.b;
                    synchronized (jmiVar.a) {
                        yfi yfiVar = (yfi) message.obj;
                        jii jiiVar = (jii) jmiVar.a.get(yfiVar);
                        if (jiiVar != null && jiiVar.a.isEmpty()) {
                            if (jiiVar.c) {
                                yfi yfiVar2 = jiiVar.e;
                                jmi jmiVar2 = jiiVar.h;
                                jmiVar2.c.removeMessages(1, yfiVar2);
                                jmiVar2.d.L(jmiVar2.b, jiiVar);
                                jiiVar.c = false;
                                jiiVar.b = (byte) 2;
                            }
                            jmiVar.a.remove(yfiVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    jmi jmiVar3 = (jmi) this.b;
                    synchronized (jmiVar3.a) {
                        yfi yfiVar3 = (yfi) message.obj;
                        jii jiiVar2 = (jii) jmiVar3.a.get(yfiVar3);
                        if (jiiVar2 != null && jiiVar2.b == 3) {
                            String valueOf = String.valueOf(yfiVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = jiiVar2.f;
                            if (componentName == null) {
                                yfiVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = yfiVar3.b;
                                c7i.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            jiiVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
