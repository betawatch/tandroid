// default package

import android.text.TextUtils;
import android.util.SparseArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mx4 {
    public final SparseArray a;

    public mx4(byte b) {
        switch (b) {
            case 1:
                this.a = new SparseArray();
                break;
            default:
                this.a = new SparseArray();
                break;
        }
    }

    public final ct6 a(sw4 sw4Var) {
        int i = sw4Var.a;
        SparseArray sparseArray = this.a;
        lx4 lx4Var = (lx4) sparseArray.get(i);
        if (lx4Var == null) {
            int i2 = sw4Var.b;
            int i3 = sw4Var.a;
            long j = sw4Var.d;
            String str = sw4Var.e;
            lx4Var = new lx4(sw4Var, new ct6(i2, i3, sw4Var.f, sw4Var.g, sw4Var.h, sw4Var.i, j, sw4Var.j, str, sw4Var.c));
            sparseArray.put(i3, lx4Var);
        }
        return lx4Var.b;
    }

    public final sw4 b(ct6 ct6Var) {
        lx4 lx4Var = (lx4) this.a.get(ct6Var.C);
        if (lx4Var == null || lx4Var.b != ct6Var) {
            return null;
        }
        return lx4Var.a;
    }

    public final void c(tx4 tx4Var, kx4 kx4Var) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            lx4 lx4Var = (lx4) this.a.valueAt(size);
            sw4 sw4Var = lx4Var.a;
            sw4 c = tx4Var.c(sw4Var.a, sw4Var.c);
            if (c == null) {
                c = tx4Var.c(lx4Var.a.a, !r3.c);
            }
            if (c == null) {
                if (!kx4Var.d(lx4Var.b)) {
                    this.a.removeAt(size);
                }
            } else if (c != lx4Var.a) {
                ct6 ct6Var = lx4Var.b;
                boolean z = (TextUtils.equals(ct6Var.I, c.e) && ct6Var.H == c.j && ct6Var.D == c.d) ? false : true;
                ct6Var.B = c.b;
                ct6Var.D = c.d;
                ct6Var.I = c.e;
                ct6Var.J = c.f;
                ct6Var.E = c.g;
                ct6Var.F = c.h;
                ct6Var.G = c.i;
                ct6Var.H = c.j;
                if (z) {
                    synchronized (ct6Var) {
                        ct6Var.V = false;
                        ct6Var.W = false;
                        ct6Var.m = 0L;
                        ct6Var.P = 0L;
                        ct6Var.b = c.c;
                    }
                }
                lx4Var.a = c;
            } else {
                continue;
            }
        }
    }
}
