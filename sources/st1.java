// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class st1 extends go9 {
    public boolean b;
    public final /* synthetic */ qx1 d;
    public float a = 0.0f;
    public final int c = an.M(100.0f);

    public st1(qx1 qx1Var) {
        this.d = qx1Var;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        qx1 qx1Var = this.d;
        if (i == 0) {
            vf2 vf2Var = qx1Var.I2;
            if (vf2Var != null) {
                qx1Var.Fc(vf2Var, -1, qx1Var.J2, qx1Var.K2);
                qx1Var.I2 = null;
            }
            qx1Var.C3 = false;
            qx1Var.D3 = false;
            qx1Var.E3 = false;
            qx1Var.F3 = false;
            qx1Var.N7(true);
            qx1Var.O7(true);
            if (pwa.o() == 0) {
                int i2 = qx1.Yd;
                q28.e().k(q28.m1, 512);
            }
            q28.e().k(q28.o1, new Object[0]);
            qx1Var.E0.setOverScrollMode(0);
            qx1Var.D9.U();
            qx1Var.Zd(false);
            qx1Var.bb = false;
            return;
        }
        ls5 ls5Var = qx1Var.R1;
        if (ls5Var != null && ls5Var.c0) {
            ls5Var.f(true);
        }
        ip ipVar = qx1Var.p3;
        if (ipVar != null && ipVar.getVisibility() == 0 && qx1Var.g8()) {
            an.x1(qx1Var.getParentActivity().getCurrentFocus());
        }
        qx1Var.jb();
        if (i == 2) {
            qx1Var.W4 = true;
            qx1Var.E3 = true;
        } else if (i == 1) {
            qx1Var.I2 = null;
            qx1Var.W4 = true;
            qx1Var.C3 = true;
            qx1Var.D3 = true;
            qx1Var.F3 = true;
            qx1Var.E3 = true;
        }
        if (pwa.o() == 0) {
            int i3 = qx1.Yd;
            q28.e().k(q28.l1, 512);
        }
        q28.e().k(q28.n1, new Object[0]);
        zh2 zh2Var = qx1Var.Ha;
        if (zh2Var == null || !zh2Var.d()) {
            return;
        }
        qx1Var.Ha.setHiddenByScroll(true);
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        qx1 qx1Var = this.d;
        qx1Var.E0.invalidate();
        this.b = i2 < 0;
        int K0 = qx1Var.G0.K0();
        if (((i2 != 0 && qx1Var.bb && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && qx1Var.g5 != 0) {
            if (!this.b || qx1Var.h5) {
                qx1Var.g5 = 0;
            } else if (!qx1Var.E0.Z1 && K0 != -1) {
                int M0 = qx1Var.G0.M0();
                hh7 hh7Var = null;
                while (true) {
                    if (M0 < K0) {
                        z = false;
                        break;
                    }
                    View m = qx1Var.G0.m(M0);
                    if (p2g.c(m)) {
                        hh7Var = p2g.a(m);
                    }
                    if (hh7Var != null && qx1Var.g5 == hh7Var.i1()) {
                        z = true;
                        break;
                    }
                    M0--;
                }
                if (!z && hh7Var != null && hh7Var.i1() < qx1Var.g5) {
                    qx1Var.g5 = 0;
                }
            }
        }
        if (recyclerView.getScrollState() == 1) {
            qx1Var.h5 = false;
            if (!qx1Var.W4 && i2 != 0) {
                qx1Var.W4 = true;
            }
        }
        if (i2 != 0) {
            qx1Var.P7(true);
            if (qx1Var.C3 && !qx1Var.y3) {
                if (qx1Var.k8 != Integer.MAX_VALUE) {
                    qx1Var.ob();
                    qx1Var.Zd(false);
                }
                qx1Var.wc(true);
            }
        }
        if (qx1Var.a8() && i2 != 0 && qx1Var.D3 && !qx1Var.y3) {
            if (qx1Var.k8 != Integer.MAX_VALUE) {
                qx1Var.ob();
                qx1Var.Zd(false);
            }
            qx1Var.xc(true);
        }
        qx1Var.t5(true);
        if (K0 != -1) {
            qx1Var.H0.b();
            if (K0 != 0 || !qx1Var.b7[0]) {
                fa7[] fa7VarArr = qx1Var.C1.e;
                fa7 fa7Var = 1 < fa7VarArr.length ? fa7VarArr[1] : null;
                boolean z2 = fa7Var != null && ((bp0) fa7Var.c).f;
                int i3 = this.c;
                if (i2 > 0) {
                    if (!z2) {
                        float f = this.a + i2;
                        this.a = f;
                        if (f > i3) {
                            this.a = 0.0f;
                            qx1Var.M9 = true;
                            qx1Var.wd();
                            qx1Var.D1 = true;
                        }
                    }
                } else if (qx1Var.D1 && z2) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        qx1Var.M9 = false;
                        qx1Var.wd();
                        this.a = 0.0f;
                    }
                }
            } else if (i2 >= 0) {
                qx1Var.M9 = false;
                qx1Var.wd();
            }
        }
        qx1Var.Y7();
        qx1Var.D9.F();
        ArrayList arrayList = qx1Var.gb.J;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((r24) arrayList.get(i4)).c) {
                ((r24) arrayList.get(i4)).b -= i2;
            }
        }
        gl9 gl9Var = gl9.B;
        if (gl9Var != null) {
            gl9Var.r -= i2;
            if (i2 != 0) {
                gl9Var.u = true;
            }
        }
        qx1Var.B5(false);
        ls5 ls5Var = qx1Var.Q1;
        if (ls5Var != null) {
            if (ls5Var.c0) {
                ls5Var.f(true);
            } else if (!qx1Var.fd) {
                qx1Var.ed = System.currentTimeMillis();
                byte b = 7;
                an.r(new ur1(qx1Var, b));
                an.i3(new ur1(qx1Var, b), 2000L);
            }
        }
        nv1 nv1Var = qx1Var.U1;
        if (nv1Var != null && nv1Var.c0) {
            nv1Var.f(true);
        }
        ls5 ls5Var2 = qx1Var.S1;
        if (ls5Var2 == null || !ls5Var2.c0) {
            byte b2 = 8;
            an.r(new ur1(qx1Var, b2));
            an.i3(new ur1(qx1Var, b2), 2000L);
        } else {
            ls5Var2.f(true);
        }
        ls5 ls5Var3 = qx1Var.T1;
        if (ls5Var3 != null) {
            ls5Var3.f(true);
        }
        du1 du1Var = qx1Var.e0;
        if (du1Var != null) {
            du1Var.P0();
        }
        vdb vdbVar = qx1Var.Gd;
        if (vdbVar != null) {
            vdbVar.invalidate();
        }
        ay1 ay1Var = qx1Var.ad;
        if (ay1Var == null || ay1Var.b <= 0) {
            return;
        }
        int childCount = ay1Var.a.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = ay1Var.a.getChildAt(i5);
            if (childAt instanceof vf2 ? ay1Var.a(((vf2) childAt).getMessageObject()) : childAt instanceof yn1 ? ay1Var.a(((yn1) childAt).getMessageObject()) : false) {
                return;
            }
        }
        ay1Var.b(0, 0L);
    }
}
