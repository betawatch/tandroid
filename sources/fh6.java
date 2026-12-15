// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fh6 extends Handler implements Runnable {
    public final int a;
    public final gh6 b;
    public final long c;
    public dh6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final /* synthetic */ v37 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh6(v37 v37Var, Looper looper, gh6 gh6Var, dh6 dh6Var, int i, long j) {
        super(looper);
        this.s = v37Var;
        this.b = gh6Var;
        this.d = dh6Var;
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
            dh6 dh6Var = this.d;
            dh6Var.getClass();
            dh6Var.i(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        dh6 dh6Var = this.d;
        dh6Var.getClass();
        dh6Var.r(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        v37 v37Var = this.s;
        qi9 qi9Var = (qi9) v37Var.b;
        fh6 fh6Var = (fh6) v37Var.c;
        fh6Var.getClass();
        qi9Var.execute(fh6Var);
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
        dh6 dh6Var = this.d;
        dh6Var.getClass();
        if (this.n) {
            dh6Var.i(this.b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                dh6Var.l(this.b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                jqd.d("LoadTask", "Unexpected exception handling load completed", e);
                this.s.d = new ih6(e);
                return;
            }
        }
        if (i2 == 3) {
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            eh6 z = dh6Var.z(this.b, elapsedRealtime, j, iOException, i3);
            byte b = z.a;
            if (b == 3) {
                this.s.d = this.e;
                return;
            }
            if (b != 2) {
                if (b == 1) {
                    this.f = 1;
                }
                long j2 = z.b;
                if (j2 == -9223372036854775807L) {
                    j2 = Math.min((this.f - 1) * 1000, 5000);
                }
                v37 v37Var = this.s;
                k7f.p(((fh6) v37Var.c) == null);
                v37Var.c = this;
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
                jqd.d("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.r) {
                return;
            }
            jqd.d("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new ih6(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.r) {
                return;
            }
            jqd.d("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new ih6(e4)).sendToTarget();
        }
    }
}
