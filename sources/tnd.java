// default package

import android.os.Looper;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tnd {
    public static final Object i = new Object();
    public final ek6 a;
    public final int b;
    public final String c;
    public end g;
    public fsa h;
    public long e = -1;
    public long f = 0;
    public final eh9 d = new eh9(Looper.getMainLooper(), (byte) 3);

    public tnd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new ek6("RequestTracker", str);
    }

    public final void a(long j, end endVar) {
        end endVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            endVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = endVar;
            this.f = currentTimeMillis;
        }
        if (endVar2 != null) {
            endVar2.t0(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            fsa fsaVar = this.h;
            if (fsaVar != null) {
                this.d.removeCallbacks(fsaVar);
            }
            fsa fsaVar2 = new fsa((Object) this, (byte) 28);
            this.h = fsaVar2;
            this.d.postDelayed(fsaVar2, this.b);
        }
    }

    public final void b(long j, int i2, pmd pmdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, pmdVar, "request " + j + " completed");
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

    public final void e(int i2, pmd pmdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                end endVar = this.g;
                o5f.h(endVar);
                endVar.b0(this.c, this.e, i2, pmdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                try {
                    fsa fsaVar = this.h;
                    if (fsaVar != null) {
                        this.d.removeCallbacks(fsaVar);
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
