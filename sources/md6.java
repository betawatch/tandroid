// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class md6 implements rha {
    public final rha a;
    public final rha b;

    public md6(rha rhaVar, rha rhaVar2) {
        rhaVar.getClass();
        rhaVar2.getClass();
        this.a = rhaVar;
        this.b = rhaVar2;
    }

    @Override // rha
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // rha
    public final boolean c() {
        return false;
    }

    @Override // rha
    public final int d(String str) {
        str.getClass();
        Integer b = rnb.b(str);
        if (b != null) {
            return b.intValue();
        }
        ji6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // rha
    public final baf e() {
        return aob.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md6)) {
            return false;
        }
        md6 md6Var = (md6) obj;
        return gy5.a(this.a, md6Var.a) && gy5.a(this.b, md6Var.b);
    }

    @Override // rha
    public final int f() {
        return 2;
    }

    @Override // rha
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override // rha
    public final List getAnnotations() {
        return y54.a;
    }

    @Override // rha
    public final List h(int i) {
        if (i >= 0) {
            return y54.a;
        }
        mja.j(jo4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // rha
    public final rha i(int i) {
        if (i < 0) {
            mja.j(jo4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        vrb.b("Unreached");
        return null;
    }

    @Override // rha
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
