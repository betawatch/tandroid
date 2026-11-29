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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class tue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lff b;

    public /* synthetic */ tue(lff lffVar, byte b) {
        this.a = b;
        this.b = lffVar;
    }

    private final void a() {
        while (true) {
            lff lffVar = this.b;
            synchronized (lffVar) {
                if (lffVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = lffVar.d;
                if (arrayDeque.isEmpty()) {
                    lffVar.d();
                    return;
                }
                djf djfVar = (djf) arrayDeque.poll();
                SparseArray sparseArray = lffVar.e;
                int i = djfVar.a;
                sparseArray.put(i, djfVar);
                ((ScheduledExecutorService) lffVar.f.c).schedule(new zt4((Object) lffVar, (Object) djfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(djfVar)));
                }
                hof hofVar = lffVar.f;
                Messenger messenger = lffVar.b;
                byte b = djfVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", djfVar.a());
                bundle.putString("pkg", ((Context) hofVar.b).getPackageName());
                bundle.putBundle("data", djfVar.d);
                obtain.setData(bundle);
                try {
                    nmb nmbVar = lffVar.c;
                    Messenger messenger2 = (Messenger) nmbVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        ivd ivdVar = (ivd) nmbVar.c;
                        if (ivdVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        ivdVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    lffVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                lff lffVar = this.b;
                synchronized (lffVar) {
                    if (lffVar.a == 1) {
                        lffVar.b("Timed out while binding");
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
