// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class a84 implements Runnable, Comparable, ds3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public a84(long j) {
        this.a = j;
    }

    public final l1c b() {
        Object obj = this._heap;
        if (obj instanceof l1c) {
            return (l1c) obj;
        }
        return null;
    }

    public final int c(long j, b84 b84Var, c84 c84Var) {
        synchronized (this) {
            if (this._heap == tod.a) {
                return 2;
            }
            synchronized (b84Var) {
                a84[] a84VarArr = b84Var.a;
                a84 a84Var = a84VarArr != null ? a84VarArr[0] : null;
                int i = c84.s;
                if (cy.a.getIntVolatile(c84Var, c84.n) != 0) {
                    return 1;
                }
                if (a84Var == null) {
                    b84Var.c = j;
                } else {
                    long j2 = a84Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = b84Var.c;
                    if (j - j3 > 0) {
                        b84Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                b84Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((a84) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(b84 b84Var) {
        if (this._heap != tod.a) {
            this._heap = b84Var;
        } else {
            gi6.j("Failed requirement.");
        }
    }

    @Override // ds3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            yk9 yk9Var = tod.a;
            if (obj == yk9Var) {
                return;
            }
            b84 b84Var = obj instanceof b84 ? (b84) obj : null;
            if (b84Var != null) {
                b84Var.c(this);
            }
            this._heap = yk9Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
