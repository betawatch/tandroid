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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class n2f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fnf b;

    public /* synthetic */ n2f(fnf fnfVar, byte b) {
        this.a = b;
        this.b = fnfVar;
    }

    private final void a() {
        while (true) {
            fnf fnfVar = this.b;
            synchronized (fnfVar) {
                if (fnfVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = fnfVar.d;
                if (arrayDeque.isEmpty()) {
                    fnfVar.d();
                    return;
                }
                yqf yqfVar = (yqf) arrayDeque.poll();
                SparseArray sparseArray = fnfVar.e;
                int i = yqfVar.a;
                sparseArray.put(i, yqfVar);
                ((ScheduledExecutorService) fnfVar.f.c).schedule(new yw4((Object) fnfVar, (Object) yqfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(yqfVar)));
                }
                cwf cwfVar = fnfVar.f;
                Messenger messenger = fnfVar.b;
                byte b = yqfVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", yqfVar.a());
                bundle.putString("pkg", ((Context) cwfVar.b).getPackageName());
                bundle.putBundle("data", yqfVar.d);
                obtain.setData(bundle);
                try {
                    ugc ugcVar = fnfVar.c;
                    Messenger messenger2 = (Messenger) ugcVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        d3e d3eVar = (d3e) ugcVar.c;
                        if (d3eVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        d3eVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    fnfVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fnf fnfVar = this.b;
                synchronized (fnfVar) {
                    if (fnfVar.a == 1) {
                        fnfVar.b("Timed out while binding");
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
