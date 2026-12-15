// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jd6 implements oha {
    public final oha a;
    public final oha b;

    public jd6(oha ohaVar, oha ohaVar2) {
        ohaVar.getClass();
        ohaVar2.getClass();
        this.a = ohaVar;
        this.b = ohaVar2;
    }

    @Override // oha
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // oha
    public final boolean c() {
        return false;
    }

    @Override // oha
    public final int d(String str) {
        str.getClass();
        Integer b = mnb.b(str);
        if (b != null) {
            return b.intValue();
        }
        gi6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // oha
    public final x9f e() {
        return vnb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jd6)) {
            return false;
        }
        jd6 jd6Var = (jd6) obj;
        return dy5.a(this.a, jd6Var.a) && dy5.a(this.b, jd6Var.b);
    }

    @Override // oha
    public final int f() {
        return 2;
    }

    @Override // oha
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // oha
    public final List getAnnotations() {
        return x54.a;
    }

    @Override // oha
    public final List h(int i) {
        if (i >= 0) {
            return x54.a;
        }
        jja.j(io4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // oha
    public final oha i(int i) {
        if (i < 0) {
            jja.j(io4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        prb.b("Unreached");
        return null;
    }

    @Override // oha
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
