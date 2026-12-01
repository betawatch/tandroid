// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class d79 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public d79(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final d79 a(d79 d79Var, String str) {
        d79 d79Var2;
        long j;
        String c = z7f.c(str, this.c);
        if (d79Var == null) {
            return null;
        }
        long j2 = d79Var.b;
        if (!c.equals(z7f.c(str, d79Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            d79Var2 = null;
            if (j4 + j3 == d79Var.a) {
                return new d79(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            d79Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = d79Var.a;
            if (j5 + j == this.a) {
                return new d79(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return d79Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d79.class == obj.getClass()) {
            d79 d79Var = (d79) obj;
            if (this.a == d79Var.a && this.b == d79Var.b && this.c.equals(d79Var.c)) {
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
        return sw6.q(sb, this.b, ")");
    }
}
