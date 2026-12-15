// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mv8 implements pha {
    public final String a;
    public final lv8 b;

    public mv8(String str, lv8 lv8Var) {
        lv8Var.getClass();
        this.a = str;
        this.b = lv8Var;
    }

    @Override // pha
    public final String a() {
        return this.a;
    }

    @Override // pha
    public final boolean c() {
        return false;
    }

    @Override // pha
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // pha
    public final z9f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mv8)) {
            return false;
        }
        mv8 mv8Var = (mv8) obj;
        return this.a.equals(mv8Var.a) && ey5.a(this.b, mv8Var.b);
    }

    @Override // pha
    public final int f() {
        return 0;
    }

    @Override // pha
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // pha
    public final List getAnnotations() {
        return y54.a;
    }

    @Override // pha
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // pha
    public final pha i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // pha
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
