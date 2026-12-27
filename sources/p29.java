// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p29 implements ypa {
    public final String a;
    public final o29 b;

    public p29(String str, o29 o29Var) {
        o29Var.getClass();
        this.a = str;
        this.b = o29Var;
    }

    @Override // ypa
    public final String a() {
        return this.a;
    }

    @Override // ypa
    public final boolean c() {
        return false;
    }

    @Override // ypa
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // ypa
    public final e5h e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p29)) {
            return false;
        }
        p29 p29Var = (p29) obj;
        return this.a.equals(p29Var.a) && g46.a(this.b, p29Var.b);
    }

    @Override // ypa
    public final int f() {
        return 0;
    }

    @Override // ypa
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // ypa
    public final List getAnnotations() {
        return r94.a;
    }

    @Override // ypa
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // ypa
    public final ypa i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // ypa
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
