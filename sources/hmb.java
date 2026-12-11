// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hmb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hmb(int i, int i2) {
        super(r0);
        String n;
        if (i == 0) {
            n = ah4.n(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            n = ah4.n(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            n = ah4.n(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            n = ah4.n(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                xpb.b();
                throw null;
            }
            n = ah4.n(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hmb.class != obj.getClass()) {
            return false;
        }
        hmb hmbVar = (hmb) obj;
        return this.a == hmbVar.a && this.b == hmbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
