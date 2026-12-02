// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class d74 implements Runnable, Comparable, fr3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public d74(long j) {
        this.a = j;
    }

    public final bxb b() {
        Object obj = this._heap;
        if (obj instanceof bxb) {
            return (bxb) obj;
        }
        return null;
    }

    public final int c(long j, e74 e74Var, f74 f74Var) {
        synchronized (this) {
            if (this._heap == lkd.a) {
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
        if (this._heap != lkd.a) {
            this._heap = e74Var;
        } else {
            of6.i("Failed requirement.");
        }
    }

    @Override // fr3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            iu5 iu5Var = lkd.a;
            if (obj == iu5Var) {
                return;
            }
            e74 e74Var = obj instanceof e74 ? (e74) obj : null;
            if (e74Var != null) {
                e74Var.c(this);
            }
            this._heap = iu5Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
