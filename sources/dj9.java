// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dj9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public dj9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final dj9 a(dj9 dj9Var, String str) {
        dj9 dj9Var2;
        long j;
        String c = b9h.c(str, this.c);
        if (dj9Var == null) {
            return null;
        }
        long j2 = dj9Var.b;
        if (!c.equals(b9h.c(str, dj9Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            dj9Var2 = null;
            if (j4 + j3 == dj9Var.a) {
                return new dj9(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            dj9Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = dj9Var.a;
            if (j5 + j == this.a) {
                return new dj9(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return dj9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dj9.class == obj.getClass()) {
            dj9 dj9Var = (dj9) obj;
            if (this.a == dj9Var.a && this.b == dj9Var.b && this.c.equals(dj9Var.c)) {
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
        return cz6.q(sb, this.b, ")");
    }
}
