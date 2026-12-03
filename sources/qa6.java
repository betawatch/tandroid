// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qa6 implements aea {
    public final aea a;
    public final aea b;

    public qa6(aea aeaVar, aea aeaVar2) {
        aeaVar.getClass();
        aeaVar2.getClass();
        this.a = aeaVar;
        this.b = aeaVar2;
    }

    @Override // aea
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // aea
    public final boolean c() {
        return false;
    }

    @Override // aea
    public final int d(String str) {
        str.getClass();
        Integer b = gjb.b(str);
        if (b != null) {
            return b.intValue();
        }
        nf6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // aea
    public final h5f e() {
        return pjb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qa6)) {
            return false;
        }
        qa6 qa6Var = (qa6) obj;
        return ov5.a(this.a, qa6Var.a) && ov5.a(this.b, qa6Var.b);
    }

    @Override // aea
    public final int f() {
        return 2;
    }

    @Override // aea
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // aea
    public final List getAnnotations() {
        return a54.a;
    }

    @Override // aea
    public final List h(int i) {
        if (i >= 0) {
            return a54.a;
        }
        bqa.h(ig4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // aea
    public final aea i(int i) {
        if (i < 0) {
            bqa.h(ig4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        jnb.g("Unreached");
        return null;
    }

    @Override // aea
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
