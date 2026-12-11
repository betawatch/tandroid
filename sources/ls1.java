// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ls1 extends pf9 {
    public boolean b;
    public final /* synthetic */ hw1 d;
    public float a = 0.0f;
    public final int c = am.M(100.0f);

    public ls1(hw1 hw1Var) {
        this.d = hw1Var;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        hw1 hw1Var = this.d;
        if (i == 0) {
            td2 td2Var = hw1Var.E2;
            if (td2Var != null) {
                hw1Var.sc(td2Var, -1, hw1Var.F2, hw1Var.G2);
                hw1Var.E2 = null;
            }
            hw1Var.y3 = false;
            hw1Var.z3 = false;
            hw1Var.A3 = false;
            hw1Var.B3 = false;
            hw1Var.F7(true);
            hw1Var.G7(true);
            if (uma.o() == 0) {
                int i2 = hw1.Qd;
                ru7.e().k(ru7.m1, 512);
            }
            ru7.e().k(ru7.o1, new Object[0]);
            hw1Var.A0.setOverScrollMode(0);
            hw1Var.w9.U();
            hw1Var.Jd(false);
            hw1Var.Va = false;
            return;
        }
        xl5 xl5Var = hw1Var.N1;
        if (xl5Var != null && xl5Var.W) {
            xl5Var.f(true);
        }
        io ioVar = hw1Var.l3;
        if (ioVar != null && ioVar.getVisibility() == 0 && hw1Var.Y7()) {
            am.w1(hw1Var.getParentActivity().getCurrentFocus());
        }
        hw1Var.Za();
        if (i == 2) {
            hw1Var.R4 = true;
            hw1Var.A3 = true;
        } else if (i == 1) {
            hw1Var.E2 = null;
            hw1Var.R4 = true;
            hw1Var.y3 = true;
            hw1Var.z3 = true;
            hw1Var.B3 = true;
            hw1Var.A3 = true;
        }
        if (uma.o() == 0) {
            int i3 = hw1.Qd;
            ru7.e().k(ru7.l1, 512);
        }
        ru7.e().k(ru7.n1, new Object[0]);
        uf2 uf2Var = hw1Var.Ba;
        if (uf2Var == null || !uf2Var.d()) {
            return;
        }
        hw1Var.Ba.setHiddenByScroll(true);
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        hw1 hw1Var = this.d;
        hw1Var.A0.invalidate();
        this.b = i2 < 0;
        int K0 = hw1Var.C0.K0();
        if (((i2 != 0 && hw1Var.Va && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && hw1Var.b5 != 0) {
            if (!this.b || hw1Var.c5) {
                hw1Var.b5 = 0;
            } else if (!hw1Var.A0.W1 && K0 != -1) {
                int M0 = hw1Var.C0.M0();
                ca7 ca7Var = null;
                while (true) {
                    if (M0 < K0) {
                        z = false;
                        break;
                    }
                    View m = hw1Var.C0.m(M0);
                    if (m instanceof td2) {
                        ca7Var = ((td2) m).getMessageObject();
                    } else if (m instanceof mm1) {
                        ca7Var = ((mm1) m).getMessageObject();
                    }
                    if (ca7Var != null && hw1Var.b5 == ca7Var.f1()) {
                        z = true;
                        break;
                    }
                    M0--;
                }
                if (!z && ca7Var != null && ca7Var.f1() < hw1Var.b5) {
                    hw1Var.b5 = 0;
                }
            }
        }
        if (recyclerView.getScrollState() == 1) {
            hw1Var.c5 = false;
            if (!hw1Var.R4 && i2 != 0) {
                hw1Var.R4 = true;
            }
        }
        if (i2 != 0) {
            hw1Var.H7(true);
            if (hw1Var.y3 && !hw1Var.u3) {
                if (hw1Var.e8 != Integer.MAX_VALUE) {
                    hw1Var.eb();
                    hw1Var.Jd(false);
                }
                hw1Var.jc(true);
            }
        }
        if (hw1Var.S7() && i2 != 0 && hw1Var.z3 && !hw1Var.u3) {
            if (hw1Var.e8 != Integer.MAX_VALUE) {
                hw1Var.eb();
                hw1Var.Jd(false);
            }
            hw1Var.kc(true);
        }
        hw1Var.n5(true);
        if (K0 != -1) {
            hw1Var.D0.b();
            if (K0 != 0 || !hw1Var.W6[0]) {
                x27[] x27VarArr = hw1Var.y1.e;
                x27 x27Var = 1 < x27VarArr.length ? x27VarArr[1] : null;
                boolean z2 = x27Var != null && ((on0) x27Var.c).f;
                int i3 = this.c;
                if (i2 > 0) {
                    if (!z2) {
                        float f = this.a + i2;
                        this.a = f;
                        if (f > i3) {
                            this.a = 0.0f;
                            hw1Var.F9 = true;
                            hw1Var.gd();
                            hw1Var.z1 = true;
                        }
                    }
                } else if (hw1Var.z1 && z2) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        hw1Var.F9 = false;
                        hw1Var.gd();
                        this.a = 0.0f;
                    }
                }
            } else if (i2 >= 0) {
                hw1Var.F9 = false;
                hw1Var.gd();
            }
        }
        hw1Var.Q7();
        hw1Var.w9.F();
        ArrayList arrayList = hw1Var.ab.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((dy3) arrayList.get(i4)).c) {
                ((dy3) arrayList.get(i4)).b -= i2;
            }
        }
        oc9 oc9Var = oc9.B;
        if (oc9Var != null) {
            oc9Var.r -= i2;
            if (i2 != 0) {
                oc9Var.u = true;
            }
        }
        hw1Var.v5(false);
        xl5 xl5Var = hw1Var.M1;
        if (xl5Var != null) {
            if (xl5Var.W) {
                xl5Var.f(true);
            } else if (!hw1Var.Xc) {
                hw1Var.Wc = System.currentTimeMillis();
                byte b = 6;
                am.r(new jq1(hw1Var, b));
                am.g3(new jq1(hw1Var, b), 2000L);
            }
        }
        fu1 fu1Var = hw1Var.Q1;
        if (fu1Var != null && fu1Var.W) {
            fu1Var.f(true);
        }
        xl5 xl5Var2 = hw1Var.O1;
        if (xl5Var2 == null || !xl5Var2.W) {
            byte b2 = 7;
            am.r(new jq1(hw1Var, b2));
            am.g3(new jq1(hw1Var, b2), 2000L);
        } else {
            xl5Var2.f(true);
        }
        xl5 xl5Var3 = hw1Var.P1;
        if (xl5Var3 != null) {
            xl5Var3.f(true);
        }
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            ws1Var.L0();
        }
        r3b r3bVar = hw1Var.yd;
        if (r3bVar != null) {
            r3bVar.invalidate();
        }
        qw1 qw1Var = hw1Var.Sc;
        if (qw1Var == null || qw1Var.b <= 0) {
            return;
        }
        int childCount = qw1Var.a.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = qw1Var.a.getChildAt(i5);
            if (childAt instanceof td2 ? qw1Var.a(((td2) childAt).getMessageObject()) : childAt instanceof mm1 ? qw1Var.a(((mm1) childAt).getMessageObject()) : false) {
                return;
            }
        }
        qw1Var.b(0, 0L);
    }
}
