// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h4b {
    public static final h4b c = new h4b(-1, -1);
    public final int a;
    public final int b;

    static {
        new h4b(0, 0);
        String str = ovc.a;
    }

    public h4b(int i, int i2) {
        nif.f((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof h4b) {
            h4b h4bVar = (h4b) obj;
            if (this.a == h4bVar.a && this.b == h4bVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return this.b ^ ((i << 16) | (i >>> 16));
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
