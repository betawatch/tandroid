// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rj6 implements ypa {
    public final ypa a;
    public final ypa b;

    public rj6(ypa ypaVar, ypa ypaVar2) {
        ypaVar.getClass();
        ypaVar2.getClass();
        this.a = ypaVar;
        this.b = ypaVar2;
    }

    @Override // ypa
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // ypa
    public final boolean c() {
        return false;
    }

    @Override // ypa
    public final int d(String str) {
        str.getClass();
        Integer b = fwb.b(str);
        if (b != null) {
            return b.intValue();
        }
        no6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // ypa
    public final e5h e() {
        return owb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj6)) {
            return false;
        }
        rj6 rj6Var = (rj6) obj;
        return g46.a(this.a, rj6Var.a) && g46.a(this.b, rj6Var.b);
    }

    @Override // ypa
    public final int f() {
        return 2;
    }

    @Override // ypa
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // ypa
    public final List getAnnotations() {
        return r94.a;
    }

    @Override // ypa
    public final List h(int i) {
        if (i >= 0) {
            return r94.a;
        }
        pfa.p(jl4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // ypa
    public final ypa i(int i) {
        if (i < 0) {
            pfa.p(jl4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        ujd.b("Unreached");
        return null;
    }

    @Override // ypa
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
