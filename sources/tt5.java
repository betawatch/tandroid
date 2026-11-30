// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tt5 extends zn5 {
    public final String b;
    public final String c;
    public final String d;

    public tt5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tt5.class != obj.getClass()) {
            return false;
        }
        tt5 tt5Var = (tt5) obj;
        return this.c.equals(tt5Var.c) && this.b.equals(tt5Var.b) && this.d.equals(tt5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ls2.j(ls2.j(527, 31, this.b), 31, this.c);
    }

    @Override // zn5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
