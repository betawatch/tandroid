// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sn6 extends Handler implements Runnable {
    public final int a;
    public final tn6 b;
    public final long c;
    public qn6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final /* synthetic */ ma7 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn6(ma7 ma7Var, Looper looper, tn6 tn6Var, qn6 qn6Var, int i, long j) {
        super(looper);
        this.s = ma7Var;
        this.b = tn6Var;
        this.d = qn6Var;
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
                this.b.i();
                Thread thread = this.h;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z) {
            this.s.c = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            qn6 qn6Var = this.d;
            qn6Var.getClass();
            qn6Var.l(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        qn6 qn6Var = this.d;
        qn6Var.getClass();
        qn6Var.F(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        ma7 ma7Var = this.s;
        hq9 hq9Var = (hq9) ma7Var.b;
        sn6 sn6Var = (sn6) ma7Var.c;
        sn6Var.getClass();
        hq9Var.execute(sn6Var);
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
        qn6 qn6Var = this.d;
        qn6Var.getClass();
        if (this.n) {
            qn6Var.l(this.b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                qn6Var.u(this.b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                b2e.e("LoadTask", "Unexpected exception handling load completed", e);
                this.s.d = new vn6(e);
                return;
            }
        }
        if (i2 == 3) {
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            rn6 V = qn6Var.V(this.b, elapsedRealtime, j, iOException, i3);
            byte b = V.a;
            if (b == 3) {
                this.s.d = this.e;
                return;
            }
            if (b != 2) {
                if (b == 1) {
                    this.f = 1;
                }
                long j2 = V.b;
                if (j2 == -9223372036854775807L) {
                    j2 = Math.min((this.f - 1) * 1000, 5000);
                }
                ma7 ma7Var = this.s;
                tjf.q(((sn6) ma7Var.c) == null);
                ma7Var.c = this;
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
                b2e.e("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.r) {
                return;
            }
            b2e.e("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new vn6(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.r) {
                return;
            }
            b2e.e("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new vn6(e4)).sendToTarget();
        }
    }
}
