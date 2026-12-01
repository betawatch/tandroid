// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class at8 {
    public static final zs8 Companion = new zs8();
    public final int a;
    public final String b;

    public /* synthetic */ at8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            q1f.a(i, 3, ys8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof at8)) {
            return false;
        }
        at8 at8Var = (at8) obj;
        return this.a == at8Var.a && vu5.a(this.b, at8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public at8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
