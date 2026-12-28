// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f51 implements yb4 {
    public static final o31 s = new o31();
    public final wb4 a;
    public final int b;
    public final dt4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public v37 f;
    public long h;
    public f7a n;
    public dt4[] r;

    public f51(wb4 wb4Var, int i, dt4 dt4Var) {
        this.a = wb4Var;
        this.b = i;
        this.c = dt4Var;
    }

    @Override // yb4
    public final axe X0(int i, int i2) {
        SparseArray sparseArray = this.d;
        d51 d51Var = (d51) sparseArray.get(i);
        if (d51Var == null) {
            evh.q(this.r == null);
            d51Var = new d51(i, i2, i2 == this.b ? this.c : null);
            v37 v37Var = this.f;
            long j = this.h;
            if (v37Var == null) {
                d51Var.e = d51Var.c;
            } else {
                d51Var.f = j;
                axe L = v37Var.L(i2);
                d51Var.e = L;
                dt4 dt4Var = d51Var.d;
                if (dt4Var != null) {
                    L.g(dt4Var);
                }
            }
            sparseArray.put(i, d51Var);
        }
        return d51Var;
    }

    @Override // yb4
    public final void Z0(f7a f7aVar) {
        this.n = f7aVar;
    }

    public final mj2 a() {
        f7a f7aVar = this.n;
        if (f7aVar instanceof mj2) {
            return (mj2) f7aVar;
        }
        if (f7aVar instanceof os6) {
            return ((os6) f7aVar).a;
        }
        return null;
    }

    public final void b(v37 v37Var, long j, long j2) {
        this.f = v37Var;
        this.h = j2;
        boolean z = this.e;
        wb4 wb4Var = this.a;
        if (!z) {
            wb4Var.f(this);
            if (j != -9223372036854775807L) {
                wb4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        wb4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i >= sparseArray.size()) {
                return;
            }
            d51 d51Var = (d51) sparseArray.valueAt(i);
            if (v37Var == null) {
                d51Var.e = d51Var.c;
            } else {
                d51Var.f = j2;
                axe L = v37Var.L(d51Var.a);
                d51Var.e = L;
                dt4 dt4Var = d51Var.d;
                if (dt4Var != null) {
                    L.g(dt4Var);
                }
            }
            i++;
        }
    }

    @Override // yb4
    public final void n0() {
        SparseArray sparseArray = this.d;
        dt4[] dt4VarArr = new dt4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            dt4 dt4Var = ((d51) sparseArray.valueAt(i)).d;
            dt4Var.getClass();
            dt4VarArr[i] = dt4Var;
        }
        this.r = dt4VarArr;
    }
}
