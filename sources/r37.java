// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class r37 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public r37(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final r37 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new r37(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(r37 r37Var) {
        if (r37Var == null) {
            return false;
        }
        if (this == r37Var) {
            return true;
        }
        return this.a.equals(r37Var.a) && this.b == r37Var.b && this.c == r37Var.c && this.d == r37Var.d;
    }

    public final boolean c() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r37)) {
            return false;
        }
        r37 r37Var = (r37) obj;
        return b(r37Var) && this.e == r37Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public r37(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public r37(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public r37(Object obj) {
        this(-1L, obj);
    }
}
