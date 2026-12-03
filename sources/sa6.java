// default package

import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sa6 implements bea {
    public final bea a;
    public final bea b;

    public sa6(bea beaVar, bea beaVar2) {
        beaVar.getClass();
        beaVar2.getClass();
        this.a = beaVar;
        this.b = beaVar2;
    }

    @Override // bea
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // bea
    public final boolean c() {
        return false;
    }

    @Override // bea
    public final int d(String str) {
        str.getClass();
        Integer b = hjb.b(str);
        if (b != null) {
            return b.intValue();
        }
        pf6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // bea
    public final h5f e() {
        return qjb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa6)) {
            return false;
        }
        sa6 sa6Var = (sa6) obj;
        return qv5.a(this.a, sa6Var.a) && qv5.a(this.b, sa6Var.b);
    }

    @Override // bea
    public final int f() {
        return 2;
    }

    @Override // bea
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // bea
    public final List getAnnotations() {
        return b54.a;
    }

    @Override // bea
    public final List h(int i) {
        if (i >= 0) {
            return b54.a;
        }
        cqa.h(en4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // bea
    public final bea i(int i) {
        if (i < 0) {
            cqa.h(en4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        knb.g("Unreached");
        return null;
    }

    @Override // bea
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
