// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pb9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public pb9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final pb9 a(pb9 pb9Var, String str) {
        pb9 pb9Var2;
        long j;
        String c = odf.c(str, this.c);
        if (pb9Var == null) {
            return null;
        }
        long j2 = pb9Var.b;
        if (!c.equals(odf.c(str, pb9Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            pb9Var2 = null;
            if (j4 + j3 == pb9Var.a) {
                return new pb9(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            pb9Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = pb9Var.a;
            if (j5 + j == this.a) {
                return new pb9(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return pb9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pb9.class == obj.getClass()) {
            pb9 pb9Var = (pb9) obj;
            if (this.a == pb9Var.a && this.b == pb9Var.b && this.c.equals(pb9Var.c)) {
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
        return d37.p(sb, this.b, ")");
    }
}
