// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ry4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final jj2 e;

    public ry4(String str, String str2, String str3, String str4, jj2 jj2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = jj2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ry4)) {
            return false;
        }
        ry4 ry4Var = (ry4) obj;
        return this.a.equals(ry4Var.a) && this.b.equals(ry4Var.b) && this.c.equals(ry4Var.c) && this.d.equals(ry4Var.d) && this.e == ry4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
