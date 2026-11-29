// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cp8 implements hba {
    public final String a;
    public final bp8 b;

    public cp8(String str, bp8 bp8Var) {
        bp8Var.getClass();
        this.a = str;
        this.b = bp8Var;
    }

    @Override // hba
    public final String a() {
        return this.a;
    }

    @Override // hba
    public final boolean c() {
        return false;
    }

    @Override // hba
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hba
    public final y1f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp8)) {
            return false;
        }
        cp8 cp8Var = (cp8) obj;
        return this.a.equals(cp8Var.a) && pt5.a(this.b, cp8Var.b);
    }

    @Override // hba
    public final int f() {
        return 0;
    }

    @Override // hba
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hba
    public final List getAnnotations() {
        return c44.a;
    }

    @Override // hba
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // hba
    public final hba i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // hba
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
