// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class j64 implements Runnable, Comparable, lq3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public j64(long j) {
        this.a = j;
    }

    public final gwb b() {
        Object obj = this._heap;
        if (obj instanceof gwb) {
            return (gwb) obj;
        }
        return null;
    }

    public final int c(long j, k64 k64Var, l64 l64Var) {
        synchronized (this) {
            if (this._heap == kjd.a) {
                return 2;
            }
            synchronized (k64Var) {
                j64[] j64VarArr = k64Var.a;
                j64 j64Var = j64VarArr != null ? j64VarArr[0] : null;
                int i = l64.s;
                if (dx.a.getIntVolatile(l64Var, l64.n) != 0) {
                    return 1;
                }
                if (j64Var == null) {
                    k64Var.c = j;
                } else {
                    long j2 = j64Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = k64Var.c;
                    if (j - j3 > 0) {
                        k64Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                k64Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((j64) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(k64 k64Var) {
        if (this._heap != kjd.a) {
            this._heap = k64Var;
        } else {
            ue6.j("Failed requirement.");
        }
    }

    @Override // lq3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            yd3 yd3Var = kjd.a;
            if (obj == yd3Var) {
                return;
            }
            k64 k64Var = obj instanceof k64 ? (k64) obj : null;
            if (k64Var != null) {
                k64Var.c(this);
            }
            this._heap = yd3Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
