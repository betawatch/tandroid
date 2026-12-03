// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ujb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ujb(int i, int i2) {
        super(r0);
        String n;
        if (i == 0) {
            n = ig4.n(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            n = ig4.n(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            n = ig4.n(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            n = ig4.n(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                jnb.c();
                throw null;
            }
            n = ig4.n(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ujb.class != obj.getClass()) {
            return false;
        }
        ujb ujbVar = (ujb) obj;
        return this.a == ujbVar.a && this.b == ujbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
