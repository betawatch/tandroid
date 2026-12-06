// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hb6 implements tfa {
    public final tfa a;
    public final tfa b;

    public hb6(tfa tfaVar, tfa tfaVar2) {
        tfaVar.getClass();
        tfaVar2.getClass();
        this.a = tfaVar;
        this.b = tfaVar2;
    }

    @Override // tfa
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // tfa
    public final boolean c() {
        return false;
    }

    @Override // tfa
    public final int d(String str) {
        str.getClass();
        Integer b = clb.b(str);
        if (b != null) {
            return b.intValue();
        }
        eg6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // tfa
    public final g7f e() {
        return llb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hb6)) {
            return false;
        }
        hb6 hb6Var = (hb6) obj;
        return dw5.a(this.a, hb6Var.a) && dw5.a(this.b, hb6Var.b);
    }

    @Override // tfa
    public final int f() {
        return 2;
    }

    @Override // tfa
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // tfa
    public final List getAnnotations() {
        return f54.a;
    }

    @Override // tfa
    public final List h(int i) {
        if (i >= 0) {
            return f54.a;
        }
        dma.i(xg4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // tfa
    public final tfa i(int i) {
        if (i < 0) {
            dma.i(xg4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        fpb.c("Unreached");
        return null;
    }

    @Override // tfa
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
