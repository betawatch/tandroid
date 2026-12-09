// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mc6 implements oga {
    public final oga a;
    public final oga b;

    public mc6(oga ogaVar, oga ogaVar2) {
        ogaVar.getClass();
        ogaVar2.getClass();
        this.a = ogaVar;
        this.b = ogaVar2;
    }

    @Override // oga
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // oga
    public final boolean c() {
        return false;
    }

    @Override // oga
    public final int d(String str) {
        str.getClass();
        Integer b = ylb.b(str);
        if (b != null) {
            return b.intValue();
        }
        jh6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // oga
    public final b8f e() {
        return hmb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mc6)) {
            return false;
        }
        mc6 mc6Var = (mc6) obj;
        return hx5.a(this.a, mc6Var.a) && hx5.a(this.b, mc6Var.b);
    }

    @Override // oga
    public final int f() {
        return 2;
    }

    @Override // oga
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // oga
    public final List getAnnotations() {
        return j54.a;
    }

    @Override // oga
    public final List h(int i) {
        if (i >= 0) {
            return j54.a;
        }
        zma.i(bh4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // oga
    public final oga i(int i) {
        if (i < 0) {
            zma.i(bh4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        bqb.d("Unreached");
        return null;
    }

    @Override // oga
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
