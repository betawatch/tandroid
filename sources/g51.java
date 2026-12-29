// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class g51 implements zb4 {
    public static final p31 s = new p31();
    public final xb4 a;
    public final int b;
    public final et4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public c57 f;
    public long h;
    public b9a n;
    public et4[] r;

    public g51(xb4 xb4Var, int i, et4 et4Var) {
        this.a = xb4Var;
        this.b = i;
        this.c = et4Var;
    }

    @Override // zb4
    public final e0f Z0(int i, int i2) {
        SparseArray sparseArray = this.d;
        e51 e51Var = (e51) sparseArray.get(i);
        if (e51Var == null) {
            wyh.q(this.r == null);
            e51Var = new e51(i, i2, i2 == this.b ? this.c : null);
            c57 c57Var = this.f;
            long j = this.h;
            if (c57Var == null) {
                e51Var.e = e51Var.c;
            } else {
                e51Var.f = j;
                e0f L = c57Var.L(i2);
                e51Var.e = L;
                et4 et4Var = e51Var.d;
                if (et4Var != null) {
                    L.g(et4Var);
                }
            }
            sparseArray.put(i, e51Var);
        }
        return e51Var;
    }

    public final nj2 a() {
        b9a b9aVar = this.n;
        if (b9aVar instanceof nj2) {
            return (nj2) b9aVar;
        }
        if (b9aVar instanceof vt6) {
            return ((vt6) b9aVar).a;
        }
        return null;
    }

    public final void b(c57 c57Var, long j, long j2) {
        this.f = c57Var;
        this.h = j2;
        boolean z = this.e;
        xb4 xb4Var = this.a;
        if (!z) {
            xb4Var.f(this);
            if (j != -9223372036854775807L) {
                xb4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        xb4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i >= sparseArray.size()) {
                return;
            }
            e51 e51Var = (e51) sparseArray.valueAt(i);
            if (c57Var == null) {
                e51Var.e = e51Var.c;
            } else {
                e51Var.f = j2;
                e0f L = c57Var.L(e51Var.a);
                e51Var.e = L;
                et4 et4Var = e51Var.d;
                if (et4Var != null) {
                    L.g(et4Var);
                }
            }
            i++;
        }
    }

    @Override // zb4
    public final void h1(b9a b9aVar) {
        this.n = b9aVar;
    }

    @Override // zb4
    public final void z0() {
        SparseArray sparseArray = this.d;
        et4[] et4VarArr = new et4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            et4 et4Var = ((e51) sparseArray.valueAt(i)).d;
            et4Var.getClass();
            et4VarArr[i] = et4Var;
        }
        this.r = et4VarArr;
    }
}
