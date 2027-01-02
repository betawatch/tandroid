// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class dv4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final mg2 e;

    public dv4(String str, String str2, String str3, String str4, mg2 mg2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = mg2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dv4)) {
            return false;
        }
        dv4 dv4Var = (dv4) obj;
        return this.a.equals(dv4Var.a) && this.b.equals(dv4Var.b) && this.c.equals(dv4Var.c) && this.d.equals(dv4Var.d) && this.e == dv4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
