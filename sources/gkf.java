// default package

import android.os.Looper;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gkf {
    public static final Object i = new Object();
    public final jr6 a;
    public final int b;
    public final String c;
    public rjf g;
    public e2b h;
    public long e = -1;
    public long f = 0;
    public final mp9 d = new mp9(Looper.getMainLooper(), (byte) 3);

    public gkf(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new jr6("RequestTracker", str);
    }

    public final void a(long j, rjf rjfVar) {
        rjf rjfVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            rjfVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = rjfVar;
            this.f = currentTimeMillis;
        }
        if (rjfVar2 != null) {
            rjfVar2.l(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            e2b e2bVar = this.h;
            if (e2bVar != null) {
                this.d.removeCallbacks(e2bVar);
            }
            e2b e2bVar2 = new e2b((Object) this, (byte) 29);
            this.h = e2bVar2;
            this.d.postDelayed(e2bVar2, this.b);
        }
    }

    public final void b(long j, int i2, d7f d7fVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, d7fVar, "request " + j + " completed");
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

    public final void e(int i2, d7f d7fVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                rjf rjfVar = this.g;
                t2h.h(rjfVar);
                rjfVar.x(this.c, this.e, i2, d7fVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                try {
                    e2b e2bVar = this.h;
                    if (e2bVar != null) {
                        this.d.removeCallbacks(e2bVar);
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
