// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c17 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public c17(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final c17 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new c17(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(c17 c17Var) {
        if (c17Var == null) {
            return false;
        }
        if (this == c17Var) {
            return true;
        }
        return this.a.equals(c17Var.a) && this.b == c17Var.b && this.c == c17Var.c && this.d == c17Var.d;
    }

    public final boolean c() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c17)) {
            return false;
        }
        c17 c17Var = (c17) obj;
        return b(c17Var) && this.e == c17Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public c17(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public c17(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public c17(Object obj) {
        this(-1L, obj);
    }
}
