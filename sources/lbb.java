// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lbb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lbb(int i, int i2) {
        super(r0);
        String q;
        if (i == 0) {
            q = vd4.q(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            q = vd4.q(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            q = vd4.q(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            q = vd4.q(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                fce.a();
                throw null;
            }
            q = vd4.q(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lbb.class != obj.getClass()) {
            return false;
        }
        lbb lbbVar = (lbb) obj;
        return this.a == lbbVar.a && this.b == lbbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
