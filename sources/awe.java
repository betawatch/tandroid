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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class awe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rgf b;

    public /* synthetic */ awe(rgf rgfVar, byte b) {
        this.a = b;
        this.b = rgfVar;
    }

    private final void a() {
        while (true) {
            rgf rgfVar = this.b;
            synchronized (rgfVar) {
                if (rgfVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = rgfVar.d;
                if (arrayDeque.isEmpty()) {
                    rgfVar.d();
                    return;
                }
                jkf jkfVar = (jkf) arrayDeque.poll();
                SparseArray sparseArray = rgfVar.e;
                int i = jkfVar.a;
                sparseArray.put(i, jkfVar);
                ((ScheduledExecutorService) rgfVar.f.c).schedule(new zt4((Object) rgfVar, (Object) jkfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(jkfVar)));
                }
                npf npfVar = rgfVar.f;
                Messenger messenger = rgfVar.b;
                byte b = jkfVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", jkfVar.a());
                bundle.putString("pkg", ((Context) npfVar.b).getPackageName());
                bundle.putBundle("data", jkfVar.d);
                obtain.setData(bundle);
                try {
                    ylc ylcVar = rgfVar.c;
                    Messenger messenger2 = (Messenger) ylcVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        owd owdVar = (owd) ylcVar.c;
                        if (owdVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        owdVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    rgfVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                rgf rgfVar = this.b;
                synchronized (rgfVar) {
                    if (rgfVar.a == 1) {
                        rgfVar.b("Timed out while binding");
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
