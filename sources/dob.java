// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dob extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dob(int i, int i2) {
        super(r0);
        String p;
        if (i == 0) {
            p = sh4.p(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            p = sh4.p(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            p = sh4.p(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            p = sh4.p(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                rfe.a();
                throw null;
            }
            p = sh4.p(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dob.class != obj.getClass()) {
            return false;
        }
        dob dobVar = (dob) obj;
        return this.a == dobVar.a && this.b == dobVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
