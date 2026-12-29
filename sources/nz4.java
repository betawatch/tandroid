// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nz4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final ui2 e;

    public nz4(String str, String str2, String str3, String str4, ui2 ui2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = ui2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nz4)) {
            return false;
        }
        nz4 nz4Var = (nz4) obj;
        return this.a.equals(nz4Var.a) && this.b.equals(nz4Var.b) && this.c.equals(nz4Var.c) && this.d.equals(nz4Var.d) && this.e == nz4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
