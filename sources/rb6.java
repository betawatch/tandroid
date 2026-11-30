// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rb6 extends Handler implements Runnable {
    public final int a;
    public final sb6 b;
    public final long c;
    public pb6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final /* synthetic */ vy6 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb6(vy6 vy6Var, Looper looper, sb6 sb6Var, pb6 pb6Var, int i, long j) {
        super(looper);
        this.s = vy6Var;
        this.b = sb6Var;
        this.d = pb6Var;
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
                this.b.c();
                Thread thread = this.h;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z) {
            this.s.c = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            pb6 pb6Var = this.d;
            pb6Var.getClass();
            pb6Var.f(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        pb6 pb6Var = this.d;
        pb6Var.getClass();
        pb6Var.R0(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        vy6 vy6Var = this.s;
        zb9 zb9Var = (zb9) vy6Var.b;
        rb6 rb6Var = (rb6) vy6Var.c;
        rb6Var.getClass();
        zb9Var.execute(rb6Var);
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
        pb6 pb6Var = this.d;
        pb6Var.getClass();
        if (this.n) {
            pb6Var.f(this.b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                pb6Var.f0(this.b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                bid.d("LoadTask", "Unexpected exception handling load completed", e);
                this.s.d = new ub6(e);
                return;
            }
        }
        if (i2 == 3) {
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            qb6 c2 = pb6Var.c2(this.b, elapsedRealtime, j, iOException, i3);
            byte b = c2.a;
            if (b == 3) {
                this.s.d = this.e;
                return;
            }
            if (b != 2) {
                if (b == 1) {
                    this.f = 1;
                }
                long j2 = c2.b;
                if (j2 == -9223372036854775807L) {
                    j2 = Math.min((this.f - 1) * 1000, 5000);
                }
                vy6 vy6Var = this.s;
                yye.p(((rb6) vy6Var.c) == null);
                vy6Var.c = this;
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
                bid.d("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.r) {
                return;
            }
            bid.d("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new ub6(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.r) {
                return;
            }
            bid.d("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new ub6(e4)).sendToTarget();
        }
    }
}
