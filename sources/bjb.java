// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bjb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bjb(int i, int i2) {
        super(r0);
        String o;
        if (i == 0) {
            o = of4.o(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            o = of4.o(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            o = of4.o(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            o = of4.o(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                qmb.c();
                throw null;
            }
            o = of4.o(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bjb.class != obj.getClass()) {
            return false;
        }
        bjb bjbVar = (bjb) obj;
        return this.a == bjbVar.a && this.b == bjbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
