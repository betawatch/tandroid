// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pgb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pgb(int i, int i2) {
        super(r0);
        String n;
        if (i == 0) {
            n = me4.n(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            n = me4.n(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            n = me4.n(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            n = me4.n(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                wtb.g();
                throw null;
            }
            n = me4.n(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pgb.class != obj.getClass()) {
            return false;
        }
        pgb pgbVar = (pgb) obj;
        return this.a == pgbVar.a && this.b == pgbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
