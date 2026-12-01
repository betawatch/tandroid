// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class i64 implements Runnable, Comparable, kq3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public i64(long j) {
        this.a = j;
    }

    public final iwb b() {
        Object obj = this._heap;
        if (obj instanceof iwb) {
            return (iwb) obj;
        }
        return null;
    }

    public final int c(long j, j64 j64Var, k64 k64Var) {
        synchronized (this) {
            if (this._heap == ljd.a) {
                return 2;
            }
            synchronized (j64Var) {
                i64[] i64VarArr = j64Var.a;
                i64 i64Var = i64VarArr != null ? i64VarArr[0] : null;
                int i = k64.s;
                if (dx.a.getIntVolatile(k64Var, k64.n) != 0) {
                    return 1;
                }
                if (i64Var == null) {
                    j64Var.c = j;
                } else {
                    long j2 = i64Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = j64Var.c;
                    if (j - j3 > 0) {
                        j64Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                j64Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((i64) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(j64 j64Var) {
        if (this._heap != ljd.a) {
            this._heap = j64Var;
        } else {
            te6.i("Failed requirement.");
        }
    }

    @Override // kq3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            yd3 yd3Var = ljd.a;
            if (obj == yd3Var) {
                return;
            }
            j64 j64Var = obj instanceof j64 ? (j64) obj : null;
            if (j64Var != null) {
                j64Var.c(this);
            }
            this._heap = yd3Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
