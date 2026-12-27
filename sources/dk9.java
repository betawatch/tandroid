// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dk9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public dk9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final dk9 a(dk9 dk9Var, String str) {
        dk9 dk9Var2;
        long j;
        String c = oah.c(str, this.c);
        if (dk9Var == null) {
            return null;
        }
        long j2 = dk9Var.b;
        if (!c.equals(oah.c(str, dk9Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            dk9Var2 = null;
            if (j4 + j3 == dk9Var.a) {
                return new dk9(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            dk9Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = dk9Var.a;
            if (j5 + j == this.a) {
                return new dk9(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return dk9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dk9.class == obj.getClass()) {
            dk9 dk9Var = (dk9) obj;
            if (this.a == dk9Var.a && this.b == dk9Var.b && this.c.equals(dk9Var.c)) {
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
        return qz6.q(sb, this.b, ")");
    }
}
