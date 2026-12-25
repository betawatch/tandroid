// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u29 implements fqa {
    public final String a;
    public final t29 b;

    public u29(String str, t29 t29Var) {
        t29Var.getClass();
        this.a = str;
        this.b = t29Var;
    }

    @Override // fqa
    public final String a() {
        return this.a;
    }

    @Override // fqa
    public final boolean c() {
        return false;
    }

    @Override // fqa
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // fqa
    public final xlf e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u29)) {
            return false;
        }
        u29 u29Var = (u29) obj;
        return this.a.equals(u29Var.a) && n46.a(this.b, u29Var.b);
    }

    @Override // fqa
    public final int f() {
        return 0;
    }

    @Override // fqa
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // fqa
    public final List getAnnotations() {
        return w94.a;
    }

    @Override // fqa
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // fqa
    public final fqa i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // fqa
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
