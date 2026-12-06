// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qlb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qlb(int i, int i2) {
        super(r0);
        String n;
        if (i == 0) {
            n = xg4.n(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            n = xg4.n(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            n = xg4.n(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            n = xg4.n(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                fpb.b();
                throw null;
            }
            n = xg4.n(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qlb.class != obj.getClass()) {
            return false;
        }
        qlb qlbVar = (qlb) obj;
        return this.a == qlbVar.a && this.b == qlbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
