// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cv8 implements uga {
    public final String a;
    public final bv8 b;

    public cv8(String str, bv8 bv8Var) {
        bv8Var.getClass();
        this.a = str;
        this.b = bv8Var;
    }

    @Override // uga
    public final String a() {
        return this.a;
    }

    @Override // uga
    public final boolean c() {
        return false;
    }

    @Override // uga
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // uga
    public final gxh e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv8)) {
            return false;
        }
        cv8 cv8Var = (cv8) obj;
        return this.a.equals(cv8Var.a) && uy5.a(this.b, cv8Var.b);
    }

    @Override // uga
    public final int f() {
        return 0;
    }

    @Override // uga
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // uga
    public final List getAnnotations() {
        return c64.a;
    }

    @Override // uga
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // uga
    public final uga i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // uga
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
