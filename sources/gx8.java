// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gx8 {
    public static final fx8 Companion = new fx8();
    public final int a;
    public final String b;

    public /* synthetic */ gx8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            j7f.a(i, 3, ex8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gx8)) {
            return false;
        }
        gx8 gx8Var = (gx8) obj;
        return this.a == gx8Var.a && gy5.a(this.b, gx8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public gx8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
