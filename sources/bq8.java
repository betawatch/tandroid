// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bq8 implements hca {
    public final String a;
    public final aq8 b;

    public bq8(String str, aq8 aq8Var) {
        aq8Var.getClass();
        this.a = str;
        this.b = aq8Var;
    }

    @Override // hca
    public final String a() {
        return this.a;
    }

    @Override // hca
    public final boolean c() {
        return false;
    }

    @Override // hca
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hca
    public final g3f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bq8)) {
            return false;
        }
        bq8 bq8Var = (bq8) obj;
        return this.a.equals(bq8Var.a) && xt5.a(this.b, bq8Var.b);
    }

    @Override // hca
    public final int f() {
        return 0;
    }

    @Override // hca
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hca
    public final List getAnnotations() {
        return j34.a;
    }

    @Override // hca
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // hca
    public final hca i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hca
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
