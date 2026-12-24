// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ec4 implements Runnable, Comparable, aw3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public ec4(long j) {
        this.a = j;
    }

    public final wbc b() {
        Object obj = this._heap;
        if (obj instanceof wbc) {
            return (wbc) obj;
        }
        return null;
    }

    public final int c(long j, fc4 fc4Var, gc4 gc4Var) {
        synchronized (this) {
            if (this._heap == q1e.a) {
                return 2;
            }
            synchronized (fc4Var) {
                ec4[] ec4VarArr = fc4Var.a;
                ec4 ec4Var = ec4VarArr != null ? ec4VarArr[0] : null;
                int i = gc4.s;
                if (ez.a.getIntVolatile(gc4Var, gc4.n) != 0) {
                    return 1;
                }
                if (ec4Var == null) {
                    fc4Var.c = j;
                } else {
                    long j2 = ec4Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = fc4Var.c;
                    if (j - j3 > 0) {
                        fc4Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                fc4Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((ec4) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(fc4 fc4Var) {
        if (this._heap != q1e.a) {
            this._heap = fc4Var;
        } else {
            wo6.j("Failed requirement.");
        }
    }

    @Override // aw3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            e36 e36Var = q1e.a;
            if (obj == e36Var) {
                return;
            }
            fc4 fc4Var = obj instanceof fc4 ? (fc4) obj : null;
            if (fc4Var != null) {
                fc4Var.c(this);
            }
            this._heap = e36Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
