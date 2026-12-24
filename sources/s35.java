// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s35 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final pl2 e;

    public s35(String str, String str2, String str3, String str4, pl2 pl2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = pl2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s35)) {
            return false;
        }
        s35 s35Var = (s35) obj;
        return this.a.equals(s35Var.a) && this.b.equals(s35Var.b) && this.c.equals(s35Var.c) && this.d.equals(s35Var.d) && this.e == s35Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
