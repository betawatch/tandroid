// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hd6 implements lha {
    public final lha a;
    public final lha b;

    public hd6(lha lhaVar, lha lhaVar2) {
        lhaVar.getClass();
        lhaVar2.getClass();
        this.a = lhaVar;
        this.b = lhaVar2;
    }

    @Override // lha
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // lha
    public final boolean c() {
        return false;
    }

    @Override // lha
    public final int d(String str) {
        str.getClass();
        Integer b = fnb.b(str);
        if (b != null) {
            return b.intValue();
        }
        ei6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // lha
    public final n9f e() {
        return onb.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd6)) {
            return false;
        }
        hd6 hd6Var = (hd6) obj;
        return by5.a(this.a, hd6Var.a) && by5.a(this.b, hd6Var.b);
    }

    @Override // lha
    public final int f() {
        return 2;
    }

    @Override // lha
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // lha
    public final List getAnnotations() {
        return v54.a;
    }

    @Override // lha
    public final List h(int i) {
        if (i >= 0) {
            return v54.a;
        }
        gja.j(go4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // lha
    public final lha i(int i) {
        if (i < 0) {
            gja.j(go4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        irb.b("Unreached");
        return null;
    }

    @Override // lha
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
