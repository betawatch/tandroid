// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cx4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final oi2 e;

    public cx4(String str, String str2, String str3, String str4, oi2 oi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = oi2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cx4)) {
            return false;
        }
        cx4 cx4Var = (cx4) obj;
        return this.a.equals(cx4Var.a) && this.b.equals(cx4Var.b) && this.c.equals(cx4Var.c) && this.d.equals(cx4Var.d) && this.e == cx4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
