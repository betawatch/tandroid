// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class q44 implements Runnable, Comparable, vp3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public q44(long j) {
        this.a = j;
    }

    public final dye b() {
        Object obj = this._heap;
        if (obj instanceof dye) {
            return (dye) obj;
        }
        return null;
    }

    public final int c(long j, r44 r44Var, s44 s44Var) {
        synchronized (this) {
            if (this._heap == jmg.a) {
                return 2;
            }
            synchronized (r44Var) {
                q44[] q44VarArr = r44Var.a;
                q44 q44Var = q44VarArr != null ? q44VarArr[0] : null;
                int i = s44.s;
                if (iy.a.getIntVolatile(s44Var, s44.n) != 0) {
                    return 1;
                }
                if (q44Var == null) {
                    r44Var.c = j;
                } else {
                    long j2 = q44Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = r44Var.c;
                    if (j - j3 > 0) {
                        r44Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                r44Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((q44) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(r44 r44Var) {
        if (this._heap != jmg.a) {
            this._heap = r44Var;
        } else {
            ld6.l("Failed requirement.");
        }
    }

    @Override // vp3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            za4 za4Var = jmg.a;
            if (obj == za4Var) {
                return;
            }
            r44 r44Var = obj instanceof r44 ? (r44) obj : null;
            if (r44Var != null) {
                r44Var.c(this);
            }
            this._heap = za4Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
