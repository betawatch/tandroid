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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class hue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zef b;

    public /* synthetic */ hue(zef zefVar, byte b) {
        this.a = b;
        this.b = zefVar;
    }

    private final void a() {
        while (true) {
            zef zefVar = this.b;
            synchronized (zefVar) {
                if (zefVar.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = zefVar.d;
                if (arrayDeque.isEmpty()) {
                    zefVar.d();
                    return;
                }
                rif rifVar = (rif) arrayDeque.poll();
                SparseArray sparseArray = zefVar.e;
                int i = rifVar.a;
                sparseArray.put(i, rifVar);
                ((ScheduledExecutorService) zefVar.f.c).schedule(new ut4((Object) zefVar, (Object) rifVar, (byte) 22), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(rifVar)));
                }
                vnf vnfVar = zefVar.f;
                Messenger messenger = zefVar.b;
                byte b = rifVar.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", rifVar.a());
                bundle.putString("pkg", ((Context) vnfVar.b).getPackageName());
                bundle.putBundle("data", rifVar.d);
                obtain.setData(bundle);
                try {
                    qkc qkcVar = zefVar.c;
                    Messenger messenger2 = (Messenger) qkcVar.b;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        vud vudVar = (vud) qkcVar.c;
                        if (vudVar == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        vudVar.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    zefVar.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zef zefVar = this.b;
                synchronized (zefVar) {
                    if (zefVar.a == 1) {
                        zefVar.b("Timed out while binding");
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
