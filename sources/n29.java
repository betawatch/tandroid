// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class n29 {
    public final String a;
    public final String b;
    public final int c;

    public n29(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n29)) {
            return false;
        }
        n29 n29Var = (n29) obj;
        return this.a.equals(n29Var.a) && this.b.equals(n29Var.b);
    }

    public final int hashCode() {
        return this.c;
    }
}
