// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pt8 {
    public static final ot8 Companion = new ot8();
    public final int a;
    public final String b;

    public /* synthetic */ pt8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            o2f.a(i, 3, nt8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt8)) {
            return false;
        }
        pt8 pt8Var = (pt8) obj;
        return this.a == pt8Var.a && ov5.a(this.b, pt8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public pt8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
