// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class twb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public twb(int i, int i2) {
        super(r0);
        String p;
        if (i == 0) {
            p = jl4.p(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            p = jl4.p(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            p = jl4.p(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            p = jl4.p(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                ujd.a();
                throw null;
            }
            p = jl4.p(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || twb.class != obj.getClass()) {
            return false;
        }
        twb twbVar = (twb) obj;
        return this.a == twbVar.a && this.b == twbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
