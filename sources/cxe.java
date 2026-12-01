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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class cxe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thf b;

    public /* synthetic */ cxe(thf thfVar, byte b) {
        this.a = b;
        this.b = thfVar;
    }

    private final void a() {
        while (true) {
            thf thfVar = this.b;
            synchronized (thfVar) {
                if (thfVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = thfVar.d;
                if (arrayDeque.isEmpty()) {
                    thfVar.d();
                    return;
                }
                llf llfVar = (llf) arrayDeque.poll();
                SparseArray sparseArray = thfVar.e;
                int i = llfVar.a;
                sparseArray.put(i, llfVar);
                ((ScheduledExecutorService) thfVar.f.c).schedule(new wu4((Object) thfVar, (Object) llfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(llfVar)));
                }
                pqf pqfVar = thfVar.f;
                Messenger messenger = thfVar.b;
                byte b = llfVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", llfVar.a());
                bundle.putString("pkg", ((Context) pqfVar.b).getPackageName());
                bundle.putBundle("data", llfVar.d);
                obtain.setData(bundle);
                try {
                    pob pobVar = thfVar.c;
                    Messenger messenger2 = (Messenger) pobVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        rxd rxdVar = (rxd) pobVar.c;
                        if (rxdVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        rxdVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    thfVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                thf thfVar = this.b;
                synchronized (thfVar) {
                    if (thfVar.a == 1) {
                        thfVar.b("Timed out while binding");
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
