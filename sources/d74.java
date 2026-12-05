// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class d74 implements Runnable, Comparable, gr3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public d74(long j) {
        this.a = j;
    }

    public final ryb b() {
        Object obj = this._heap;
        if (obj instanceof ryb) {
            return (ryb) obj;
        }
        return null;
    }

    public final int c(long j, e74 e74Var, f74 f74Var) {
        synchronized (this) {
            if (this._heap == amd.a) {
                return 2;
            }
            synchronized (e74Var) {
                d74[] d74VarArr = e74Var.a;
                d74 d74Var = d74VarArr != null ? d74VarArr[0] : null;
                int i = f74.s;
                if (rx.a.getIntVolatile(f74Var, f74.n) != 0) {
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
        if (this._heap != amd.a) {
            this._heap = e74Var;
        } else {
            zf6.i("Failed requirement.");
        }
    }

    @Override // gr3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            ct8 ct8Var = amd.a;
            if (obj == ct8Var) {
                return;
            }
            e74 e74Var = obj instanceof e74 ? (e74) obj : null;
            if (e74Var != null) {
                e74Var.c(this);
            }
            this._heap = ct8Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
