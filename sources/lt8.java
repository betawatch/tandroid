// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lt8 implements tfa {
    public final String a;
    public final kt8 b;

    public lt8(String str, kt8 kt8Var) {
        kt8Var.getClass();
        this.a = str;
        this.b = kt8Var;
    }

    @Override // tfa
    public final String a() {
        return this.a;
    }

    @Override // tfa
    public final boolean c() {
        return false;
    }

    @Override // tfa
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // tfa
    public final g7f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lt8)) {
            return false;
        }
        lt8 lt8Var = (lt8) obj;
        return this.a.equals(lt8Var.a) && dw5.a(this.b, lt8Var.b);
    }

    @Override // tfa
    public final int f() {
        return 0;
    }

    @Override // tfa
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // tfa
    public final List getAnnotations() {
        return f54.a;
    }

    @Override // tfa
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // tfa
    public final tfa i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // tfa
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
