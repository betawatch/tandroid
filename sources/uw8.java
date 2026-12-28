// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uw8 {
    public static final tw8 Companion = new tw8();
    public final int a;
    public final String b;

    public /* synthetic */ uw8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            xuh.a(i, 3, sw8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw8)) {
            return false;
        }
        uw8 uw8Var = (uw8) obj;
        return this.a == uw8Var.a && uy5.a(this.b, uw8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public uw8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
