// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class b84 implements Runnable, Comparable, es3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public b84(long j) {
        this.a = j;
    }

    public final p1c b() {
        Object obj = this._heap;
        if (obj instanceof p1c) {
            return (p1c) obj;
        }
        return null;
    }

    public final int c(long j, c84 c84Var, d84 d84Var) {
        synchronized (this) {
            if (this._heap == xod.a) {
                return 2;
            }
            synchronized (c84Var) {
                b84[] b84VarArr = c84Var.a;
                b84 b84Var = b84VarArr != null ? b84VarArr[0] : null;
                int i = d84.s;
                if (cy.a.getIntVolatile(d84Var, d84.n) != 0) {
                    return 1;
                }
                if (b84Var == null) {
                    c84Var.c = j;
                } else {
                    long j2 = b84Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = c84Var.c;
                    if (j - j3 > 0) {
                        c84Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                c84Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((b84) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(c84 c84Var) {
        if (this._heap != xod.a) {
            this._heap = c84Var;
        } else {
            ji6.j("Failed requirement.");
        }
    }

    @Override // es3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            bl9 bl9Var = xod.a;
            if (obj == bl9Var) {
                return;
            }
            c84 c84Var = obj instanceof c84 ? (c84) obj : null;
            if (c84Var != null) {
                c84Var.c(this);
            }
            this._heap = bl9Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
