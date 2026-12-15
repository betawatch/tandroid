// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ov8 implements rha {
    public final String a;
    public final nv8 b;

    public ov8(String str, nv8 nv8Var) {
        nv8Var.getClass();
        this.a = str;
        this.b = nv8Var;
    }

    @Override // rha
    public final String a() {
        return this.a;
    }

    @Override // rha
    public final boolean c() {
        return false;
    }

    @Override // rha
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // rha
    public final baf e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov8)) {
            return false;
        }
        ov8 ov8Var = (ov8) obj;
        return this.a.equals(ov8Var.a) && gy5.a(this.b, ov8Var.b);
    }

    @Override // rha
    public final int f() {
        return 0;
    }

    @Override // rha
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // rha
    public final List getAnnotations() {
        return y54.a;
    }

    @Override // rha
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // rha
    public final rha i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // rha
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
