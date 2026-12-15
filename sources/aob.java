// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class aob extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public aob(int i, int i2) {
        super(r0);
        String n;
        if (i == 0) {
            n = io4.n(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            n = io4.n(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            n = io4.n(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            n = io4.n(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                prb.a();
                throw null;
            }
            n = io4.n(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aob.class != obj.getClass()) {
            return false;
        }
        aob aobVar = (aob) obj;
        return this.a == aobVar.a && this.b == aobVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
