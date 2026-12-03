// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class e74 implements Runnable, Comparable, gr3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public e74(long j) {
        this.a = j;
    }

    public final axb b() {
        Object obj = this._heap;
        if (obj instanceof axb) {
            return (axb) obj;
        }
        return null;
    }

    public final int c(long j, f74 f74Var, g74 g74Var) {
        synchronized (this) {
            if (this._heap == kkd.a) {
                return 2;
            }
            synchronized (f74Var) {
                e74[] e74VarArr = f74Var.a;
                e74 e74Var = e74VarArr != null ? e74VarArr[0] : null;
                int i = g74.s;
                if (rx.a.getIntVolatile(g74Var, g74.n) != 0) {
                    return 1;
                }
                if (e74Var == null) {
                    f74Var.c = j;
                } else {
                    long j2 = e74Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = f74Var.c;
                    if (j - j3 > 0) {
                        f74Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                f74Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((e74) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(f74 f74Var) {
        if (this._heap != kkd.a) {
            this._heap = f74Var;
        } else {
            pf6.i("Failed requirement.");
        }
    }

    @Override // gr3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            ju5 ju5Var = kkd.a;
            if (obj == ju5Var) {
                return;
            }
            f74 f74Var = obj instanceof f74 ? (f74) obj : null;
            if (f74Var != null) {
                f74Var.c(this);
            }
            this._heap = ju5Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
