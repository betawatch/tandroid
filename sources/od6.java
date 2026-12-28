// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class od6 implements uga {
    public final uga a;
    public final uga b;

    public od6(uga ugaVar, uga ugaVar2) {
        ugaVar.getClass();
        ugaVar2.getClass();
        this.a = ugaVar;
        this.b = ugaVar2;
    }

    @Override // uga
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // uga
    public final boolean c() {
        return false;
    }

    @Override // uga
    public final int d(String str) {
        str.getClass();
        Integer b = plb.b(str);
        if (b != null) {
            return b.intValue();
        }
        ji6.l(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // uga
    public final gxh e() {
        return ylb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od6)) {
            return false;
        }
        od6 od6Var = (od6) obj;
        return uy5.a(this.a, od6Var.a) && uy5.a(this.b, od6Var.b);
    }

    @Override // uga
    public final int f() {
        return 2;
    }

    @Override // uga
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // uga
    public final List getAnnotations() {
        return c64.a;
    }

    @Override // uga
    public final List h(int i) {
        if (i >= 0) {
            return c64.a;
        }
        t6a.o(rh4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // uga
    public final uga i(int i) {
        if (i < 0) {
            t6a.o(rh4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        vce.b("Unreached");
        return null;
    }

    @Override // uga
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
