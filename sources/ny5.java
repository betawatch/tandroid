// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ny5 extends us5 {
    public final String b;
    public final String c;
    public final String d;

    public ny5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ny5.class != obj.getClass()) {
            return false;
        }
        ny5 ny5Var = (ny5) obj;
        return this.c.equals(ny5Var.c) && this.b.equals(ny5Var.b) && this.d.equals(ny5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + xu2.h(xu2.h(527, 31, this.b), 31, this.c);
    }

    @Override // us5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
