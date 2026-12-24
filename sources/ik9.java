// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ik9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public ik9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final ik9 a(ik9 ik9Var, String str) {
        ik9 ik9Var2;
        long j;
        String c = brf.c(str, this.c);
        if (ik9Var == null) {
            return null;
        }
        long j2 = ik9Var.b;
        if (!c.equals(brf.c(str, ik9Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            ik9Var2 = null;
            if (j4 + j3 == ik9Var.a) {
                return new ik9(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            ik9Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = ik9Var.a;
            if (j5 + j == this.a) {
                return new ik9(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return ik9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ik9.class == obj.getClass()) {
            ik9 ik9Var = (ik9) obj;
            if (this.a == ik9Var.a && this.b == ik9Var.b && this.c.equals(ik9Var.c)) {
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
        return yz6.p(sb, this.b, ")");
    }
}
