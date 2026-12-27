// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mn6 extends Handler implements Runnable {
    public final int a;
    public final nn6 b;
    public final long c;
    public kn6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final /* synthetic */ fa7 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn6(fa7 fa7Var, Looper looper, nn6 nn6Var, kn6 kn6Var, int i, long j) {
        super(looper);
        this.s = fa7Var;
        this.b = nn6Var;
        this.d = kn6Var;
        this.a = i;
        this.c = j;
    }

    public final void a(boolean z) {
        this.r = z;
        this.e = null;
        if (hasMessages(1)) {
            this.n = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                this.n = true;
                this.b.p();
                Thread thread = this.h;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z) {
            this.s.c = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            kn6 kn6Var = this.d;
            kn6Var.getClass();
            kn6Var.p(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        kn6 kn6Var = this.d;
        kn6Var.getClass();
        kn6Var.v0(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        fa7 fa7Var = this.s;
        cq9 cq9Var = (cq9) fa7Var.b;
        mn6 mn6Var = (mn6) fa7Var.c;
        mn6Var.getClass();
        cq9Var.execute(mn6Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.r) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            b();
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        this.s.c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        kn6 kn6Var = this.d;
        kn6Var.getClass();
        if (this.n) {
            kn6Var.p(this.b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                kn6Var.G(this.b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                flf.e("LoadTask", "Unexpected exception handling load completed", e);
                this.s.d = new pn6(e);
                return;
            }
        }
        if (i2 == 3) {
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            ln6 M0 = kn6Var.M0(this.b, elapsedRealtime, j, iOException, i3);
            byte b = M0.a;
            if (b == 3) {
                this.s.d = this.e;
                return;
            }
            if (b != 2) {
                if (b == 1) {
                    this.f = 1;
                }
                long j2 = M0.b;
                if (j2 == -9223372036854775807L) {
                    j2 = Math.min((this.f - 1) * 1000, 5000);
                }
                fa7 fa7Var = this.s;
                v2h.q(((mn6) fa7Var.c) == null);
                fa7Var.c = this;
                if (j2 > 0) {
                    sendEmptyMessageDelayed(1, j2);
                } else {
                    b();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.n;
                this.h = Thread.currentThread();
            }
            if (!z) {
                Trace.beginSection("load:".concat(this.b.getClass().getSimpleName()));
                try {
                    this.b.a();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.h = null;
                Thread.interrupted();
            }
            if (this.r) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.r) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Error e2) {
            if (!this.r) {
                flf.e("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.r) {
                return;
            }
            flf.e("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new pn6(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.r) {
                return;
            }
            flf.e("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new pn6(e4)).sendToTarget();
        }
    }
}
