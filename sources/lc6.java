// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lc6 implements gga {
    public final gga a;
    public final gga b;

    public lc6(gga ggaVar, gga ggaVar2) {
        ggaVar.getClass();
        ggaVar2.getClass();
        this.a = ggaVar;
        this.b = ggaVar2;
    }

    @Override // gga
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // gga
    public final boolean c() {
        return false;
    }

    @Override // gga
    public final int d(String str) {
        str.getClass();
        Integer b = tlb.b(str);
        if (b != null) {
            return b.intValue();
        }
        ih6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // gga
    public final s7f e() {
        return cmb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lc6)) {
            return false;
        }
        lc6 lc6Var = (lc6) obj;
        return fx5.a(this.a, lc6Var.a) && fx5.a(this.b, lc6Var.b);
    }

    @Override // gga
    public final int f() {
        return 2;
    }

    @Override // gga
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // gga
    public final List getAnnotations() {
        return h54.a;
    }

    @Override // gga
    public final List h(int i) {
        if (i >= 0) {
            return h54.a;
        }
        sma.i(ah4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // gga
    public final gga i(int i) {
        if (i < 0) {
            sma.i(ah4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        xpb.d("Unreached");
        return null;
    }

    @Override // gga
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
