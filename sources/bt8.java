// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class bt8 {
    public static final at8 Companion = new at8();
    public final int a;
    public final String b;

    public /* synthetic */ bt8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            r1f.a(i, 3, zs8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bt8)) {
            return false;
        }
        bt8 bt8Var = (bt8) obj;
        return this.a == bt8Var.a && uu5.a(this.b, bt8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public bt8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
