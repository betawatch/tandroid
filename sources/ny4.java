// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ny4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final jj2 e;

    public ny4(String str, String str2, String str3, String str4, jj2 jj2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = jj2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ny4)) {
            return false;
        }
        ny4 ny4Var = (ny4) obj;
        return this.a.equals(ny4Var.a) && this.b.equals(ny4Var.b) && this.c.equals(ny4Var.c) && this.d.equals(ny4Var.d) && this.e == ny4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
