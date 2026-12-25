// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j46 extends ey5 {
    public final String b;
    public final String c;
    public final String d;

    public j46(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j46.class != obj.getClass()) {
            return false;
        }
        j46 j46Var = (j46) obj;
        return this.c.equals(j46Var.c) && this.b.equals(j46Var.b) && this.d.equals(j46Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + yw2.k(yw2.k(527, 31, this.b), 31, this.c);
    }

    @Override // ey5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
