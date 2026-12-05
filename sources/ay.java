// default package

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ay implements Runnable {
    public static Handler f;
    public final /* synthetic */ tgd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final kl7 a = new kl7(this, new jl7(this, 0));

    public ay(tgd tgdVar) {
        this.e = tgdVar;
    }

    public final void a() {
        tgd tgdVar = this.e;
        Iterator it = tgdVar.j.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((f45) it.next()).a(tgdVar)) {
                i++;
            }
        }
        try {
            tgdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (ay.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new syd((Object) this, obj, false, (byte) 7));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.a();
    }
}
