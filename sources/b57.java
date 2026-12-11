// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b57 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public b57(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final b57 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new b57(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(b57 b57Var) {
        if (b57Var == null) {
            return false;
        }
        if (this == b57Var) {
            return true;
        }
        return this.a.equals(b57Var.a) && this.b == b57Var.b && this.c == b57Var.c && this.d == b57Var.d;
    }

    public final boolean c() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b57)) {
            return false;
        }
        b57 b57Var = (b57) obj;
        return b(b57Var) && this.e == b57Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public b57(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public b57(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public b57(Object obj) {
        this(-1L, obj);
    }
}
