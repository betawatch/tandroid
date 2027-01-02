// default package

import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class emf {
    public final ak2 a;
    public final wo4 b;
    public final da9 c;
    public final xp5 d;
    public final o9f e;
    public final ll2 f;
    public final String g;
    public final int h;
    public final LogSessionId i;
    public pdb j;
    public volatile ba3 k;
    public volatile int l;
    public volatile boolean m;

    public emf(ak2 ak2Var, wo4 wo4Var, da9 da9Var, xp5 xp5Var, o9f o9fVar, ll2 ll2Var, LogSessionId logSessionId) {
        String str;
        nl2 nl2Var = wo4Var.L;
        d7i.f(nl2Var != null);
        this.a = ak2Var;
        this.b = wo4Var;
        this.c = da9Var;
        this.d = xp5Var;
        this.e = o9fVar;
        this.f = ll2Var;
        this.i = logSessionId;
        String str2 = wo4Var.t;
        str2.getClass();
        String str3 = "video/hevc";
        if (o9fVar != null && (str = o9fVar.c) != null) {
            str2 = str;
        } else if (ch7.k(str2)) {
            str2 = "video/hevc";
        }
        int i = o9fVar != null ? o9fVar.d : 0;
        if (i == 0 && nl2.h(nl2Var) && f34.f(str2, nl2Var).isEmpty()) {
            if (f34.f("video/hevc", nl2Var).isEmpty()) {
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

    public final pdb a(int i, int i2) {
        nl2 nl2Var;
        if (this.m) {
            return null;
        }
        pdb pdbVar = this.j;
        if (pdbVar != null) {
            return pdbVar;
        }
        if (i < i2) {
            this.l = 90;
            i2 = i;
            i = i2;
        }
        if (this.b.G % jq7.J2 == this.l % jq7.J2) {
            this.l = this.b.G;
        }
        if (!this.c.contains(Integer.valueOf(this.l))) {
            int i3 = (this.l + jq7.J2) % 360;
            if (this.c.contains(Integer.valueOf(i3))) {
                this.l = i3;
            } else {
                this.l = ((Integer) this.c.get(0)).intValue();
                int i4 = i2;
                i2 = i;
                i = i4;
            }
        }
        vo4 vo4Var = new vo4();
        vo4Var.z = i;
        vo4Var.A = i2;
        vo4Var.F = 0;
        vo4Var.a(this.b.F);
        vo4Var.s = ch7.n(this.g);
        wo4 wo4Var = this.b;
        if (nl2.h(wo4Var.L) && this.h != 0) {
            nl2Var = nl2.h;
        } else if (nl2.i.equals(wo4Var.L)) {
            nl2Var = nl2.h;
        } else {
            nl2Var = wo4Var.L;
            nl2Var.getClass();
        }
        vo4Var.K = nl2Var;
        wo4 wo4Var2 = new wo4(vo4Var);
        ak2 ak2Var = this.a;
        vo4 a = wo4Var2.a();
        a.s = ch7.n(ns9.i(wo4Var2, this.d));
        this.k = ak2Var.n(new wo4(a), this.i);
        wo4 wo4Var3 = this.k.c;
        o9f o9fVar = this.e;
        if (o9fVar != null) {
            ll2 ll2Var = this.f;
            boolean z = this.l != 0;
            int i5 = this.h;
            wr a2 = o9fVar.a();
            if (o9fVar.d != i5) {
                a2.b = i5;
            }
            if (!Objects.equals(wo4Var2.t, wo4Var3.t)) {
                a2.u(wo4Var3.t);
            }
            if (z) {
                int i6 = wo4Var2.A;
                int i7 = wo4Var3.A;
                if (i6 != i7) {
                    a2.a = i7;
                }
            } else {
                int i8 = wo4Var2.B;
                int i9 = wo4Var3.B;
                if (i8 != i9) {
                    a2.a = i9;
                }
            }
            ll2Var.F(a2.e());
        }
        Surface surface = this.k.e;
        surface.getClass();
        this.j = new pdb(surface, wo4Var3.A, wo4Var3.B, this.l, true);
        if (this.m) {
            this.k.i();
        }
        return this.j;
    }

    public final void b() {
        if (this.k != null) {
            ba3 ba3Var = this.k;
            if (!ba3Var.i.get()) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            t83.a(ba3Var.g, ba3Var.h);
            try {
                ba3Var.d.signalEndOfInputStream();
            } catch (RuntimeException e) {
                dog.c("DefaultCodec", "MediaCodec error", e);
                throw ba3Var.b(e);
            }
        }
    }
}
