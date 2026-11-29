// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lpa {
    public static final lpa c = new lpa(-1, -1);
    public final int a;
    public final int b;

    static {
        new lpa(0, 0);
        String str = ifc.a;
    }

    public lpa(int i, int i2) {
        kze.f((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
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
        if (obj instanceof lpa) {
            lpa lpaVar = (lpa) obj;
            if (this.a == lpaVar.a && this.b == lpaVar.b) {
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
