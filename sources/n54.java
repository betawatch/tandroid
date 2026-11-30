// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class n54 implements Runnable, Comparable, rp3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public n54(long j) {
        this.a = j;
    }

    public final bvb b() {
        Object obj = this._heap;
        if (obj instanceof bvb) {
            return (bvb) obj;
        }
        return null;
    }

    public final int c(long j, o54 o54Var, p54 p54Var) {
        synchronized (this) {
            if (this._heap == hid.a) {
                return 2;
            }
            synchronized (o54Var) {
                n54[] n54VarArr = o54Var.a;
                n54 n54Var = n54VarArr != null ? n54VarArr[0] : null;
                int i = p54.s;
                if (ex.a.getIntVolatile(p54Var, p54.n) != 0) {
                    return 1;
                }
                if (n54Var == null) {
                    o54Var.c = j;
                } else {
                    long j2 = n54Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = o54Var.c;
                    if (j - j3 > 0) {
                        o54Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                o54Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((n54) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(o54 o54Var) {
        if (this._heap != hid.a) {
            this._heap = o54Var;
        } else {
            wd6.i("Failed requirement.");
        }
    }

    @Override // rp3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            sy5 sy5Var = hid.a;
            if (obj == sy5Var) {
                return;
            }
            o54 o54Var = obj instanceof o54 ? (o54) obj : null;
            if (o54Var != null) {
                o54Var.c(this);
            }
            this._heap = sy5Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
