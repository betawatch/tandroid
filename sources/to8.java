// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class to8 implements bba {
    public final String a;
    public final so8 b;

    public to8(String str, so8 so8Var) {
        so8Var.getClass();
        this.a = str;
        this.b = so8Var;
    }

    @Override // bba
    public final String a() {
        return this.a;
    }

    @Override // bba
    public final boolean c() {
        return false;
    }

    @Override // bba
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // bba
    public final m1f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof to8)) {
            return false;
        }
        to8 to8Var = (to8) obj;
        return this.a.equals(to8Var.a) && us5.a(this.b, to8Var.b);
    }

    @Override // bba
    public final int f() {
        return 0;
    }

    @Override // bba
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // bba
    public final List getAnnotations() {
        return g34.a;
    }

    @Override // bba
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // bba
    public final bba i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // bba
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
