// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class iy4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final jj2 e;

    public iy4(String str, String str2, String str3, String str4, jj2 jj2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = jj2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iy4)) {
            return false;
        }
        iy4 iy4Var = (iy4) obj;
        return this.a.equals(iy4Var.a) && this.b.equals(iy4Var.b) && this.c.equals(iy4Var.c) && this.d.equals(iy4Var.d) && this.e == iy4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
