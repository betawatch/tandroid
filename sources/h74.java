// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class h74 implements Runnable, Comparable, lr3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public h74(long j) {
        this.a = j;
    }

    public final yyb b() {
        Object obj = this._heap;
        if (obj instanceof yyb) {
            return (yyb) obj;
        }
        return null;
    }

    public final int c(long j, i74 i74Var, j74 j74Var) {
        synchronized (this) {
            if (this._heap == fmd.a) {
                return 2;
            }
            synchronized (i74Var) {
                h74[] h74VarArr = i74Var.a;
                h74 h74Var = h74VarArr != null ? h74VarArr[0] : null;
                int i = j74.s;
                if (wx.a.getIntVolatile(j74Var, j74.n) != 0) {
                    return 1;
                }
                if (h74Var == null) {
                    i74Var.c = j;
                } else {
                    long j2 = h74Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = i74Var.c;
                    if (j - j3 > 0) {
                        i74Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                i74Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((h74) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(i74 i74Var) {
        if (this._heap != fmd.a) {
            this._heap = i74Var;
        } else {
            eg6.i("Failed requirement.");
        }
    }

    @Override // lr3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            xu5 xu5Var = fmd.a;
            if (obj == xu5Var) {
                return;
            }
            i74 i74Var = obj instanceof i74 ? (i74) obj : null;
            if (i74Var != null) {
                i74Var.c(this);
            }
            this._heap = xu5Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
