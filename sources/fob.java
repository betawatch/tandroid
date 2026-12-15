// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fob extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fob(int i, int i2) {
        super(r0);
        String n;
        if (i == 0) {
            n = jo4.n(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            n = jo4.n(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            n = jo4.n(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            n = jo4.n(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                vrb.a();
                throw null;
            }
            n = jo4.n(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fob.class != obj.getClass()) {
            return false;
        }
        fob fobVar = (fob) obj;
        return this.a == fobVar.a && this.b == fobVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
