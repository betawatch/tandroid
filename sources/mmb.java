// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mmb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mmb(int i, int i2) {
        super(r0);
        String n;
        if (i == 0) {
            n = bh4.n(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            n = bh4.n(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            n = bh4.n(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            n = bh4.n(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                bqb.b();
                throw null;
            }
            n = bh4.n(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mmb.class != obj.getClass()) {
            return false;
        }
        mmb mmbVar = (mmb) obj;
        return this.a == mmbVar.a && this.b == mmbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
