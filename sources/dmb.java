// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dmb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dmb(int i, int i2) {
        super(r0);
        String p;
        if (i == 0) {
            p = rh4.p(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            p = rh4.p(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            p = rh4.p(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            p = rh4.p(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                vce.a();
                throw null;
            }
            p = rh4.p(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dmb.class != obj.getClass()) {
            return false;
        }
        dmb dmbVar = (dmb) obj;
        return this.a == dmbVar.a && this.b == dmbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
