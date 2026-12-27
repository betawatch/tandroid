// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p39 implements xqa {
    public final String a;
    public final o39 b;

    public p39(String str, o39 o39Var) {
        o39Var.getClass();
        this.a = str;
        this.b = o39Var;
    }

    @Override // xqa
    public final String a() {
        return this.a;
    }

    @Override // xqa
    public final boolean c() {
        return false;
    }

    @Override // xqa
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // xqa
    public final q6h e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p39)) {
            return false;
        }
        p39 p39Var = (p39) obj;
        return this.a.equals(p39Var.a) && i46.a(this.b, p39Var.b);
    }

    @Override // xqa
    public final int f() {
        return 0;
    }

    @Override // xqa
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // xqa
    public final List getAnnotations() {
        return s94.a;
    }

    @Override // xqa
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // xqa
    public final xqa i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // xqa
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
