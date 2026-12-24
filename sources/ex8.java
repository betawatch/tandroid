// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ex8 implements nja {
    public final String a;
    public final dx8 b;

    public ex8(String str, dx8 dx8Var) {
        dx8Var.getClass();
        this.a = str;
        this.b = dx8Var;
    }

    @Override // nja
    public final String a() {
        return this.a;
    }

    @Override // nja
    public final boolean c() {
        return false;
    }

    @Override // nja
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // nja
    public final gdf e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex8)) {
            return false;
        }
        ex8 ex8Var = (ex8) obj;
        return this.a.equals(ex8Var.a) && ry5.a(this.b, ex8Var.b);
    }

    @Override // nja
    public final int f() {
        return 0;
    }

    @Override // nja
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // nja
    public final List getAnnotations() {
        return w54.a;
    }

    @Override // nja
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // nja
    public final nja i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // nja
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
