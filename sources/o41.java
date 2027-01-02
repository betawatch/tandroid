// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o41 implements g84 {
    public static final y21 s = new y21();
    public final e84 a;
    public final int b;
    public final wo4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public xy6 f;
    public long h;
    public qy9 n;
    public wo4[] r;

    public o41(e84 e84Var, int i, wo4 wo4Var) {
        this.a = e84Var;
        this.b = i;
        this.c = wo4Var;
    }

    @Override // g84
    public final p8f D1(int i, int i2) {
        SparseArray sparseArray = this.d;
        m41 m41Var = (m41) sparseArray.get(i);
        if (m41Var == null) {
            d7i.q(this.r == null);
            m41Var = new m41(i, i2, i2 == this.b ? this.c : null);
            xy6 xy6Var = this.f;
            long j = this.h;
            if (xy6Var == null) {
                m41Var.e = m41Var.c;
            } else {
                m41Var.f = j;
                p8f V = xy6Var.V(i2);
                m41Var.e = V;
                wo4 wo4Var = m41Var.d;
                if (wo4Var != null) {
                    V.g(wo4Var);
                }
            }
            sparseArray.put(i, m41Var);
        }
        return m41Var;
    }

    @Override // g84
    public final void I1(qy9 qy9Var) {
        this.n = qy9Var;
    }

    @Override // g84
    public final void J0() {
        SparseArray sparseArray = this.d;
        wo4[] wo4VarArr = new wo4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            wo4 wo4Var = ((m41) sparseArray.valueAt(i)).d;
            wo4Var.getClass();
            wo4VarArr[i] = wo4Var;
        }
        this.r = wo4VarArr;
    }

    public final fh2 a() {
        qy9 qy9Var = this.n;
        if (qy9Var instanceof fh2) {
            return (fh2) qy9Var;
        }
        if (qy9Var instanceof un6) {
            return ((un6) qy9Var).a;
        }
        return null;
    }

    public final void b(xy6 xy6Var, long j, long j2) {
        this.f = xy6Var;
        this.h = j2;
        boolean z = this.e;
        e84 e84Var = this.a;
        if (!z) {
            e84Var.f(this);
            if (j != -9223372036854775807L) {
                e84Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        e84Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i >= sparseArray.size()) {
                return;
            }
            m41 m41Var = (m41) sparseArray.valueAt(i);
            if (xy6Var == null) {
                m41Var.e = m41Var.c;
            } else {
                m41Var.f = j2;
                p8f V = xy6Var.V(m41Var.a);
                m41Var.e = V;
                wo4 wo4Var = m41Var.d;
                if (wo4Var != null) {
                    V.g(wo4Var);
                }
            }
            i++;
        }
    }
}
