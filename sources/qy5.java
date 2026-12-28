// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qy5 extends ks5 {
    public final String b;
    public final String c;
    public final String d;

    public qy5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qy5.class != obj.getClass()) {
            return false;
        }
        qy5 qy5Var = (qy5) obj;
        return this.c.equals(qy5Var.c) && this.b.equals(qy5Var.b) && this.d.equals(qy5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + du2.k(du2.k(527, 31, this.b), 31, this.c);
    }

    @Override // ks5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
