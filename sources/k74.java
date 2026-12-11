// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class k74 implements Runnable, Comparable, nr3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public k74(long j) {
        this.a = j;
    }

    public final nzb b() {
        Object obj = this._heap;
        if (obj instanceof nzb) {
            return (nzb) obj;
        }
        return null;
    }

    public final int c(long j, l74 l74Var, m74 m74Var) {
        synchronized (this) {
            if (this._heap == rmd.a) {
                return 2;
            }
            synchronized (l74Var) {
                k74[] k74VarArr = l74Var.a;
                k74 k74Var = k74VarArr != null ? k74VarArr[0] : null;
                int i = m74.s;
                if (ay.a.getIntVolatile(m74Var, m74.n) != 0) {
                    return 1;
                }
                if (k74Var == null) {
                    l74Var.c = j;
                } else {
                    long j2 = k74Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = l74Var.c;
                    if (j - j3 > 0) {
                        l74Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                l74Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((k74) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(l74 l74Var) {
        if (this._heap != rmd.a) {
            this._heap = l74Var;
        } else {
            ih6.i("Failed requirement.");
        }
    }

    @Override // nr3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            qv2 qv2Var = rmd.a;
            if (obj == qv2Var) {
                return;
            }
            l74 l74Var = obj instanceof l74 ? (l74) obj : null;
            if (l74Var != null) {
                l74Var.c(this);
            }
            this._heap = qv2Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
