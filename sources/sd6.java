// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class sd6 extends Handler implements Runnable {
    public final int a;
    public final td6 b;
    public final long c;
    public qd6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final /* synthetic */ u07 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd6(u07 u07Var, Looper looper, td6 td6Var, qd6 qd6Var, int i, long j) {
        super(looper);
        this.s = u07Var;
        this.b = td6Var;
        this.d = qd6Var;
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
                this.b.e();
                Thread thread = this.h;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z) {
            this.s.c = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            qd6 qd6Var = this.d;
            qd6Var.getClass();
            qd6Var.w(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        qd6 qd6Var = this.d;
        qd6Var.getClass();
        qd6Var.W0(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        u07 u07Var = this.s;
        le9 le9Var = (le9) u07Var.b;
        sd6 sd6Var = (sd6) u07Var.c;
        sd6Var.getClass();
        le9Var.execute(sd6Var);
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
        qd6 qd6Var = this.d;
        qd6Var.getClass();
        if (this.n) {
            qd6Var.w(this.b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                qd6Var.g0(this.b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                bld.d("LoadTask", "Unexpected exception handling load completed", e);
                this.s.d = new vd6(e);
                return;
            }
        }
        if (i2 == 3) {
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            rd6 f2 = qd6Var.f2(this.b, elapsedRealtime, j, iOException, i3);
            byte b = f2.a;
            if (b == 3) {
                this.s.d = this.e;
                return;
            }
            if (b != 2) {
                if (b == 1) {
                    this.f = 1;
                }
                long j2 = f2.b;
                if (j2 == -9223372036854775807L) {
                    j2 = Math.min((this.f - 1) * 1000, 5000);
                }
                u07 u07Var = this.s;
                y1f.p(((sd6) u07Var.c) == null);
                u07Var.c = this;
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
                bld.d("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.r) {
                return;
            }
            bld.d("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new vd6(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.r) {
                return;
            }
            bld.d("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new vd6(e4)).sendToTarget();
        }
    }
}
