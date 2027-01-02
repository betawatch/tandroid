// default package

import android.os.Looper;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hng {
    public static final Object i = new Object();
    public final dg6 a;
    public final int b;
    public final String c;
    public smg g;
    public g9g h;
    public long e = -1;
    public long f = 0;
    public final v99 d = new v99(Looper.getMainLooper(), (byte) 3);

    public hng(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new dg6("RequestTracker", str);
    }

    public final void a(long j, smg smgVar) {
        smg smgVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            smgVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = smgVar;
            this.f = currentTimeMillis;
        }
        if (smgVar2 != null) {
            smgVar2.m(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            g9g g9gVar = this.h;
            if (g9gVar != null) {
                this.d.removeCallbacks(g9gVar);
            }
            g9g g9gVar2 = new g9g(this, (byte) 9);
            this.h = g9gVar2;
            this.d.postDelayed(g9gVar2, this.b);
        }
    }

    public final void b(long j, int i2, rhf rhfVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, rhfVar, "request " + j + " completed");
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

    public final void e(int i2, rhf rhfVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                smg smgVar = this.g;
                c7i.h(smgVar);
                smgVar.f(this.c, this.e, i2, rhfVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                try {
                    g9g g9gVar = this.h;
                    if (g9gVar != null) {
                        this.d.removeCallbacks(g9gVar);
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
