// default package

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class am5 implements c0a {
    public final int a;
    public final em5 b;
    public int c = -1;

    public am5(em5 em5Var, int i) {
        this.b = em5Var;
        this.a = i;
    }

    @Override // c0a
    public final int a() {
        return 0;
    }

    public final void b() {
        u4f.f(this.c == -1);
        em5 em5Var = this.b;
        em5Var.f();
        em5Var.b0.getClass();
        int[] iArr = em5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (em5Var.a0.contains(em5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = em5Var.e0;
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

    @Override // c0a
    public final void f() {
        int i = this.c;
        em5 em5Var = this.b;
        if (i == -2) {
            em5Var.f();
            throw new rm2(xg4.y("Unable to bind a sample queue to TrackGroup with MIME type ", em5Var.Z.a(this.a).d[0].t, "."));
        }
        if (i == -1) {
            em5Var.C();
        } else if (i != -3) {
            em5Var.C();
            em5Var.M[i].C();
        }
    }

    @Override // c0a
    public final boolean i() {
        if (this.c == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i = this.c;
        em5 em5Var = this.b;
        return !em5Var.z() && em5Var.M[i].A(em5Var.k0);
    }

    @Override // c0a
    public final int m(long j) {
        Object next;
        Object obj;
        if (!c()) {
            return 0;
        }
        int i = this.c;
        em5 em5Var = this.b;
        if (em5Var.z()) {
            return 0;
        }
        dm5 dm5Var = em5Var.M[i];
        int x = dm5Var.x(j, em5Var.k0);
        ArrayList arrayList = em5Var.E;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                obj = f10.g(1, arrayList);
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
        el5 el5Var = (el5) obj;
        if (el5Var != null && !el5Var.h()) {
            x = Math.min(x, el5Var.g(i) - dm5Var.v());
        }
        dm5Var.L(x);
        return x;
    }

    @Override // c0a
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        or4 or4Var;
        if (this.c == -3) {
            wb3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            em5 em5Var = this.b;
            ArrayList arrayList = em5Var.E;
            if (!em5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((el5) arrayList.get(i4)).w;
                        int length = em5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (em5Var.e0[i6] && em5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    dkc.Y(0, i4, arrayList);
                    el5 el5Var = (el5) arrayList.get(0);
                    or4 or4Var2 = el5Var.d;
                    if (!or4Var2.equals(em5Var.X)) {
                        em5Var.w.i(em5Var.b, or4Var2, el5Var.e, el5Var.f, el5Var.h);
                    }
                    em5Var.X = or4Var2;
                }
                if (arrayList.isEmpty() || ((el5) arrayList.get(0)).h()) {
                    int F = em5Var.M[i2].F(xp4Var, wb3Var, i, em5Var.k0);
                    if (F == -5) {
                        or4 or4Var3 = (or4) xp4Var.c;
                        or4Var3.getClass();
                        if (i2 == em5Var.S) {
                            int b = oye.b(em5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((el5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                or4Var = ((el5) arrayList.get(i3)).d;
                            } else {
                                or4Var = em5Var.W;
                                or4Var.getClass();
                            }
                            or4Var3 = or4Var3.d(or4Var);
                        }
                        xp4Var.c = or4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
