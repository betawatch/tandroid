// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qb9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public qb9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final qb9 a(qb9 qb9Var, String str) {
        qb9 qb9Var2;
        long j;
        String c = qdf.c(str, this.c);
        if (qb9Var == null) {
            return null;
        }
        long j2 = qb9Var.b;
        if (!c.equals(qdf.c(str, qb9Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            qb9Var2 = null;
            if (j4 + j3 == qb9Var.a) {
                return new qb9(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            qb9Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = qb9Var.a;
            if (j5 + j == this.a) {
                return new qb9(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return qb9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qb9.class == obj.getClass()) {
            qb9 qb9Var = (qb9) obj;
            if (this.a == qb9Var.a && this.b == qb9Var.b && this.c.equals(qb9Var.c)) {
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
        return e37.p(sb, this.b, ")");
    }
}
