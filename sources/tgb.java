// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tgb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tgb(int i, int i2) {
        super(r0);
        String q;
        if (i == 0) {
            q = of4.q(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            q = of4.q(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            q = of4.q(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            q = of4.q(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                une.a();
                throw null;
            }
            q = of4.q(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tgb.class != obj.getClass()) {
            return false;
        }
        tgb tgbVar = (tgb) obj;
        return this.a == tgbVar.a && this.b == tgbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
