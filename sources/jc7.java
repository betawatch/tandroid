// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jc7 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public jc7(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final jc7 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new jc7(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(jc7 jc7Var) {
        if (jc7Var == null) {
            return false;
        }
        if (this == jc7Var) {
            return true;
        }
        return this.a.equals(jc7Var.a) && this.b == jc7Var.b && this.c == jc7Var.c && this.d == jc7Var.d;
    }

    public final boolean c() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jc7)) {
            return false;
        }
        jc7 jc7Var = (jc7) obj;
        return b(jc7Var) && this.e == jc7Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public jc7(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public jc7(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public jc7(Object obj) {
        this(-1L, obj);
    }
}
