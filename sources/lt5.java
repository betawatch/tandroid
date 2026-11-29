// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lt5 extends qn5 {
    public final String b;
    public final String c;
    public final String d;

    public lt5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lt5.class != obj.getClass()) {
            return false;
        }
        lt5 lt5Var = (lt5) obj;
        return this.c.equals(lt5Var.c) && this.b.equals(lt5Var.b) && this.d.equals(lt5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ht2.j(ht2.j(527, 31, this.b), 31, this.c);
    }

    @Override // qn5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
