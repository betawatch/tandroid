// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mb9 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public mb9(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final mb9 a(mb9 mb9Var, String str) {
        mb9 mb9Var2;
        long j;
        String c = edf.c(str, this.c);
        if (mb9Var == null) {
            return null;
        }
        long j2 = mb9Var.b;
        if (!c.equals(edf.c(str, mb9Var.c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            j = j2;
            long j4 = this.a;
            mb9Var2 = null;
            if (j4 + j3 == mb9Var.a) {
                return new mb9(j4, j != -1 ? j3 + j : -1L, c);
            }
        } else {
            mb9Var2 = null;
            j = j2;
        }
        if (j != -1) {
            long j5 = mb9Var.a;
            if (j5 + j == this.a) {
                return new mb9(j5, j3 != -1 ? j + j3 : -1L, c);
            }
        }
        return mb9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mb9.class == obj.getClass()) {
            mb9 mb9Var = (mb9) obj;
            if (this.a == mb9Var.a && this.b == mb9Var.b && this.c.equals(mb9Var.c)) {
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
        return a37.p(sb, this.b, ")");
    }
}
