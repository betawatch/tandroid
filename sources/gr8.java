// default package

import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class gr8 implements mda {
    public final String a;
    public final fr8 b;

    public gr8(String str, fr8 fr8Var) {
        fr8Var.getClass();
        this.a = str;
        this.b = fr8Var;
    }

    @Override // mda
    public final String a() {
        return this.a;
    }

    @Override // mda
    public final boolean c() {
        return false;
    }

    @Override // mda
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // mda
    public final k4f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr8)) {
            return false;
        }
        gr8 gr8Var = (gr8) obj;
        return this.a.equals(gr8Var.a) && uu5.a(this.b, gr8Var.b);
    }

    @Override // mda
    public final int f() {
        return 0;
    }

    @Override // mda
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // mda
    public final List getAnnotations() {
        return f44.a;
    }

    @Override // mda
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // mda
    public final mda i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // mda
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
