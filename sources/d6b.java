// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d6b {
    public static final d6b c = new d6b(-1, -1);
    public final int a;
    public final int b;

    static {
        new d6b(0, 0);
        String str = ayc.a;
    }

    public d6b(int i, int i2) {
        alf.f((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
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
        if (obj instanceof d6b) {
            d6b d6bVar = (d6b) obj;
            if (this.a == d6bVar.a && this.b == d6bVar.b) {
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
