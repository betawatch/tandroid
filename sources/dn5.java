// default package

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dn5 implements o0a {
    public final int a;
    public final hn5 b;
    public int c = -1;

    public dn5(hn5 hn5Var, int i) {
        this.b = hn5Var;
        this.a = i;
    }

    @Override // o0a
    public final int a() {
        return 0;
    }

    public final void b() {
        g5f.f(this.c == -1);
        hn5 hn5Var = this.b;
        hn5Var.f();
        hn5Var.b0.getClass();
        int[] iArr = hn5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (hn5Var.a0.contains(hn5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = hn5Var.e0;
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

    @Override // o0a
    public final void f() {
        int i = this.c;
        hn5 hn5Var = this.b;
        if (i == -2) {
            hn5Var.f();
            throw new wm2(ah4.y("Unable to bind a sample queue to TrackGroup with MIME type ", hn5Var.Z.a(this.a).d[0].t, "."));
        }
        if (i == -1) {
            hn5Var.C();
        } else if (i != -3) {
            hn5Var.C();
            hn5Var.M[i].C();
        }
    }

    @Override // o0a
    public final boolean j() {
        if (this.c == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i = this.c;
        hn5 hn5Var = this.b;
        return !hn5Var.z() && hn5Var.M[i].A(hn5Var.k0);
    }

    @Override // o0a
    public final int n(long j) {
        Object next;
        Object obj;
        if (!c()) {
            return 0;
        }
        int i = this.c;
        hn5 hn5Var = this.b;
        if (hn5Var.z()) {
            return 0;
        }
        gn5 gn5Var = hn5Var.M[i];
        int x = gn5Var.x(j, hn5Var.k0);
        ArrayList arrayList = hn5Var.E;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                obj = j10.g(1, arrayList);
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
        hm5 hm5Var = (hm5) obj;
        if (hm5Var != null && !hm5Var.h()) {
            x = Math.min(x, hm5Var.g(i) - gn5Var.v());
        }
        gn5Var.L(x);
        return x;
    }

    @Override // o0a
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        sr4 sr4Var;
        if (this.c == -3) {
            zb3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            hn5 hn5Var = this.b;
            ArrayList arrayList = hn5Var.E;
            if (!hn5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((hm5) arrayList.get(i4)).w;
                        int length = hn5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (hn5Var.e0[i6] && hn5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    nkc.Y(0, i4, arrayList);
                    hm5 hm5Var = (hm5) arrayList.get(0);
                    sr4 sr4Var2 = hm5Var.d;
                    if (!sr4Var2.equals(hn5Var.X)) {
                        hn5Var.w.i(hn5Var.b, sr4Var2, hm5Var.e, hm5Var.f, hm5Var.h);
                    }
                    hn5Var.X = sr4Var2;
                }
                if (arrayList.isEmpty() || ((hm5) arrayList.get(0)).h()) {
                    int F = hn5Var.M[i2].F(bq4Var, zb3Var, i, hn5Var.k0);
                    if (F == -5) {
                        sr4 sr4Var3 = (sr4) bq4Var.c;
                        sr4Var3.getClass();
                        if (i2 == hn5Var.S) {
                            int b = aze.b(hn5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((hm5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                sr4Var = ((hm5) arrayList.get(i3)).d;
                            } else {
                                sr4Var = hn5Var.W;
                                sr4Var.getClass();
                            }
                            sr4Var3 = sr4Var3.d(sr4Var);
                        }
                        bq4Var.c = sr4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
