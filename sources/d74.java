// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class d74 implements Runnable, Comparable, fr3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public d74(long j) {
        this.a = j;
    }

    public final axb b() {
        Object obj = this._heap;
        if (obj instanceof axb) {
            return (axb) obj;
        }
        return null;
    }

    public final int c(long j, e74 e74Var, f74 f74Var) {
        synchronized (this) {
            if (this._heap == kkd.a) {
                return 2;
            }
            synchronized (e74Var) {
                d74[] d74VarArr = e74Var.a;
                d74 d74Var = d74VarArr != null ? d74VarArr[0] : null;
                int i = f74.s;
                if (qx.a.getIntVolatile(f74Var, f74.n) != 0) {
                    return 1;
                }
                if (d74Var == null) {
                    e74Var.c = j;
                } else {
                    long j2 = d74Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = e74Var.c;
                    if (j - j3 > 0) {
                        e74Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                e74Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((d74) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(e74 e74Var) {
        if (this._heap != kkd.a) {
            this._heap = e74Var;
        } else {
            nf6.i("Failed requirement.");
        }
    }

    @Override // fr3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            hu5 hu5Var = kkd.a;
            if (obj == hu5Var) {
                return;
            }
            e74 e74Var = obj instanceof e74 ? (e74) obj : null;
            if (e74Var != null) {
                e74Var.c(this);
            }
            this._heap = hu5Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
