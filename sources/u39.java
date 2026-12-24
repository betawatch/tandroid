// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u39 implements fra {
    public final String a;
    public final t39 b;

    public u39(String str, t39 t39Var) {
        t39Var.getClass();
        this.a = str;
        this.b = t39Var;
    }

    @Override // fra
    public final String a() {
        return this.a;
    }

    @Override // fra
    public final boolean c() {
        return false;
    }

    @Override // fra
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // fra
    public final fnf e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u39)) {
            return false;
        }
        u39 u39Var = (u39) obj;
        return this.a.equals(u39Var.a) && q46.a(this.b, u39Var.b);
    }

    @Override // fra
    public final int f() {
        return 0;
    }

    @Override // fra
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // fra
    public final List getAnnotations() {
        return y94.a;
    }

    @Override // fra
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // fra
    public final fra i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // fra
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
