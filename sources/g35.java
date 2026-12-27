// default package

import android.text.TextUtils;
import android.util.SparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g35 {
    public final SparseArray a;

    public g35(byte b) {
        switch (b) {
            case 1:
                this.a = new SparseArray();
                break;
            default:
                this.a = new SparseArray();
                break;
        }
    }

    public final f17 a(n25 n25Var) {
        int i = n25Var.a;
        SparseArray sparseArray = this.a;
        f35 f35Var = (f35) sparseArray.get(i);
        if (f35Var == null) {
            int i2 = n25Var.b;
            int i3 = n25Var.a;
            long j = n25Var.d;
            String str = n25Var.e;
            f35Var = new f35(n25Var, new f17(i2, i3, n25Var.f, n25Var.g, n25Var.h, n25Var.i, j, n25Var.j, str, n25Var.c));
            sparseArray.put(i3, f35Var);
        }
        return f35Var.b;
    }

    public final n25 b(f17 f17Var) {
        f35 f35Var = (f35) this.a.get(f17Var.C);
        if (f35Var == null || f35Var.b != f17Var) {
            return null;
        }
        return f35Var.a;
    }

    public final void c(n35 n35Var, e35 e35Var) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            f35 f35Var = (f35) this.a.valueAt(size);
            n25 n25Var = f35Var.a;
            n25 c = n35Var.c(n25Var.a, n25Var.c);
            if (c == null) {
                c = n35Var.c(f35Var.a.a, !r3.c);
            }
            if (c == null) {
                if (!e35Var.c(f35Var.b)) {
                    this.a.removeAt(size);
                }
            } else if (c != f35Var.a) {
                f17 f17Var = f35Var.b;
                boolean z = (TextUtils.equals(f17Var.I, c.e) && f17Var.H == c.j && f17Var.D == c.d) ? false : true;
                f17Var.B = c.b;
                f17Var.D = c.d;
                f17Var.I = c.e;
                f17Var.J = c.f;
                f17Var.E = c.g;
                f17Var.F = c.h;
                f17Var.G = c.i;
                f17Var.H = c.j;
                if (z) {
                    synchronized (f17Var) {
                        f17Var.V = false;
                        f17Var.W = false;
                        f17Var.m = 0L;
                        f17Var.P = 0L;
                        f17Var.b = c.c;
                    }
                }
                f35Var.a = c;
            } else {
                continue;
            }
        }
    }
}
