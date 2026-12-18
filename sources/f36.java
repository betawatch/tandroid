// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f36 extends bx5 {
    public final String b;
    public final String c;
    public final String d;

    public f36(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f36.class != obj.getClass()) {
            return false;
        }
        f36 f36Var = (f36) obj;
        return this.c.equals(f36Var.c) && this.b.equals(f36Var.b) && this.d.equals(f36Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + xv2.k(xv2.k(527, 31, this.b), 31, this.c);
    }

    @Override // bx5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
