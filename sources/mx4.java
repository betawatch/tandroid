// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mx4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final oi2 e;

    public mx4(String str, String str2, String str3, String str4, oi2 oi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = oi2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mx4)) {
            return false;
        }
        mx4 mx4Var = (mx4) obj;
        return this.a.equals(mx4Var.a) && this.b.equals(mx4Var.b) && this.c.equals(mx4Var.c) && this.d.equals(mx4Var.d) && this.e == mx4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
