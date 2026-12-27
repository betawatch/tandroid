// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class on6 extends Handler implements Runnable {
    public final int a;
    public final pn6 b;
    public final long c;
    public mn6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final /* synthetic */ ta7 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on6(ta7 ta7Var, Looper looper, pn6 pn6Var, mn6 mn6Var, int i, long j) {
        super(looper);
        this.s = ta7Var;
        this.b = pn6Var;
        this.d = mn6Var;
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
            mn6 mn6Var = this.d;
            mn6Var.getClass();
            mn6Var.p(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        mn6 mn6Var = this.d;
        mn6Var.getClass();
        mn6Var.w0(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        ta7 ta7Var = this.s;
        br9 br9Var = (br9) ta7Var.b;
        on6 on6Var = (on6) ta7Var.c;
        on6Var.getClass();
        br9Var.execute(on6Var);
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
        mn6 mn6Var = this.d;
        mn6Var.getClass();
        if (this.n) {
            mn6Var.p(this.b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                mn6Var.G(this.b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                rmf.e("LoadTask", "Unexpected exception handling load completed", e);
                this.s.d = new rn6(e);
                return;
            }
        }
        if (i2 == 3) {
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            nn6 N0 = mn6Var.N0(this.b, elapsedRealtime, j, iOException, i3);
            byte b = N0.a;
            if (b == 3) {
                this.s.d = this.e;
                return;
            }
            if (b != 2) {
                if (b == 1) {
                    this.f = 1;
                }
                long j2 = N0.b;
                if (j2 == -9223372036854775807L) {
                    j2 = Math.min((this.f - 1) * 1000, 5000);
                }
                ta7 ta7Var = this.s;
                i4h.q(((on6) ta7Var.c) == null);
                ta7Var.c = this;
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
                rmf.e("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.r) {
                return;
            }
            rmf.e("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new rn6(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.r) {
                return;
            }
            rmf.e("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new rn6(e4)).sendToTarget();
        }
    }
}
