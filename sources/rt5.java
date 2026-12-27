// default package

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rt5 implements v9a {
    public final int a;
    public final vt5 b;
    public int c = -1;

    public rt5(vt5 vt5Var, int i) {
        this.b = vt5Var;
        this.a = i;
    }

    @Override // v9a
    public final int a() {
        return 0;
    }

    @Override // v9a
    public final void b() {
        int i = this.c;
        vt5 vt5Var = this.b;
        if (i == -2) {
            vt5Var.b();
            throw new ep2(cz6.n("Unable to bind a sample queue to TrackGroup with MIME type ", vt5Var.c0.a(this.a).d[0].t, "."));
        }
        if (i == -1) {
            vt5Var.C();
        } else if (i != -3) {
            vt5Var.C();
            vt5Var.P[i].C();
        }
    }

    public final void c() {
        v2h.f(this.c == -1);
        vt5 vt5Var = this.b;
        vt5Var.b();
        vt5Var.e0.getClass();
        int[] iArr = vt5Var.e0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (vt5Var.d0.contains(vt5Var.c0.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = vt5Var.h0;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean d() {
        int i = this.c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // v9a
    public final boolean j() {
        if (this.c == -3) {
            return true;
        }
        if (!d()) {
            return false;
        }
        int i = this.c;
        vt5 vt5Var = this.b;
        return !vt5Var.A() && vt5Var.P[i].A(vt5Var.n0);
    }

    @Override // v9a
    public final int n(long j) {
        Object next;
        Object obj;
        if (!d()) {
            return 0;
        }
        int i = this.c;
        vt5 vt5Var = this.b;
        if (vt5Var.A()) {
            return 0;
        }
        ut5 ut5Var = vt5Var.P[i];
        int x = ut5Var.x(j, vt5Var.n0);
        ArrayList arrayList = vt5Var.H;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                obj = w50.g(1, arrayList);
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
        vs5 vs5Var = (vs5) obj;
        if (vs5Var != null && !vs5Var.g()) {
            x = Math.min(x, vs5Var.f(i) - ut5Var.v());
        }
        ut5Var.L(x);
        return x;
    }

    @Override // v9a
    public final int u(si4 si4Var, se3 se3Var, int i) {
        bx4 bx4Var;
        if (this.c == -3) {
            se3Var.addFlag(4);
            return -4;
        }
        if (d()) {
            int i2 = this.c;
            vt5 vt5Var = this.b;
            ArrayList arrayList = vt5Var.H;
            if (!vt5Var.A()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((vs5) arrayList.get(i4)).w;
                        int length = vt5Var.P.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (vt5Var.h0[i6] && vt5Var.P[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    ufe.d0(0, i4, arrayList);
                    vs5 vs5Var = (vs5) arrayList.get(0);
                    bx4 bx4Var2 = vs5Var.d;
                    if (!bx4Var2.equals(vt5Var.a0)) {
                        vt5Var.w.j(vt5Var.b, bx4Var2, vs5Var.e, vs5Var.f, vs5Var.h);
                    }
                    vt5Var.a0 = bx4Var2;
                }
                if (arrayList.isEmpty() || ((vs5) arrayList.get(0)).g()) {
                    int F = vt5Var.P[i2].F(si4Var, se3Var, i, vt5Var.n0);
                    if (F == -5) {
                        bx4 bx4Var3 = (bx4) si4Var.c;
                        bx4Var3.getClass();
                        if (i2 == vt5Var.V) {
                            int b = lwg.b(vt5Var.P[i2].E());
                            while (i3 < arrayList.size() && ((vs5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                bx4Var = ((vs5) arrayList.get(i3)).d;
                            } else {
                                bx4Var = vt5Var.Z;
                                bx4Var.getClass();
                            }
                            bx4Var3 = bx4Var3.e(bx4Var);
                        }
                        si4Var.c = bx4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
