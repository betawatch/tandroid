// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dpa {
    public static final dpa c = new dpa(-1, -1);
    public final int a;
    public final int b;

    static {
        new dpa(0, 0);
        String str = xec.a;
    }

    public dpa(int i, int i2) {
        yye.f((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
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
        if (obj instanceof dpa) {
            dpa dpaVar = (dpa) obj;
            if (this.a == dpaVar.a && this.b == dpaVar.b) {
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
