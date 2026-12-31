// default package

import android.os.Looper;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mng {
    public static final Object i = new Object();
    public final ii6 a;
    public final int b;
    public final String c;
    public xmg g;
    public cgg h;
    public long e = -1;
    public long f = 0;
    public final od9 d = new od9(Looper.getMainLooper(), (byte) 3);

    public mng(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new ii6("RequestTracker", str);
    }

    public final void a(long j, xmg xmgVar) {
        xmg xmgVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            xmgVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = xmgVar;
            this.f = currentTimeMillis;
        }
        if (xmgVar2 != null) {
            xmgVar2.F(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            cgg cggVar = this.h;
            if (cggVar != null) {
                this.d.removeCallbacks(cggVar);
            }
            cgg cggVar2 = new cgg(this, (byte) 5);
            this.h = cggVar2;
            this.d.postDelayed(cggVar2, this.b);
        }
    }

    public final void b(long j, int i2, shf shfVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, shfVar, "request " + j + " completed");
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

    public final void e(int i2, shf shfVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                xmg xmgVar = this.g;
                z6i.h(xmgVar);
                xmgVar.C(this.c, this.e, i2, shfVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                try {
                    cgg cggVar = this.h;
                    if (cggVar != null) {
                        this.d.removeCallbacks(cggVar);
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
