// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class iv8 implements lha {
    public final String a;
    public final hv8 b;

    public iv8(String str, hv8 hv8Var) {
        hv8Var.getClass();
        this.a = str;
        this.b = hv8Var;
    }

    @Override // lha
    public final String a() {
        return this.a;
    }

    @Override // lha
    public final boolean c() {
        return false;
    }

    @Override // lha
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // lha
    public final n9f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv8)) {
            return false;
        }
        iv8 iv8Var = (iv8) obj;
        return this.a.equals(iv8Var.a) && by5.a(this.b, iv8Var.b);
    }

    @Override // lha
    public final int f() {
        return 0;
    }

    @Override // lha
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // lha
    public final List getAnnotations() {
        return v54.a;
    }

    @Override // lha
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // lha
    public final lha i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // lha
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
