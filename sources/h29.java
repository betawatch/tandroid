// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h29 implements opa {
    public final String a;
    public final g29 b;

    public h29(String str, g29 g29Var) {
        g29Var.getClass();
        this.a = str;
        this.b = g29Var;
    }

    @Override // opa
    public final String a() {
        return this.a;
    }

    @Override // opa
    public final boolean c() {
        return false;
    }

    @Override // opa
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // opa
    public final skf e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h29)) {
            return false;
        }
        h29 h29Var = (h29) obj;
        return this.a.equals(h29Var.a) && j36.a(this.b, h29Var.b);
    }

    @Override // opa
    public final int f() {
        return 0;
    }

    @Override // opa
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // opa
    public final List getAnnotations() {
        return r84.a;
    }

    @Override // opa
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // opa
    public final opa i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // opa
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
