// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a27 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public a27(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final a27 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new a27(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(a27 a27Var) {
        if (a27Var == null) {
            return false;
        }
        if (this == a27Var) {
            return true;
        }
        return this.a.equals(a27Var.a) && this.b == a27Var.b && this.c == a27Var.c && this.d == a27Var.d;
    }

    public final boolean c() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a27)) {
            return false;
        }
        a27 a27Var = (a27) obj;
        return b(a27Var) && this.e == a27Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public a27(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public a27(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public a27(Object obj) {
        this(-1L, obj);
    }
}
