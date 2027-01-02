// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b86 implements u7a {
    public final u7a a;
    public final u7a b;

    public b86(u7a u7aVar, u7a u7aVar2) {
        u7aVar.getClass();
        u7aVar2.getClass();
        this.a = u7aVar;
        this.b = u7aVar2;
    }

    @Override // u7a
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // u7a
    public final boolean c() {
        return false;
    }

    @Override // u7a
    public final int d(String str) {
        str.getClass();
        Integer b = xab.b(str);
        if (b != null) {
            return b.intValue();
        }
        ld6.l(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // u7a
    public final lai e() {
        return hbb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b86)) {
            return false;
        }
        b86 b86Var = (b86) obj;
        return mt5.a(this.a, b86Var.a) && mt5.a(this.b, b86Var.b);
    }

    @Override // u7a
    public final int f() {
        return 2;
    }

    @Override // u7a
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // u7a
    public final List getAnnotations() {
        return m24.a;
    }

    @Override // u7a
    public final List h(int i) {
        if (i >= 0) {
            return m24.a;
        }
        d7a.n(vd4.q(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // u7a
    public final u7a i(int i) {
        if (i < 0) {
            d7a.n(vd4.q(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        fce.b("Unreached");
        return null;
    }

    @Override // u7a
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
