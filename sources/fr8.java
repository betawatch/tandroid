// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fr8 implements lda {
    public final String a;
    public final er8 b;

    public fr8(String str, er8 er8Var) {
        er8Var.getClass();
        this.a = str;
        this.b = er8Var;
    }

    @Override // lda
    public final String a() {
        return this.a;
    }

    @Override // lda
    public final boolean c() {
        return false;
    }

    @Override // lda
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // lda
    public final j4f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fr8)) {
            return false;
        }
        fr8 fr8Var = (fr8) obj;
        return this.a.equals(fr8Var.a) && vu5.a(this.b, fr8Var.b);
    }

    @Override // lda
    public final int f() {
        return 0;
    }

    @Override // lda
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // lda
    public final List getAnnotations() {
        return g44.a;
    }

    @Override // lda
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // lda
    public final lda i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // lda
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
