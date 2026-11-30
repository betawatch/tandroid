// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class l54 implements Runnable, Comparable, op3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public l54(long j) {
        this.a = j;
    }

    public final ttb b() {
        Object obj = this._heap;
        if (obj instanceof ttb) {
            return (ttb) obj;
        }
        return null;
    }

    public final int c(long j, m54 m54Var, n54 n54Var) {
        synchronized (this) {
            if (this._heap == pgd.a) {
                return 2;
            }
            synchronized (m54Var) {
                l54[] l54VarArr = m54Var.a;
                l54 l54Var = l54VarArr != null ? l54VarArr[0] : null;
                int i = n54.s;
                if (ex.a.getIntVolatile(n54Var, n54.n) != 0) {
                    return 1;
                }
                if (l54Var == null) {
                    m54Var.c = j;
                } else {
                    long j2 = l54Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = m54Var.c;
                    if (j - j3 > 0) {
                        m54Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                m54Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((l54) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(m54 m54Var) {
        if (this._heap != pgd.a) {
            this._heap = m54Var;
        } else {
            kr5.i("Failed requirement.");
        }
    }

    @Override // op3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            px5 px5Var = pgd.a;
            if (obj == px5Var) {
                return;
            }
            m54 m54Var = obj instanceof m54 ? (m54) obj : null;
            if (m54Var != null) {
                m54Var.c(this);
            }
            this._heap = px5Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
