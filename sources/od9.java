// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class od9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public od9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final od9 a(od9 od9Var, String str) {
        od9 od9Var2;
        long j;
        String c = xgf.c(str, this.c);
        if (od9Var == null) {
            return null;
        }
        long j2 = od9Var.b;
        if (!c.equals(xgf.c(str, od9Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            od9Var2 = null;
            if (j4 + j3 == od9Var.a) {
                return new od9(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            od9Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = od9Var.a;
            if (j5 + j == this.a) {
                return new od9(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return od9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && od9.class == obj.getClass()) {
            od9 od9Var = (od9) obj;
            if (this.a == od9Var.a && this.b == od9Var.b && this.c.equals(od9Var.c)) {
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
        return j47.p(sb, this.b, ")");
    }
}
