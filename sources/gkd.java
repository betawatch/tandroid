// default package

import android.os.Looper;
import java.util.Locale;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gkd {
    public static final Object i = new Object();
    public final oh6 a;
    public final int b;
    public final String c;
    public rjd g;
    public apa h;
    public long e = -1;
    public long f = 0;
    public final vd9 d = new vd9(Looper.getMainLooper(), (byte) 3);

    public gkd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new oh6("RequestTracker", str);
    }

    public final void a(long j, rjd rjdVar) {
        rjd rjdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            rjdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = rjdVar;
            this.f = currentTimeMillis;
        }
        if (rjdVar2 != null) {
            rjdVar2.u0(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            apa apaVar = this.h;
            if (apaVar != null) {
                this.d.removeCallbacks(apaVar);
            }
            apa apaVar2 = new apa((Object) this, (byte) 29);
            this.h = apaVar2;
            this.d.postDelayed(apaVar2, this.b);
        }
    }

    public final void b(long j, int i2, djd djdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, djdVar, "request " + j + " completed");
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

    public final void e(int i2, djd djdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                rjd rjdVar = this.g;
                x1f.h(rjdVar);
                rjdVar.c0(this.c, this.e, i2, djdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                try {
                    apa apaVar = this.h;
                    if (apaVar != null) {
                        this.d.removeCallbacks(apaVar);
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
