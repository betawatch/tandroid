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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class bye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uif b;

    public /* synthetic */ bye(uif uifVar, byte b) {
        this.a = b;
        this.b = uifVar;
    }

    private final void a() {
        while (true) {
            uif uifVar = this.b;
            synchronized (uifVar) {
                if (uifVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = uifVar.d;
                if (arrayDeque.isEmpty()) {
                    uifVar.d();
                    return;
                }
                mmf mmfVar = (mmf) arrayDeque.poll();
                SparseArray sparseArray = uifVar.e;
                int i = mmfVar.a;
                sparseArray.put(i, mmfVar);
                ((ScheduledExecutorService) uifVar.f.c).schedule(new pv4((Object) uifVar, (Object) mmfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(mmfVar)));
                }
                qrf qrfVar = uifVar.f;
                Messenger messenger = uifVar.b;
                byte b = mmfVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", mmfVar.a());
                bundle.putString("pkg", ((Context) qrfVar.b).getPackageName());
                bundle.putBundle("data", mmfVar.d);
                obtain.setData(bundle);
                try {
                    qib qibVar = uifVar.c;
                    Messenger messenger2 = (Messenger) qibVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        syd sydVar = (syd) qibVar.c;
                        if (sydVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        sydVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    uifVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                uif uifVar = this.b;
                synchronized (uifVar) {
                    if (uifVar.a == 1) {
                        uifVar.b("Timed out while binding");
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
