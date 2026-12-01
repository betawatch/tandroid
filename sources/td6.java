// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class td6 extends Handler implements Runnable {
    public final int a;
    public final ud6 b;
    public final long c;
    public rd6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final /* synthetic */ v07 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td6(v07 v07Var, Looper looper, ud6 ud6Var, rd6 rd6Var, int i, long j) {
        super(looper);
        this.s = v07Var;
        this.b = ud6Var;
        this.d = rd6Var;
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
            rd6 rd6Var = this.d;
            rd6Var.getClass();
            rd6Var.w(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        rd6 rd6Var = this.d;
        rd6Var.getClass();
        rd6Var.W0(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        v07 v07Var = this.s;
        ke9 ke9Var = (ke9) v07Var.b;
        td6 td6Var = (td6) v07Var.c;
        td6Var.getClass();
        ke9Var.execute(td6Var);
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
        rd6 rd6Var = this.d;
        rd6Var.getClass();
        if (this.n) {
            rd6Var.w(this.b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                rd6Var.g0(this.b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                ald.d("LoadTask", "Unexpected exception handling load completed", e);
                this.s.d = new wd6(e);
                return;
            }
        }
        if (i2 == 3) {
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            sd6 f2 = rd6Var.f2(this.b, elapsedRealtime, j, iOException, i3);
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
                v07 v07Var = this.s;
                x1f.p(((td6) v07Var.c) == null);
                v07Var.c = this;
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
                ald.d("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.r) {
                return;
            }
            ald.d("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new wd6(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.r) {
                return;
            }
            ald.d("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new wd6(e4)).sendToTarget();
        }
    }
}
