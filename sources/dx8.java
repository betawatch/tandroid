// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dx8 {
    public static final cx8 Companion = new cx8();
    public final int a;
    public final String b;

    public /* synthetic */ dx8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            f7f.a(i, 3, bx8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dx8)) {
            return false;
        }
        dx8 dx8Var = (dx8) obj;
        return this.a == dx8Var.a && dy5.a(this.b, dx8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public dx8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
