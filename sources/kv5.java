// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kv5 extends qp5 {
    public final String b;
    public final String c;
    public final String d;

    public kv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kv5.class != obj.getClass()) {
            return false;
        }
        kv5 kv5Var = (kv5) obj;
        return this.c.equals(kv5Var.c) && this.b.equals(kv5Var.b) && this.d.equals(kv5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + wt2.j(wt2.j(527, 31, this.b), 31, this.c);
    }

    @Override // qp5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
