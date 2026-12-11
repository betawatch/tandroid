// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class iu8 implements gga {
    public final String a;
    public final hu8 b;

    public iu8(String str, hu8 hu8Var) {
        hu8Var.getClass();
        this.a = str;
        this.b = hu8Var;
    }

    @Override // gga
    public final String a() {
        return this.a;
    }

    @Override // gga
    public final boolean c() {
        return false;
    }

    @Override // gga
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // gga
    public final s7f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iu8)) {
            return false;
        }
        iu8 iu8Var = (iu8) obj;
        return this.a.equals(iu8Var.a) && fx5.a(this.b, iu8Var.b);
    }

    @Override // gga
    public final int f() {
        return 0;
    }

    @Override // gga
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // gga
    public final List getAnnotations() {
        return h54.a;
    }

    @Override // gga
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // gga
    public final gga i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // gga
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
