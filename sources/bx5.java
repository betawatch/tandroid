// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bx5 extends jr5 {
    public final String b;
    public final String c;
    public final String d;

    public bx5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bx5.class != obj.getClass()) {
            return false;
        }
        bx5 bx5Var = (bx5) obj;
        return this.c.equals(bx5Var.c) && this.b.equals(bx5Var.b) && this.d.equals(bx5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ku2.i(ku2.i(527, 31, this.b), 31, this.c);
    }

    @Override // jr5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
