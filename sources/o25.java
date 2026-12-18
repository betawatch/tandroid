// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class o25 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final mk2 e;

    public o25(String str, String str2, String str3, String str4, mk2 mk2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = mk2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o25)) {
            return false;
        }
        o25 o25Var = (o25) obj;
        return this.a.equals(o25Var.a) && this.b.equals(o25Var.b) && this.c.equals(o25Var.c) && this.d.equals(o25Var.d) && this.e == o25Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
