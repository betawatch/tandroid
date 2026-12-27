// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c46 extends xx5 {
    public final String b;
    public final String c;
    public final String d;

    public c46(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c46.class != obj.getClass()) {
            return false;
        }
        c46 c46Var = (c46) obj;
        return this.c.equals(c46Var.c) && this.b.equals(c46Var.b) && this.d.equals(c46Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + rw2.k(rw2.k(527, 31, this.b), 31, this.c);
    }

    @Override // xx5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
