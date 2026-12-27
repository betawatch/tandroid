// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rxb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rxb(int i, int i2) {
        super(r0);
        String p;
        if (i == 0) {
            p = kl4.p(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            p = kl4.p(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            p = kl4.p(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            p = kl4.p(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                dld.a();
                throw null;
            }
            p = kl4.p(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rxb.class != obj.getClass()) {
            return false;
        }
        rxb rxbVar = (rxb) obj;
        return this.a == rxbVar.a && this.b == rxbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
