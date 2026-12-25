// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class kwf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kwf(Object obj, byte b) {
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
        pyf pyfVar = (pyf) this.b;
        synchronized (pyfVar) {
            SparseArray sparseArray = pyfVar.e;
            h2g h2gVar = (h2g) sparseArray.get(i);
            if (h2gVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            pyfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                h2gVar.c(new p60("Not supported by GmsCore", null));
                return true;
            }
            switch (h2gVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        h2gVar.b(null);
                        return true;
                    }
                    h2gVar.c(new p60("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    h2gVar.b(bundle);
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
                    n0g n0gVar = (n0g) this.b;
                    synchronized (n0gVar.a) {
                        buf bufVar = (buf) message.obj;
                        mwf mwfVar = (mwf) n0gVar.a.get(bufVar);
                        if (mwfVar != null && mwfVar.a.isEmpty()) {
                            if (mwfVar.c) {
                                buf bufVar2 = mwfVar.e;
                                n0g n0gVar2 = mwfVar.h;
                                n0gVar2.c.removeMessages(1, bufVar2);
                                n0gVar2.d.F(n0gVar2.b, mwfVar);
                                mwfVar.c = false;
                                mwfVar.b = (byte) 2;
                            }
                            n0gVar.a.remove(bufVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    n0g n0gVar3 = (n0g) this.b;
                    synchronized (n0gVar3.a) {
                        buf bufVar3 = (buf) message.obj;
                        mwf mwfVar2 = (mwf) n0gVar3.a.get(bufVar3);
                        if (mwfVar2 != null && mwfVar2.b == 3) {
                            String valueOf = String.valueOf(bufVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = mwfVar2.f;
                            if (componentName == null) {
                                bufVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = bufVar3.b;
                                rjf.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            mwfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
