// default package

import android.os.Looper;
import java.util.Locale;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fkd {
    public static final Object i = new Object();
    public final ph6 a;
    public final int b;
    public final String c;
    public qjd g;
    public zoa h;
    public long e = -1;
    public long f = 0;
    public final ud9 d = new ud9(Looper.getMainLooper(), (byte) 3);

    public fkd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new ph6("RequestTracker", str);
    }

    public final void a(long j, qjd qjdVar) {
        qjd qjdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            qjdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = qjdVar;
            this.f = currentTimeMillis;
        }
        if (qjdVar2 != null) {
            qjdVar2.u0(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            zoa zoaVar = this.h;
            if (zoaVar != null) {
                this.d.removeCallbacks(zoaVar);
            }
            zoa zoaVar2 = new zoa((Object) this, (byte) 29);
            this.h = zoaVar2;
            this.d.postDelayed(zoaVar2, this.b);
        }
    }

    public final void b(long j, int i2, cjd cjdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, cjdVar, "request " + j + " completed");
            }
        }
    }

    public final boolean c(long j) {
        boolean z;
        synchronized (i) {
            long j2 = this.e;
            z = false;
            if (j2 != -1 && j2 == j) {
                z = true;
            }
        }
        return z;
    }

    public final boolean d() {
        boolean z;
        synchronized (i) {
            z = this.e != -1;
        }
        return z;
    }

    public final void e(int i2, cjd cjdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                qjd qjdVar = this.g;
                w1f.h(qjdVar);
                qjdVar.c0(this.c, this.e, i2, cjdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                try {
                    zoa zoaVar = this.h;
                    if (zoaVar != null) {
                        this.d.removeCallbacks(zoaVar);
                        this.h = null;
                    }
                } finally {
                }
            }
        }
    }

    public final boolean f(int i2) {
        synchronized (i) {
            if (!d()) {
                return false;
            }
            Locale locale = Locale.ROOT;
            e(i2, null, "clearing request " + this.e);
            return true;
        }
    }
}
