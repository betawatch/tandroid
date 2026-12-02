// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cjb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cjb(int i, int i2) {
        super(r0);
        String o;
        if (i == 0) {
            o = nf4.o(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            o = nf4.o(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            o = nf4.o(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            o = nf4.o(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                rmb.c();
                throw null;
            }
            o = nf4.o(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cjb.class != obj.getClass()) {
            return false;
        }
        cjb cjbVar = (cjb) obj;
        return this.a == cjbVar.a && this.b == cjbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
