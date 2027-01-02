// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class it5 extends hn5 {
    public final String b;
    public final String c;
    public final String d;

    public it5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || it5.class != obj.getClass()) {
            return false;
        }
        it5 it5Var = (it5) obj;
        return this.c.equals(it5Var.c) && this.b.equals(it5Var.b) && this.d.equals(it5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + sr2.k(sr2.k(527, 31, this.b), 31, this.c);
    }

    @Override // hn5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
