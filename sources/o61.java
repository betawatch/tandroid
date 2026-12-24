// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o61 implements vf4 {
    public static final w41 s = new w41();
    public final tf4 a;
    public final int b;
    public final ix4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public ab7 f;
    public long h;
    public iha n;
    public ix4[] r;

    public o61(tf4 tf4Var, int i, ix4 ix4Var) {
        this.a = tf4Var;
        this.b = i;
        this.c = ix4Var;
    }

    @Override // vf4
    public final void A1(iha ihaVar) {
        this.n = ihaVar;
    }

    public final im2 a() {
        iha ihaVar = this.n;
        if (ihaVar instanceof im2) {
            return (im2) ihaVar;
        }
        if (ihaVar instanceof uz6) {
            return ((uz6) ihaVar).a;
        }
        return null;
    }

    @Override // vf4
    public final void a0() {
        SparseArray sparseArray = this.d;
        ix4[] ix4VarArr = new ix4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            ix4 ix4Var = ((m61) sparseArray.valueAt(i)).d;
            ix4Var.getClass();
            ix4VarArr[i] = ix4Var;
        }
        this.r = ix4VarArr;
    }

    public final void b(ab7 ab7Var, long j, long j2) {
        this.f = ab7Var;
        this.h = j2;
        boolean z = this.e;
        tf4 tf4Var = this.a;
        if (!z) {
            tf4Var.f(this);
            if (j != -9223372036854775807L) {
                tf4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        tf4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i >= sparseArray.size()) {
                return;
            }
            m61 m61Var = (m61) sparseArray.valueAt(i);
            if (ab7Var == null) {
                m61Var.e = m61Var.c;
            } else {
                m61Var.f = j2;
                vmc R = ab7Var.R(m61Var.a);
                m61Var.e = R;
                ix4 ix4Var = m61Var.d;
                if (ix4Var != null) {
                    R.g(ix4Var);
                }
            }
            i++;
        }
    }

    @Override // vf4
    public final vmc n1(int i, int i2) {
        SparseArray sparseArray = this.d;
        m61 m61Var = (m61) sparseArray.get(i);
        if (m61Var == null) {
            alf.q(this.r == null);
            m61Var = new m61(i, i2, i2 == this.b ? this.c : null);
            ab7 ab7Var = this.f;
            long j = this.h;
            if (ab7Var == null) {
                m61Var.e = m61Var.c;
            } else {
                m61Var.f = j;
                vmc R = ab7Var.R(i2);
                m61Var.e = R;
                ix4 ix4Var = m61Var.d;
                if (ix4Var != null) {
                    R.g(ix4Var);
                }
            }
            sparseArray.put(i, m61Var);
        }
        return m61Var;
    }
}
