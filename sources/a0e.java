// default package

import android.os.Looper;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a0e {
    public static final Object i = new Object();
    public final jq6 a;
    public final int b;
    public final String c;
    public lzd g;
    public x1b h;
    public long e = -1;
    public long f = 0;
    public final yo9 d = new yo9(Looper.getMainLooper(), (byte) 3);

    public a0e(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new jq6("RequestTracker", str);
    }

    public final void a(long j, lzd lzdVar) {
        lzd lzdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            lzdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = lzdVar;
            this.f = currentTimeMillis;
        }
        if (lzdVar2 != null) {
            lzdVar2.j(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            x1b x1bVar = this.h;
            if (x1bVar != null) {
                this.d.removeCallbacks(x1bVar);
            }
            x1b x1bVar2 = new x1b((Object) this, (byte) 28);
            this.h = x1bVar2;
            this.d.postDelayed(x1bVar2, this.b);
        }
    }

    public final void b(long j, int i2, ymd ymdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, ymdVar, "request " + j + " completed");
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

    public final void e(int i2, ymd ymdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                lzd lzdVar = this.g;
                mif.h(lzdVar);
                lzdVar.x(this.c, this.e, i2, ymdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                try {
                    x1b x1bVar = this.h;
                    if (x1bVar != null) {
                        this.d.removeCallbacks(x1bVar);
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
