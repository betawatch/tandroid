// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h61 implements nf4 {
    public static final p41 s = new p41();
    public final lf4 a;
    public final int b;
    public final bx4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public ea7 f;
    public long h;
    public bga n;
    public bx4[] r;

    public h61(lf4 lf4Var, int i, bx4 bx4Var) {
        this.a = lf4Var;
        this.b = i;
        this.c = bx4Var;
    }

    @Override // nf4
    public final m4e D0(int i, int i2) {
        SparseArray sparseArray = this.d;
        f61 f61Var = (f61) sparseArray.get(i);
        if (f61Var == null) {
            v2h.q(this.r == null);
            f61Var = new f61(i, i2, i2 == this.b ? this.c : null);
            ea7 ea7Var = this.f;
            long j = this.h;
            if (ea7Var == null) {
                f61Var.e = f61Var.c;
            } else {
                f61Var.f = j;
                m4e K = ea7Var.K(i2);
                f61Var.e = K;
                bx4 bx4Var = f61Var.d;
                if (bx4Var != null) {
                    K.g(bx4Var);
                }
            }
            sparseArray.put(i, f61Var);
        }
        return f61Var;
    }

    @Override // nf4
    public final void E0(bga bgaVar) {
        this.n = bgaVar;
    }

    @Override // nf4
    public final void S() {
        SparseArray sparseArray = this.d;
        bx4[] bx4VarArr = new bx4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            bx4 bx4Var = ((f61) sparseArray.valueAt(i)).d;
            bx4Var.getClass();
            bx4VarArr[i] = bx4Var;
        }
        this.r = bx4VarArr;
    }

    public final yl2 a() {
        bga bgaVar = this.n;
        if (bgaVar instanceof yl2) {
            return (yl2) bgaVar;
        }
        if (bgaVar instanceof yy6) {
            return ((yy6) bgaVar).a;
        }
        return null;
    }

    public final void b(ea7 ea7Var, long j, long j2) {
        this.f = ea7Var;
        this.h = j2;
        boolean z = this.e;
        lf4 lf4Var = this.a;
        if (!z) {
            lf4Var.f(this);
            if (j != -9223372036854775807L) {
                lf4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        lf4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i >= sparseArray.size()) {
                return;
            }
            f61 f61Var = (f61) sparseArray.valueAt(i);
            if (ea7Var == null) {
                f61Var.e = f61Var.c;
            } else {
                f61Var.f = j2;
                m4e K = ea7Var.K(f61Var.a);
                f61Var.e = K;
                bx4 bx4Var = f61Var.d;
                if (bx4Var != null) {
                    K.g(bx4Var);
                }
            }
            i++;
        }
    }
}
