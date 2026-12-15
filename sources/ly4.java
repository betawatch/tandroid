// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ly4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final jj2 e;

    public ly4(String str, String str2, String str3, String str4, jj2 jj2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = jj2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ly4)) {
            return false;
        }
        ly4 ly4Var = (ly4) obj;
        return this.a.equals(ly4Var.a) && this.b.equals(ly4Var.b) && this.c.equals(ly4Var.c) && this.d.equals(ly4Var.d) && this.e == ly4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
