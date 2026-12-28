// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class i84 implements Runnable, Comparable, ts3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public i84(long j) {
        this.a = j;
    }

    public final fme b() {
        Object obj = this._heap;
        if (obj instanceof fme) {
            return (fme) obj;
        }
        return null;
    }

    public final int c(long j, j84 j84Var, k84 k84Var) {
        synchronized (this) {
            if (this._heap == qbg.a) {
                return 2;
            }
            synchronized (j84Var) {
                i84[] i84VarArr = j84Var.a;
                i84 i84Var = i84VarArr != null ? i84VarArr[0] : null;
                int i = k84.s;
                if (ny.a.getIntVolatile(k84Var, k84.n) != 0) {
                    return 1;
                }
                if (i84Var == null) {
                    j84Var.c = j;
                } else {
                    long j2 = i84Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = j84Var.c;
                    if (j - j3 > 0) {
                        j84Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                j84Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((i84) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(j84 j84Var) {
        if (this._heap != qbg.a) {
            this._heap = j84Var;
        } else {
            ji6.l("Failed requirement.");
        }
    }

    @Override // ts3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            lv2 lv2Var = qbg.a;
            if (obj == lv2Var) {
                return;
            }
            j84 j84Var = obj instanceof j84 ? (j84) obj : null;
            if (j84Var != null) {
                j84Var.c(this);
            }
            this._heap = lv2Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
