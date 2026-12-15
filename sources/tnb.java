// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tnb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tnb(int i, int i2) {
        super(r0);
        String n;
        if (i == 0) {
            n = go4.n(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            n = go4.n(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            n = go4.n(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            n = go4.n(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                irb.a();
                throw null;
            }
            n = go4.n(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tnb.class != obj.getClass()) {
            return false;
        }
        tnb tnbVar = (tnb) obj;
        return this.a == tnbVar.a && this.b == tnbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
