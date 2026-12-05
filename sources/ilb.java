// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ilb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ilb(int i, int i2) {
        super(r0);
        String o;
        if (i == 0) {
            o = tg4.o(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            o = tg4.o(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            o = tg4.o(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            o = tg4.o(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                xob.b();
                throw null;
            }
            o = tg4.o(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ilb.class != obj.getClass()) {
            return false;
        }
        ilb ilbVar = (ilb) obj;
        return this.a == ilbVar.a && this.b == ilbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
