// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lv8 implements oha {
    public final String a;
    public final kv8 b;

    public lv8(String str, kv8 kv8Var) {
        kv8Var.getClass();
        this.a = str;
        this.b = kv8Var;
    }

    @Override // oha
    public final String a() {
        return this.a;
    }

    @Override // oha
    public final boolean c() {
        return false;
    }

    @Override // oha
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // oha
    public final x9f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv8)) {
            return false;
        }
        lv8 lv8Var = (lv8) obj;
        return this.a.equals(lv8Var.a) && dy5.a(this.b, lv8Var.b);
    }

    @Override // oha
    public final int f() {
        return 0;
    }

    @Override // oha
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // oha
    public final List getAnnotations() {
        return x54.a;
    }

    @Override // oha
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // oha
    public final oha i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // oha
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
