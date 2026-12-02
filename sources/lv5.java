// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lv5 extends rp5 {
    public final String b;
    public final String c;
    public final String d;

    public lv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lv5.class != obj.getClass()) {
            return false;
        }
        lv5 lv5Var = (lv5) obj;
        return this.c.equals(lv5Var.c) && this.b.equals(lv5Var.b) && this.d.equals(lv5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + wt2.j(wt2.j(527, 31, this.b), 31, this.c);
    }

    @Override // rp5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
