// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class j84 implements Runnable, Comparable, us3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public j84(long j) {
        this.a = j;
    }

    public final dpe b() {
        Object obj = this._heap;
        if (obj instanceof dpe) {
            return (dpe) obj;
        }
        return null;
    }

    public final int c(long j, k84 k84Var, l84 l84Var) {
        synchronized (this) {
            if (this._heap == cfg.a) {
                return 2;
            }
            synchronized (k84Var) {
                j84[] j84VarArr = k84Var.a;
                j84 j84Var = j84VarArr != null ? j84VarArr[0] : null;
                int i = l84.s;
                if (ny.a.getIntVolatile(l84Var, l84.n) != 0) {
                    return 1;
                }
                if (j84Var == null) {
                    k84Var.c = j;
                } else {
                    long j2 = j84Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = k84Var.c;
                    if (j - j3 > 0) {
                        k84Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                k84Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((j84) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(k84 k84Var) {
        if (this._heap != cfg.a) {
            this._heap = k84Var;
        } else {
            ej6.j("Failed requirement.");
        }
    }

    @Override // us3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            mv2 mv2Var = cfg.a;
            if (obj == mv2Var) {
                return;
            }
            k84 k84Var = obj instanceof k84 ? (k84) obj : null;
            if (k84Var != null) {
                k84Var.c(this);
            }
            this._heap = mv2Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
