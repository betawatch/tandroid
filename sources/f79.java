// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class f79 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public f79(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final f79 a(f79 f79Var, String str) {
        f79 f79Var2;
        long j;
        String c = a8f.c(str, this.c);
        if (f79Var == null) {
            return null;
        }
        long j2 = f79Var.b;
        if (!c.equals(a8f.c(str, f79Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            f79Var2 = null;
            if (j4 + j3 == f79Var.a) {
                return new f79(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            f79Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = f79Var.a;
            if (j5 + j == this.a) {
                return new f79(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return f79Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f79.class == obj.getClass()) {
            f79 f79Var = (f79) obj;
            if (this.a == f79Var.a && this.b == f79Var.b && this.c.equals(f79Var.c)) {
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
        return rw6.q(sb, this.b, ")");
    }
}
