// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ks1 extends vg9 {
    public boolean b;
    public final /* synthetic */ gw1 d;
    public float a = 0.0f;
    public final int c = bm.M(100.0f);

    public ks1(gw1 gw1Var) {
        this.d = gw1Var;
    }

    @Override // vg9
    public final void a(RecyclerView recyclerView, int i) {
        gw1 gw1Var = this.d;
        if (i == 0) {
            yd2 yd2Var = gw1Var.E2;
            if (yd2Var != null) {
                gw1Var.pc(yd2Var, -1, gw1Var.F2, gw1Var.G2);
                gw1Var.E2 = null;
            }
            gw1Var.y3 = false;
            gw1Var.z3 = false;
            gw1Var.A3 = false;
            gw1Var.B3 = false;
            gw1Var.B7(true);
            gw1Var.C7(true);
            if (hoa.o() == 0) {
                int i2 = gw1.Pd;
                sv7.e().k(sv7.m1, 512);
            }
            sv7.e().k(sv7.o1, new Object[0]);
            gw1Var.A0.setOverScrollMode(0);
            gw1Var.w9.U();
            gw1Var.Hd(false);
            gw1Var.Ua = false;
            return;
        }
        vm5 vm5Var = gw1Var.N1;
        if (vm5Var != null && vm5Var.W) {
            vm5Var.f(true);
        }
        jo joVar = gw1Var.l3;
        if (joVar != null && joVar.getVisibility() == 0 && gw1Var.U7()) {
            bm.w1(gw1Var.getParentActivity().getCurrentFocus());
        }
        gw1Var.Va();
        if (i == 2) {
            gw1Var.R4 = true;
            gw1Var.A3 = true;
        } else if (i == 1) {
            gw1Var.E2 = null;
            gw1Var.R4 = true;
            gw1Var.y3 = true;
            gw1Var.z3 = true;
            gw1Var.B3 = true;
            gw1Var.A3 = true;
        }
        if (hoa.o() == 0) {
            int i3 = gw1.Pd;
            sv7.e().k(sv7.l1, 512);
        }
        sv7.e().k(sv7.n1, new Object[0]);
        dg2 dg2Var = gw1Var.Aa;
        if (dg2Var == null || !dg2Var.d()) {
            return;
        }
        gw1Var.Aa.setHiddenByScroll(true);
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        gw1 gw1Var = this.d;
        gw1Var.A0.invalidate();
        this.b = i2 < 0;
        int K0 = gw1Var.C0.K0();
        if (((i2 != 0 && gw1Var.Ua && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && gw1Var.b5 != 0) {
            if (!this.b || gw1Var.c5) {
                gw1Var.b5 = 0;
            } else if (!gw1Var.A0.W1 && K0 != -1) {
                int M0 = gw1Var.C0.M0();
                bb7 bb7Var = null;
                while (true) {
                    if (M0 < K0) {
                        z = false;
                        break;
                    }
                    View m = gw1Var.C0.m(M0);
                    if (d7e.c(m)) {
                        bb7Var = d7e.a(m);
                    }
                    if (bb7Var != null && gw1Var.b5 == bb7Var.f1()) {
                        z = true;
                        break;
                    }
                    M0--;
                }
                if (!z && bb7Var != null && bb7Var.f1() < gw1Var.b5) {
                    gw1Var.b5 = 0;
                }
            }
        }
        if (recyclerView.getScrollState() == 1) {
            gw1Var.c5 = false;
            if (!gw1Var.R4 && i2 != 0) {
                gw1Var.R4 = true;
            }
        }
        if (i2 != 0) {
            gw1Var.D7(true);
            if (gw1Var.y3 && !gw1Var.u3) {
                if (gw1Var.e8 != Integer.MAX_VALUE) {
                    gw1Var.ab();
                    gw1Var.Hd(false);
                }
                gw1Var.gc(true);
            }
        }
        if (gw1Var.O7() && i2 != 0 && gw1Var.z3 && !gw1Var.u3) {
            if (gw1Var.e8 != Integer.MAX_VALUE) {
                gw1Var.ab();
                gw1Var.Hd(false);
            }
            gw1Var.hc(true);
        }
        gw1Var.l5(true);
        if (K0 != -1) {
            gw1Var.D0.b();
            if (K0 != 0 || !gw1Var.W6[0]) {
                w37[] w37VarArr = gw1Var.y1.e;
                w37 w37Var = 1 < w37VarArr.length ? w37VarArr[1] : null;
                boolean z2 = w37Var != null && ((on0) w37Var.c).f;
                int i3 = this.c;
                if (i2 > 0) {
                    if (!z2) {
                        float f = this.a + i2;
                        this.a = f;
                        if (f > i3) {
                            this.a = 0.0f;
                            gw1Var.F9 = true;
                            gw1Var.ed();
                            gw1Var.z1 = true;
                        }
                    }
                } else if (gw1Var.z1 && z2) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        gw1Var.F9 = false;
                        gw1Var.ed();
                        this.a = 0.0f;
                    }
                }
            } else if (i2 >= 0) {
                gw1Var.F9 = false;
                gw1Var.ed();
            }
        }
        gw1Var.M7();
        gw1Var.w9.F();
        ArrayList arrayList = gw1Var.Za.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((uy3) arrayList.get(i4)).c) {
                ((uy3) arrayList.get(i4)).b -= i2;
            }
        }
        ud9 ud9Var = ud9.B;
        if (ud9Var != null) {
            ud9Var.r -= i2;
            if (i2 != 0) {
                ud9Var.u = true;
            }
        }
        gw1Var.t5(false);
        vm5 vm5Var = gw1Var.M1;
        if (vm5Var != null) {
            if (vm5Var.W) {
                vm5Var.f(true);
            } else if (!gw1Var.Wc) {
                gw1Var.Vc = System.currentTimeMillis();
                byte b = 6;
                bm.r(new iq1(gw1Var, b));
                bm.g3(new iq1(gw1Var, b), 2000L);
            }
        }
        fu1 fu1Var = gw1Var.Q1;
        if (fu1Var != null && fu1Var.W) {
            fu1Var.f(true);
        }
        vm5 vm5Var2 = gw1Var.O1;
        if (vm5Var2 == null || !vm5Var2.W) {
            byte b2 = 7;
            bm.r(new iq1(gw1Var, b2));
            bm.g3(new iq1(gw1Var, b2), 2000L);
        } else {
            vm5Var2.f(true);
        }
        vm5 vm5Var3 = gw1Var.P1;
        if (vm5Var3 != null) {
            vm5Var3.f(true);
        }
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            ws1Var.L0();
        }
        h5b h5bVar = gw1Var.xd;
        if (h5bVar != null) {
            h5bVar.invalidate();
        }
        qw1 qw1Var = gw1Var.Rc;
        if (qw1Var == null || qw1Var.b <= 0) {
            return;
        }
        int childCount = qw1Var.a.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = qw1Var.a.getChildAt(i5);
            if (childAt instanceof yd2 ? qw1Var.a(((yd2) childAt).getMessageObject()) : childAt instanceof lm1 ? qw1Var.a(((lm1) childAt).getMessageObject()) : false) {
                return;
            }
        }
        qw1Var.b(0, 0L);
    }
}
