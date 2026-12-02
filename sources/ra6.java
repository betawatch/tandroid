// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ra6 implements bea {
    public final bea a;
    public final bea b;

    public ra6(bea beaVar, bea beaVar2) {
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
        of6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // bea
    public final i5f e() {
        return qjb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra6)) {
            return false;
        }
        ra6 ra6Var = (ra6) obj;
        return pv5.a(this.a, ra6Var.a) && pv5.a(this.b, ra6Var.b);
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
        return a54.a;
    }

    @Override // bea
    public final List h(int i) {
        if (i >= 0) {
            return a54.a;
        }
        cqa.h(jg4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // bea
    public final bea i(int i) {
        if (i < 0) {
            cqa.h(jg4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
