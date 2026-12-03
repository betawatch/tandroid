// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dx4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final oi2 e;

    public dx4(String str, String str2, String str3, String str4, oi2 oi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = oi2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dx4)) {
            return false;
        }
        dx4 dx4Var = (dx4) obj;
        return this.a.equals(dx4Var.a) && this.b.equals(dx4Var.b) && this.c.equals(dx4Var.c) && this.d.equals(dx4Var.d) && this.e == dx4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
