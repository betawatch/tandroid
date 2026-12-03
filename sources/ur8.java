// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ur8 implements aea {
    public final String a;
    public final tr8 b;

    public ur8(String str, tr8 tr8Var) {
        tr8Var.getClass();
        this.a = str;
        this.b = tr8Var;
    }

    @Override // aea
    public final String a() {
        return this.a;
    }

    @Override // aea
    public final boolean c() {
        return false;
    }

    @Override // aea
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // aea
    public final h5f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur8)) {
            return false;
        }
        ur8 ur8Var = (ur8) obj;
        return this.a.equals(ur8Var.a) && ov5.a(this.b, ur8Var.b);
    }

    @Override // aea
    public final int f() {
        return 0;
    }

    @Override // aea
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // aea
    public final List getAnnotations() {
        return a54.a;
    }

    @Override // aea
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // aea
    public final aea i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // aea
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
