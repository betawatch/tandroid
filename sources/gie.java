// default package

import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gie {
    public final wo2 a;
    public final bx4 b;
    public final up9 c;
    public final r06 d;
    public final m5e e;
    public final iq2 f;
    public final String g;
    public final int h;
    public final LogSessionId i;
    public ryb j;
    public volatile qf3 k;
    public volatile int l;
    public volatile boolean m;

    public gie(wo2 wo2Var, bx4 bx4Var, up9 up9Var, r06 r06Var, m5e m5eVar, iq2 iq2Var, LogSessionId logSessionId) {
        String str;
        kq2 kq2Var = bx4Var.L;
        v2h.f(kq2Var != null);
        this.a = wo2Var;
        this.b = bx4Var;
        this.c = up9Var;
        this.d = r06Var;
        this.e = m5eVar;
        this.f = iq2Var;
        this.i = logSessionId;
        String str2 = bx4Var.t;
        str2.getClass();
        String str3 = "video/hevc";
        if (m5eVar != null && (str = m5eVar.c) != null) {
            str2 = str;
        } else if (ht7.k(str2)) {
            str2 = "video/hevc";
        }
        int i = m5eVar != null ? m5eVar.d : 0;
        if (i == 0 && kq2.h(kq2Var) && ja4.f(str2, kq2Var).isEmpty()) {
            if (ja4.f("video/hevc", kq2Var).isEmpty()) {
                i = 2;
            }
            Pair create = Pair.create(str3, Integer.valueOf(i));
            this.g = (String) create.first;
            this.h = ((Integer) create.second).intValue();
        }
        str3 = str2;
        Pair create2 = Pair.create(str3, Integer.valueOf(i));
        this.g = (String) create2.first;
        this.h = ((Integer) create2.second).intValue();
    }

    public final ryb a(int i, int i2) {
        kq2 kq2Var;
        if (this.m) {
            return null;
        }
        ryb rybVar = this.j;
        if (rybVar != null) {
            return rybVar;
        }
        if (i < i2) {
            this.l = 90;
            i2 = i;
            i = i2;
        }
        if (this.b.G % q28.J2 == this.l % q28.J2) {
            this.l = this.b.G;
        }
        if (!this.c.contains(Integer.valueOf(this.l))) {
            int i3 = (this.l + q28.J2) % 360;
            if (this.c.contains(Integer.valueOf(i3))) {
                this.l = i3;
            } else {
                this.l = ((Integer) this.c.get(0)).intValue();
                int i4 = i2;
                i2 = i;
                i = i4;
            }
        }
        ax4 ax4Var = new ax4();
        ax4Var.z = i;
        ax4Var.A = i2;
        ax4Var.F = 0;
        ax4Var.a(this.b.F);
        ax4Var.s = ht7.n(this.g);
        bx4 bx4Var = this.b;
        if (kq2.h(bx4Var.L) && this.h != 0) {
            kq2Var = kq2.h;
        } else if (kq2.i.equals(bx4Var.L)) {
            kq2Var = kq2.h;
        } else {
            kq2Var = bx4Var.L;
            kq2Var.getClass();
        }
        ax4Var.K = kq2Var;
        bx4 bx4Var2 = new bx4(ax4Var);
        wo2 wo2Var = this.a;
        ax4 a = bx4Var2.a();
        a.s = ht7.n(q9a.i(bx4Var2, this.d));
        this.k = wo2Var.e(new bx4(a), this.i);
        bx4 bx4Var3 = this.k.c;
        m5e m5eVar = this.e;
        if (m5eVar != null) {
            iq2 iq2Var = this.f;
            boolean z = this.l != 0;
            int i5 = this.h;
            hs a2 = m5eVar.a();
            if (m5eVar.d != i5) {
                a2.b = i5;
            }
            if (!Objects.equals(bx4Var2.t, bx4Var3.t)) {
                a2.t(bx4Var3.t);
            }
            if (z) {
                int i6 = bx4Var2.A;
                int i7 = bx4Var3.A;
                if (i6 != i7) {
                    a2.a = i7;
                }
            } else {
                int i8 = bx4Var2.B;
                int i9 = bx4Var3.B;
                if (i8 != i9) {
                    a2.a = i9;
                }
            }
            iq2Var.A(a2.e());
        }
        Surface surface = this.k.e;
        surface.getClass();
        this.j = new ryb(surface, bx4Var3.A, bx4Var3.B, this.l, true);
        if (this.m) {
            this.k.i();
        }
        return this.j;
    }

    public final void b() {
        if (this.k != null) {
            qf3 qf3Var = this.k;
            if (!qf3Var.i.get()) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            ie3.a(qf3Var.g, qf3Var.h);
            try {
                qf3Var.d.signalEndOfInputStream();
            } catch (RuntimeException e) {
                flf.c("DefaultCodec", "MediaCodec error", e);
                throw qf3Var.b(e);
            }
        }
    }
}
