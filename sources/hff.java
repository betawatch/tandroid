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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class hff implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yzf b;

    public /* synthetic */ hff(yzf yzfVar, byte b) {
        this.a = b;
        this.b = yzfVar;
    }

    private final void a() {
        while (true) {
            yzf yzfVar = this.b;
            synchronized (yzfVar) {
                if (yzfVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = yzfVar.d;
                if (arrayDeque.isEmpty()) {
                    yzfVar.d();
                    return;
                }
                q3g q3gVar = (q3g) arrayDeque.poll();
                SparseArray sparseArray = yzfVar.e;
                int i = q3gVar.a;
                sparseArray.put(i, q3gVar);
                ((ScheduledExecutorService) yzfVar.f.c).schedule(new mee((Object) yzfVar, (Object) q3gVar, (byte) 20), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(q3gVar)));
                }
                u8g u8gVar = yzfVar.f;
                Messenger messenger = yzfVar.b;
                byte b = q3gVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", q3gVar.a());
                bundle.putString("pkg", ((Context) u8gVar.b).getPackageName());
                bundle.putBundle("data", q3gVar.d);
                obtain.setData(bundle);
                try {
                    s8b s8bVar = yzfVar.c;
                    Messenger messenger2 = (Messenger) s8bVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        zfe zfeVar = (zfe) s8bVar.c;
                        if (zfeVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        zfeVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    yzfVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yzf yzfVar = this.b;
                synchronized (yzfVar) {
                    if (yzfVar.a == 1) {
                        yzfVar.b("Timed out while binding");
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
