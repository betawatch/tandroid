// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kd6 implements pha {
    public final pha a;
    public final pha b;

    public kd6(pha phaVar, pha phaVar2) {
        phaVar.getClass();
        phaVar2.getClass();
        this.a = phaVar;
        this.b = phaVar2;
    }

    @Override // pha
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // pha
    public final boolean c() {
        return false;
    }

    @Override // pha
    public final int d(String str) {
        str.getClass();
        Integer b = pnb.b(str);
        if (b != null) {
            return b.intValue();
        }
        hi6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // pha
    public final z9f e() {
        return ynb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd6)) {
            return false;
        }
        kd6 kd6Var = (kd6) obj;
        return ey5.a(this.a, kd6Var.a) && ey5.a(this.b, kd6Var.b);
    }

    @Override // pha
    public final int f() {
        return 2;
    }

    @Override // pha
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // pha
    public final List getAnnotations() {
        return y54.a;
    }

    @Override // pha
    public final List h(int i) {
        if (i >= 0) {
            return y54.a;
        }
        kja.j(jo4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // pha
    public final pha i(int i) {
        if (i < 0) {
            kja.j(jo4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        trb.b("Unreached");
        return null;
    }

    @Override // pha
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
