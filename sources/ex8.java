// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ex8 {
    public static final dx8 Companion = new dx8();
    public final int a;
    public final String b;

    public /* synthetic */ ex8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            h7f.a(i, 3, cx8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex8)) {
            return false;
        }
        ex8 ex8Var = (ex8) obj;
        return this.a == ex8Var.a && ey5.a(this.b, ex8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public ex8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
