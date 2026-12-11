// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ux4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final xi2 e;

    public ux4(String str, String str2, String str3, String str4, xi2 xi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = xi2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ux4)) {
            return false;
        }
        ux4 ux4Var = (ux4) obj;
        return this.a.equals(ux4Var.a) && this.b.equals(ux4Var.b) && this.c.equals(ux4Var.c) && this.d.equals(ux4Var.d) && this.e == ux4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
