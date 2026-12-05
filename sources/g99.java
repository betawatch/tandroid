// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g99 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public g99(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final g99 a(g99 g99Var, String str) {
        g99 g99Var2;
        long j;
        String c = saf.c(str, this.c);
        if (g99Var == null) {
            return null;
        }
        long j2 = g99Var.b;
        if (!c.equals(saf.c(str, g99Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            g99Var2 = null;
            if (j4 + j3 == g99Var.a) {
                return new g99(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            g99Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = g99Var.a;
            if (j5 + j == this.a) {
                return new g99(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return g99Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g99.class == obj.getClass()) {
            g99 g99Var = (g99) obj;
            if (this.a == g99Var.a && this.b == g99Var.b && this.c.equals(g99Var.c)) {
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
        return wx6.q(sb, this.b, ")");
    }
}
