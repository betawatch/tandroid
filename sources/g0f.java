// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class g0f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zkf b;

    public /* synthetic */ g0f(zkf zkfVar, byte b) {
        this.a = b;
        this.b = zkfVar;
    }

    private final void a() {
        while (true) {
            zkf zkfVar = this.b;
            synchronized (zkfVar) {
                if (zkfVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = zkfVar.d;
                if (arrayDeque.isEmpty()) {
                    zkfVar.d();
                    return;
                }
                rof rofVar = (rof) arrayDeque.poll();
                SparseArray sparseArray = zkfVar.e;
                int i = rofVar.a;
                sparseArray.put(i, rofVar);
                ((ScheduledExecutorService) zkfVar.f.c).schedule(new gw4((Object) zkfVar, (Object) rofVar, (byte) 22), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(rofVar)));
                }
                vtf vtfVar = zkfVar.f;
                Messenger messenger = zkfVar.b;
                byte b = rofVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", rofVar.a());
                bundle.putString("pkg", ((Context) vtfVar.b).getPackageName());
                bundle.putBundle("data", rofVar.d);
                obtain.setData(bundle);
                try {
                    qec qecVar = zkfVar.c;
                    Messenger messenger2 = (Messenger) qecVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        x0e x0eVar = (x0e) qecVar.c;
                        if (x0eVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        x0eVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    zkfVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zkf zkfVar = this.b;
                synchronized (zkfVar) {
                    if (zkfVar.a == 1) {
                        zkfVar.b("Timed out while binding");
                    }
                }
                return;
            case 1:
                a();
                return;
            default:
                this.b.b("Service disconnected");
                return;
        }
    }
}
