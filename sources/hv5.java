// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hv5 extends fp5 {
    public final String b;
    public final String c;
    public final String d;

    public hv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hv5.class != obj.getClass()) {
            return false;
        }
        hv5 hv5Var = (hv5) obj;
        return this.c.equals(hv5Var.c) && this.b.equals(hv5Var.b) && this.d.equals(hv5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + os2.k(os2.k(527, 31, this.b), 31, this.c);
    }

    @Override // fp5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
