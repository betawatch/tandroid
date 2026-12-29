// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sd6 implements oia {
    public final oia a;
    public final oia b;

    public sd6(oia oiaVar, oia oiaVar2) {
        oiaVar.getClass();
        oiaVar2.getClass();
        this.a = oiaVar;
        this.b = oiaVar2;
    }

    @Override // oia
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // oia
    public final boolean c() {
        return false;
    }

    @Override // oia
    public final int d(String str) {
        str.getClass();
        Integer b = pnb.b(str);
        if (b != null) {
            return b.intValue();
        }
        ej6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // oia
    public final y0i e() {
        return ynb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd6)) {
            return false;
        }
        sd6 sd6Var = (sd6) obj;
        return vy5.a(this.a, sd6Var.a) && vy5.a(this.b, sd6Var.b);
    }

    @Override // oia
    public final int f() {
        return 2;
    }

    @Override // oia
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // oia
    public final List getAnnotations() {
        return d64.a;
    }

    @Override // oia
    public final List h(int i) {
        if (i >= 0) {
            return d64.a;
        }
        xha.n(sh4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // oia
    public final oia i(int i) {
        if (i < 0) {
            xha.n(sh4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        rfe.b("Unreached");
        return null;
    }

    @Override // oia
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
