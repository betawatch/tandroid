// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ft8 implements ifa {
    public final String a;
    public final et8 b;

    public ft8(String str, et8 et8Var) {
        et8Var.getClass();
        this.a = str;
        this.b = et8Var;
    }

    @Override // ifa
    public final String a() {
        return this.a;
    }

    @Override // ifa
    public final boolean c() {
        return false;
    }

    @Override // ifa
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // ifa
    public final c7f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ft8)) {
            return false;
        }
        ft8 ft8Var = (ft8) obj;
        return this.a.equals(ft8Var.a) && yv5.a(this.b, ft8Var.b);
    }

    @Override // ifa
    public final int f() {
        return 0;
    }

    @Override // ifa
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // ifa
    public final List getAnnotations() {
        return b54.a;
    }

    @Override // ifa
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // ifa
    public final ifa i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // ifa
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
