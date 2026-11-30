// default package

import android.os.Looper;
import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cjd {
    public static final Object i = new Object();
    public final rg6 a;
    public final int b;
    public final String c;
    public nid g;
    public mqa h;
    public long e = -1;
    public long f = 0;
    public final qc9 d = new qc9(Looper.getMainLooper(), (byte) 3);

    public cjd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new rg6("RequestTracker", str);
    }

    public final void a(long j, nid nidVar) {
        nid nidVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            nidVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = nidVar;
            this.f = currentTimeMillis;
        }
        if (nidVar2 != null) {
            nidVar2.t0(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            mqa mqaVar = this.h;
            if (mqaVar != null) {
                this.d.removeCallbacks(mqaVar);
            }
            mqa mqaVar2 = new mqa((Object) this, (byte) 27);
            this.h = mqaVar2;
            this.d.postDelayed(mqaVar2, this.b);
        }
    }

    public final void b(long j, int i2, zhd zhdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, zhdVar, "request " + j + " completed");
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

    public final void e(int i2, zhd zhdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                nid nidVar = this.g;
                r0f.h(nidVar);
                nidVar.b0(this.c, this.e, i2, zhdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                try {
                    mqa mqaVar = this.h;
                    if (mqaVar != null) {
                        this.d.removeCallbacks(mqaVar);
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
