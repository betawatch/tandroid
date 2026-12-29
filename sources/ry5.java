// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ry5 extends ms5 {
    public final String b;
    public final String c;
    public final String d;

    public ry5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ry5.class != obj.getClass()) {
            return false;
        }
        ry5 ry5Var = (ry5) obj;
        return this.c.equals(ry5Var.c) && this.b.equals(ry5Var.b) && this.d.equals(ry5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + eu2.k(eu2.k(527, 31, this.b), 31, this.c);
    }

    @Override // ms5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
