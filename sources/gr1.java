// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gr1 extends p89 {
    public boolean b;
    public final /* synthetic */ ku1 d;
    public float a = 0.0f;
    public final int c = pm.M(100.0f);

    public gr1(ku1 ku1Var) {
        this.d = ku1Var;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        ku1 ku1Var = this.d;
        if (i == 0) {
            nb2 nb2Var = ku1Var.I2;
            if (nb2Var != null) {
                ku1Var.Hc(nb2Var, -1, ku1Var.J2, ku1Var.K2);
                ku1Var.I2 = null;
            }
            ku1Var.C3 = false;
            ku1Var.D3 = false;
            ku1Var.E3 = false;
            ku1Var.F3 = false;
            ku1Var.N7(true);
            ku1Var.O7(true);
            if (yda.o() == 0) {
                int i2 = ku1.Yd;
                jq7.e().k(jq7.m1, 512);
            }
            jq7.e().k(jq7.o1, new Object[0]);
            ku1Var.E0.setOverScrollMode(0);
            ku1Var.D9.U();
            ku1Var.be(false);
            ku1Var.bb = false;
            return;
        }
        yh5 yh5Var = ku1Var.R1;
        if (yh5Var != null && yh5Var.c0) {
            yh5Var.f(true);
        }
        xo xoVar = ku1Var.p3;
        if (xoVar != null && xoVar.getVisibility() == 0 && ku1Var.g8()) {
            pm.x1(ku1Var.getParentActivity().getCurrentFocus());
        }
        ku1Var.jb();
        if (i == 2) {
            ku1Var.W4 = true;
            ku1Var.E3 = true;
        } else if (i == 1) {
            ku1Var.I2 = null;
            ku1Var.W4 = true;
            ku1Var.C3 = true;
            ku1Var.D3 = true;
            ku1Var.F3 = true;
            ku1Var.E3 = true;
        }
        if (yda.o() == 0) {
            int i3 = ku1.Yd;
            jq7.e().k(jq7.l1, 512);
        }
        jq7.e().k(jq7.n1, new Object[0]);
        nd2 nd2Var = ku1Var.Ha;
        if (nd2Var == null || !nd2Var.d()) {
            return;
        }
        ku1Var.Ha.setHiddenByScroll(true);
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        ku1 ku1Var = this.d;
        ku1Var.E0.invalidate();
        this.b = i2 < 0;
        int K0 = ku1Var.G0.K0();
        if (((i2 != 0 && ku1Var.bb && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && ku1Var.g5 != 0) {
            if (!this.b || ku1Var.h5) {
                ku1Var.g5 = 0;
            } else if (!ku1Var.E0.Z1 && K0 != -1) {
                int M0 = ku1Var.G0.M0();
                n57 n57Var = null;
                while (true) {
                    if (M0 < K0) {
                        z = false;
                        break;
                    }
                    View m = ku1Var.G0.m(M0);
                    if (kmh.c(m)) {
                        n57Var = kmh.a(m);
                    }
                    if (n57Var != null && ku1Var.g5 == n57Var.j1()) {
                        z = true;
                        break;
                    }
                    M0--;
                }
                if (!z && n57Var != null && n57Var.j1() < ku1Var.g5) {
                    ku1Var.g5 = 0;
                }
            }
        }
        if (recyclerView.getScrollState() == 1) {
            ku1Var.h5 = false;
            if (!ku1Var.W4 && i2 != 0) {
                ku1Var.W4 = true;
            }
        }
        if (i2 != 0) {
            ku1Var.P7(true);
            if (ku1Var.C3 && !ku1Var.y3) {
                if (ku1Var.k8 != Integer.MAX_VALUE) {
                    ku1Var.ob();
                    ku1Var.be(false);
                }
                ku1Var.yc(true);
            }
        }
        if (ku1Var.a8() && i2 != 0 && ku1Var.D3 && !ku1Var.y3) {
            if (ku1Var.k8 != Integer.MAX_VALUE) {
                ku1Var.ob();
                ku1Var.be(false);
            }
            ku1Var.zc(true);
        }
        ku1Var.t5(true);
        if (K0 != -1) {
            ku1Var.H0.b();
            if (K0 != 0 || !ku1Var.b7[0]) {
                yy6[] yy6VarArr = ku1Var.C1.e;
                yy6 yy6Var = 1 < yy6VarArr.length ? yy6VarArr[1] : null;
                boolean z2 = yy6Var != null && ((wn0) yy6Var.c).f;
                int i3 = this.c;
                if (i2 > 0) {
                    if (!z2) {
                        float f = this.a + i2;
                        this.a = f;
                        if (f > i3) {
                            this.a = 0.0f;
                            ku1Var.M9 = true;
                            ku1Var.yd();
                            ku1Var.D1 = true;
                        }
                    }
                } else if (ku1Var.D1 && z2) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        ku1Var.M9 = false;
                        ku1Var.yd();
                        this.a = 0.0f;
                    }
                }
            } else if (i2 >= 0) {
                ku1Var.M9 = false;
                ku1Var.yd();
            }
        }
        ku1Var.Y7();
        ku1Var.D9.F();
        ArrayList arrayList = ku1Var.gb.J;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((ow3) arrayList.get(i4)).c) {
                ((ow3) arrayList.get(i4)).b -= i2;
            }
        }
        w59 w59Var = w59.B;
        if (w59Var != null) {
            w59Var.r -= i2;
            if (i2 != 0) {
                w59Var.u = true;
            }
        }
        ku1Var.B5(false);
        yh5 yh5Var = ku1Var.Q1;
        if (yh5Var != null) {
            if (yh5Var.c0) {
                yh5Var.f(true);
            } else if (!ku1Var.fd) {
                ku1Var.ed = System.currentTimeMillis();
                byte b = 7;
                pm.r(new mp1(ku1Var, b));
                pm.i3(new mp1(ku1Var, b), 2000L);
            }
        }
        us1 us1Var = ku1Var.U1;
        if (us1Var != null && us1Var.c0) {
            us1Var.f(true);
        }
        yh5 yh5Var2 = ku1Var.S1;
        if (yh5Var2 == null || !yh5Var2.c0) {
            byte b2 = 8;
            pm.r(new mp1(ku1Var, b2));
            pm.i3(new mp1(ku1Var, b2), 2000L);
        } else {
            yh5Var2.f(true);
        }
        yh5 yh5Var3 = ku1Var.T1;
        if (yh5Var3 != null) {
            yh5Var3.f(true);
        }
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var != null) {
            pr1Var.P0();
        }
        pta ptaVar = ku1Var.Gd;
        if (ptaVar != null) {
            ptaVar.invalidate();
        }
        tu1 tu1Var = ku1Var.ad;
        if (tu1Var == null || tu1Var.b <= 0) {
            return;
        }
        int childCount = tu1Var.a.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = tu1Var.a.getChildAt(i5);
            if (childAt instanceof nb2 ? tu1Var.a(((nb2) childAt).getMessageObject()) : childAt instanceof pl1 ? tu1Var.a(((pl1) childAt).getMessageObject()) : false) {
                return;
            }
        }
        tu1Var.b(0, 0L);
    }
}
