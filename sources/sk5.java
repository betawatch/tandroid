// default package

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sk5 implements tx9 {
    public final int a;
    public final wk5 b;
    public int c = -1;

    public sk5(wk5 wk5Var, int i) {
        this.b = wk5Var;
        this.a = i;
    }

    @Override // tx9
    public final int a() {
        return 0;
    }

    public final void b() {
        x1f.f(this.c == -1);
        wk5 wk5Var = this.b;
        wk5Var.g();
        wk5Var.b0.getClass();
        int[] iArr = wk5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (wk5Var.a0.contains(wk5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = wk5Var.e0;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean c() {
        int i = this.c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // tx9
    public final void g() {
        int i = this.c;
        wk5 wk5Var = this.b;
        if (i == -2) {
            wk5Var.g();
            throw new zl2(sw6.o("Unable to bind a sample queue to TrackGroup with MIME type ", wk5Var.Z.a(this.a).d[0].t, "."));
        }
        if (i == -1) {
            wk5Var.C();
        } else if (i != -3) {
            wk5Var.C();
            wk5Var.M[i].C();
        }
    }

    @Override // tx9
    public final boolean i() {
        if (this.c == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i = this.c;
        wk5 wk5Var = this.b;
        return !wk5Var.z() && wk5Var.M[i].A(wk5Var.k0);
    }

    @Override // tx9
    public final int m(long j) {
        Object next;
        Object obj;
        if (!c()) {
            return 0;
        }
        int i = this.c;
        wk5 wk5Var = this.b;
        if (wk5Var.z()) {
            return 0;
        }
        vk5 vk5Var = wk5Var.M[i];
        int x = vk5Var.x(j, wk5Var.k0);
        ArrayList arrayList = wk5Var.E;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                obj = m00.g(1, arrayList);
            }
            obj = null;
        } else {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            }
            obj = null;
        }
        wj5 wj5Var = (wj5) obj;
        if (wj5Var != null && !wj5Var.h()) {
            x = Math.min(x, wj5Var.g(i) - vk5Var.v());
        }
        vk5Var.L(x);
        return x;
    }

    @Override // tx9
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        kq4 kq4Var;
        if (this.c == -3) {
            ya3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            wk5 wk5Var = this.b;
            ArrayList arrayList = wk5Var.E;
            if (!wk5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((wj5) arrayList.get(i4)).w;
                        int length = wk5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (wk5Var.e0[i6] && wk5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    jhc.Y(0, i4, arrayList);
                    wj5 wj5Var = (wj5) arrayList.get(0);
                    kq4 kq4Var2 = wj5Var.d;
                    if (!kq4Var2.equals(wk5Var.X)) {
                        wk5Var.w.i(wk5Var.b, kq4Var2, wj5Var.e, wj5Var.f, wj5Var.h);
                    }
                    wk5Var.X = kq4Var2;
                }
                if (arrayList.isEmpty() || ((wj5) arrayList.get(0)).h()) {
                    int F = wk5Var.M[i2].F(jl4Var, ya3Var, i, wk5Var.k0);
                    if (F == -5) {
                        kq4 kq4Var3 = (kq4) jl4Var.c;
                        kq4Var3.getClass();
                        if (i2 == wk5Var.S) {
                            int b = vve.b(wk5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((wj5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                kq4Var = ((wj5) arrayList.get(i3)).d;
                            } else {
                                kq4Var = wk5Var.W;
                                kq4Var.getClass();
                            }
                            kq4Var3 = kq4Var3.d(kq4Var);
                        }
                        jl4Var.c = kq4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
