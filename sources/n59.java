// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n59 {
    public static final m59 Companion = new m59();
    public final int a;
    public final String b;

    public /* synthetic */ n59(int i, int i2, String str) {
        if (3 != (i & 3)) {
            wkf.a(i, 3, l59.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n59)) {
            return false;
        }
        n59 n59Var = (n59) obj;
        return this.a == n59Var.a && q46.a(this.b, n59Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public n59(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
