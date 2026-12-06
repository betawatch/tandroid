// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class j47 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public j47(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final j47 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new j47(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(j47 j47Var) {
        if (j47Var == null) {
            return false;
        }
        if (this == j47Var) {
            return true;
        }
        return this.a.equals(j47Var.a) && this.b == j47Var.b && this.c == j47Var.c && this.d == j47Var.d;
    }

    public final boolean c() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j47)) {
            return false;
        }
        j47 j47Var = (j47) obj;
        return b(j47Var) && this.e == j47Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public j47(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public j47(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public j47(Object obj) {
        this(-1L, obj);
    }
}
