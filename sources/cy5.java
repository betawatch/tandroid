// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cy5 extends js5 {
    public final String b;
    public final String c;
    public final String d;

    public cy5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cy5.class != obj.getClass()) {
            return false;
        }
        cy5 cy5Var = (cy5) obj;
        return this.c.equals(cy5Var.c) && this.b.equals(cy5Var.b) && this.d.equals(cy5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + zu2.h(zu2.h(527, 31, this.b), 31, this.c);
    }

    @Override // js5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
