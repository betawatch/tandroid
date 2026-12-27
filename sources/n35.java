// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n35 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final gl2 e;

    public n35(String str, String str2, String str3, String str4, gl2 gl2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = gl2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n35)) {
            return false;
        }
        n35 n35Var = (n35) obj;
        return this.a.equals(n35Var.a) && this.b.equals(n35Var.b) && this.c.equals(n35Var.c) && this.d.equals(n35Var.d) && this.e == n35Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
