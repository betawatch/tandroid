// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ru8 implements oga {
    public final String a;
    public final qu8 b;

    public ru8(String str, qu8 qu8Var) {
        qu8Var.getClass();
        this.a = str;
        this.b = qu8Var;
    }

    @Override // oga
    public final String a() {
        return this.a;
    }

    @Override // oga
    public final boolean c() {
        return false;
    }

    @Override // oga
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // oga
    public final b8f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ru8)) {
            return false;
        }
        ru8 ru8Var = (ru8) obj;
        return this.a.equals(ru8Var.a) && hx5.a(this.b, ru8Var.b);
    }

    @Override // oga
    public final int f() {
        return 0;
    }

    @Override // oga
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // oga
    public final List getAnnotations() {
        return j54.a;
    }

    @Override // oga
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // oga
    public final oga i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // oga
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
