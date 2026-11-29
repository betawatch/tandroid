// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c59 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public c59(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final c59 a(c59 c59Var, String str) {
        c59 c59Var2;
        long j;
        String c = n5f.c(str, this.c);
        if (c59Var == null) {
            return null;
        }
        long j2 = c59Var.b;
        if (!c.equals(n5f.c(str, c59Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            c59Var2 = null;
            if (j4 + j3 == c59Var.a) {
                return new c59(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            c59Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = c59Var.a;
            if (j5 + j == this.a) {
                return new c59(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return c59Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c59.class == obj.getClass()) {
            c59 c59Var = (c59) obj;
            if (this.a == c59Var.a && this.b == c59Var.b && this.c.equals(c59Var.c)) {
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
        return ow6.p(sb, this.b, ")");
    }
}
