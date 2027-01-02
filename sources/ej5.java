// default package

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ej5 implements ss9 {
    public final int a;
    public final ij5 b;
    public int c = -1;

    public ej5(ij5 ij5Var, int i) {
        this.b = ij5Var;
        this.a = i;
    }

    @Override // ss9
    public final int a() {
        return 0;
    }

    public final void b() {
        d7i.f(this.c == -1);
        ij5 ij5Var = this.b;
        ij5Var.e();
        ij5Var.e0.getClass();
        int[] iArr = ij5Var.e0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (ij5Var.d0.contains(ij5Var.c0.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = ij5Var.h0;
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

    @Override // ss9
    public final void e() {
        int i = this.c;
        ij5 ij5Var = this.b;
        if (i == -2) {
            ij5Var.e();
            throw new ik2(tm6.p("Unable to bind a sample queue to TrackGroup with MIME type ", ij5Var.c0.a(this.a).d[0].t, "."));
        }
        if (i == -1) {
            ij5Var.C();
        } else if (i != -3) {
            ij5Var.C();
            ij5Var.P[i].C();
        }
    }

    @Override // ss9
    public final boolean j() {
        if (this.c == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i = this.c;
        ij5 ij5Var = this.b;
        return !ij5Var.A() && ij5Var.P[i].A(ij5Var.n0);
    }

    @Override // ss9
    public final int n(long j) {
        Object next;
        Object obj;
        if (!c()) {
            return 0;
        }
        int i = this.c;
        ij5 ij5Var = this.b;
        if (ij5Var.A()) {
            return 0;
        }
        hj5 hj5Var = ij5Var.P[i];
        int x = hj5Var.x(j, ij5Var.n0);
        ArrayList arrayList = ij5Var.H;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                obj = b50.g(1, arrayList);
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
        ii5 ii5Var = (ii5) obj;
        if (ii5Var != null && !ii5Var.h()) {
            x = Math.min(x, ii5Var.g(i) - hj5Var.v());
        }
        hj5Var.L(x);
        return x;
    }

    @Override // ss9
    public final int o(nf3 nf3Var, d93 d93Var, int i) {
        wo4 wo4Var;
        if (this.c == -3) {
            d93Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            ij5 ij5Var = this.b;
            ArrayList arrayList = ij5Var.H;
            if (!ij5Var.A()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((ii5) arrayList.get(i4)).w;
                        int length = ij5Var.P.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (ij5Var.h0[i6] && ij5Var.P[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    ojf.d0(0, i4, arrayList);
                    ii5 ii5Var = (ii5) arrayList.get(0);
                    wo4 wo4Var2 = ii5Var.d;
                    if (!wo4Var2.equals(ij5Var.a0)) {
                        ij5Var.w.n(ij5Var.b, wo4Var2, ii5Var.e, ii5Var.f, ii5Var.h);
                    }
                    ij5Var.a0 = wo4Var2;
                }
                if (arrayList.isEmpty() || ((ii5) arrayList.get(0)).h()) {
                    int F = ij5Var.P[i2].F(nf3Var, d93Var, i, ij5Var.n0);
                    if (F == -5) {
                        wo4 wo4Var3 = (wo4) nf3Var.c;
                        wo4Var3.getClass();
                        if (i2 == ij5Var.V) {
                            int b = k1i.b(ij5Var.P[i2].E());
                            while (i3 < arrayList.size() && ((ii5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                wo4Var = ((ii5) arrayList.get(i3)).d;
                            } else {
                                wo4Var = ij5Var.Z;
                                wo4Var.getClass();
                            }
                            wo4Var3 = wo4Var3.e(wo4Var);
                        }
                        nf3Var.c = wo4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
