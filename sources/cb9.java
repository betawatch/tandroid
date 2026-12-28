// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cb9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public cb9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final cb9 a(cb9 cb9Var, String str) {
        cb9 cb9Var2;
        long j;
        String c = m1i.c(str, this.c);
        if (cb9Var == null) {
            return null;
        }
        long j2 = cb9Var.b;
        if (!c.equals(m1i.c(str, cb9Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            cb9Var2 = null;
            if (j4 + j3 == cb9Var.a) {
                return new cb9(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            cb9Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = cb9Var.a;
            if (j5 + j == this.a) {
                return new cb9(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return cb9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cb9.class == obj.getClass()) {
            cb9 cb9Var = (cb9) obj;
            if (this.a == cb9Var.a && this.b == cb9Var.b && this.c.equals(cb9Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.d;
        if (i != 0) {
            return i;
        }
        int hashCode = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
        this.d = hashCode;
        return hashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.c);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return ss6.r(sb, this.b, ")");
    }
}
