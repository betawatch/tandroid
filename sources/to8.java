// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class to8 implements u7a {
    public final String a;
    public final so8 b;

    public to8(String str, so8 so8Var) {
        so8Var.getClass();
        this.a = str;
        this.b = so8Var;
    }

    @Override // u7a
    public final String a() {
        return this.a;
    }

    @Override // u7a
    public final boolean c() {
        return false;
    }

    @Override // u7a
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // u7a
    public final lai e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof to8)) {
            return false;
        }
        to8 to8Var = (to8) obj;
        return this.a.equals(to8Var.a) && mt5.a(this.b, to8Var.b);
    }

    @Override // u7a
    public final int f() {
        return 0;
    }

    @Override // u7a
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // u7a
    public final List getAnnotations() {
        return m24.a;
    }

    @Override // u7a
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // u7a
    public final u7a i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // u7a
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
