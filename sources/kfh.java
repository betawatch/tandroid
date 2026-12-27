// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class kfh implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kfh(Object obj, byte b) {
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
        phh phhVar = (phh) this.b;
        synchronized (phhVar) {
            SparseArray sparseArray = phhVar.e;
            hlh hlhVar = (hlh) sparseArray.get(i);
            if (hlhVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            phhVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                hlhVar.c(new n60("Not supported by GmsCore", null));
                return true;
            }
            switch (hlhVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        hlhVar.b(null);
                        return true;
                    }
                    hlhVar.c(new n60("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    hlhVar.b(bundle);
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
                    njh njhVar = (njh) this.b;
                    synchronized (njhVar.a) {
                        cdh cdhVar = (cdh) message.obj;
                        mfh mfhVar = (mfh) njhVar.a.get(cdhVar);
                        if (mfhVar != null && mfhVar.a.isEmpty()) {
                            if (mfhVar.c) {
                                cdh cdhVar2 = mfhVar.e;
                                njh njhVar2 = mfhVar.h;
                                njhVar2.c.removeMessages(1, cdhVar2);
                                njhVar2.d.W0(njhVar2.b, mfhVar);
                                mfhVar.c = false;
                                mfhVar.b = (byte) 2;
                            }
                            njhVar.a.remove(cdhVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    njh njhVar3 = (njh) this.b;
                    synchronized (njhVar3.a) {
                        cdh cdhVar3 = (cdh) message.obj;
                        mfh mfhVar2 = (mfh) njhVar3.a.get(cdhVar3);
                        if (mfhVar2 != null && mfhVar2.b == 3) {
                            String valueOf = String.valueOf(cdhVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = mfhVar2.f;
                            if (componentName == null) {
                                cdhVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = cdhVar3.b;
                                t2h.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            mfhVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
