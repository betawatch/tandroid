// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class kx8 {
    public final String a;
    public final String b;
    public final int c;

    public kx8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kx8)) {
            return false;
        }
        kx8 kx8Var = (kx8) obj;
        return this.a.equals(kx8Var.a) && this.b.equals(kx8Var.b);
    }

    public final int hashCode() {
        return this.c;
    }
}
