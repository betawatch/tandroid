// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oi9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public oi9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final oi9 a(oi9 oi9Var, String str) {
        oi9 oi9Var2;
        long j;
        String c = oof.c(str, this.c);
        if (oi9Var == null) {
            return null;
        }
        long j2 = oi9Var.b;
        if (!c.equals(oof.c(str, oi9Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            oi9Var2 = null;
            if (j4 + j3 == oi9Var.a) {
                return new oi9(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            oi9Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = oi9Var.a;
            if (j5 + j == this.a) {
                return new oi9(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return oi9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oi9.class == obj.getClass()) {
            oi9 oi9Var = (oi9) obj;
            if (this.a == oi9Var.a && this.b == oi9Var.b && this.c.equals(oi9Var.c)) {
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
        return ny6.p(sb, this.b, ")");
    }
}
