// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cs1 extends ed9 {
    public boolean b;
    public final /* synthetic */ bw1 d;
    public float a = 0.0f;
    public final int c = ol.M(100.0f);

    public cs1(bw1 bw1Var) {
        this.d = bw1Var;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        bw1 bw1Var = this.d;
        if (i == 0) {
            ld2 ld2Var = bw1Var.E2;
            if (ld2Var != null) {
                bw1Var.qc(ld2Var, -1, bw1Var.F2, bw1Var.G2);
                bw1Var.E2 = null;
            }
            bw1Var.y3 = false;
            bw1Var.z3 = false;
            bw1Var.A3 = false;
            bw1Var.B3 = false;
            bw1Var.E7(true);
            bw1Var.F7(true);
            if (lka.o() == 0) {
                int i2 = bw1.Ed;
                ds7.e().k(ds7.k1, 512);
            }
            ds7.e().k(ds7.m1, new Object[0]);
            bw1Var.A0.setOverScrollMode(0);
            bw1Var.w9.U();
            bw1Var.Gd(false);
            bw1Var.Ra = false;
            return;
        }
        ek5 ek5Var = bw1Var.N1;
        if (ek5Var != null && ek5Var.W) {
            ek5Var.f(true);
        }
        un unVar = bw1Var.l3;
        if (unVar != null && unVar.getVisibility() == 0 && bw1Var.X7()) {
            ol.u1(bw1Var.getParentActivity().getCurrentFocus());
        }
        bw1Var.Ya();
        if (i == 2) {
            bw1Var.R4 = true;
            bw1Var.A3 = true;
        } else if (i == 1) {
            bw1Var.E2 = null;
            bw1Var.R4 = true;
            bw1Var.y3 = true;
            bw1Var.z3 = true;
            bw1Var.B3 = true;
            bw1Var.A3 = true;
        }
        if (lka.o() == 0) {
            int i3 = bw1.Ed;
            ds7.e().k(ds7.j1, 512);
        }
        ds7.e().k(ds7.l1, new Object[0]);
        mf2 mf2Var = bw1Var.xa;
        if (mf2Var == null || !mf2Var.d()) {
            return;
        }
        bw1Var.xa.setHiddenByScroll(true);
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        bw1 bw1Var = this.d;
        bw1Var.A0.invalidate();
        this.b = i2 < 0;
        int K0 = bw1Var.C0.K0();
        if (((i2 != 0 && bw1Var.Ra && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && bw1Var.b5 != 0) {
            if (!this.b || bw1Var.c5) {
                bw1Var.b5 = 0;
            } else if (!bw1Var.A0.W1 && K0 != -1) {
                int M0 = bw1Var.C0.M0();
                s87 s87Var = null;
                while (true) {
                    if (M0 < K0) {
                        z = false;
                        break;
                    }
                    View m = bw1Var.C0.m(M0);
                    if (m instanceof ld2) {
                        s87Var = ((ld2) m).getMessageObject();
                    } else if (m instanceof em1) {
                        s87Var = ((em1) m).getMessageObject();
                    }
                    if (s87Var != null && bw1Var.b5 == s87Var.e1()) {
                        z = true;
                        break;
                    }
                    M0--;
                }
                if (!z && s87Var != null && s87Var.e1() < bw1Var.b5) {
                    bw1Var.b5 = 0;
                }
            }
        }
        if (recyclerView.getScrollState() == 1) {
            bw1Var.c5 = false;
            if (!bw1Var.R4 && i2 != 0) {
                bw1Var.R4 = true;
            }
        }
        if (i2 != 0) {
            bw1Var.m1.getClass();
            bw1Var.G7(true);
            if (bw1Var.y3 && !bw1Var.u3) {
                if (bw1Var.e8 != Integer.MAX_VALUE) {
                    bw1Var.db();
                    bw1Var.Gd(false);
                }
                bw1Var.hc(true);
            }
        }
        if (bw1Var.R7() && i2 != 0 && bw1Var.z3 && !bw1Var.u3) {
            if (bw1Var.e8 != Integer.MAX_VALUE) {
                bw1Var.db();
                bw1Var.Gd(false);
            }
            bw1Var.ic(true);
        }
        bw1Var.m5(true);
        if (K0 != -1) {
            bw1Var.D0.b();
            if (K0 != 0 || !bw1Var.W6[0]) {
                n17[] n17VarArr = bw1Var.y1.e;
                n17 n17Var = 1 < n17VarArr.length ? n17VarArr[1] : null;
                boolean z2 = n17Var != null && ((cn0) n17Var.c).f;
                int i3 = this.c;
                if (i2 > 0) {
                    if (!z2) {
                        float f = this.a + i2;
                        this.a = f;
                        if (f > i3) {
                            this.a = 0.0f;
                            bw1Var.F9 = true;
                            bw1Var.dd();
                            bw1Var.z1 = true;
                        }
                    }
                } else if (bw1Var.z1 && z2) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        bw1Var.F9 = false;
                        bw1Var.dd();
                        this.a = 0.0f;
                    }
                }
            } else if (i2 >= 0) {
                bw1Var.F9 = false;
                bw1Var.dd();
            }
        }
        bw1Var.P7();
        bw1Var.w9.F();
        ArrayList arrayList = bw1Var.Wa.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((vx3) arrayList.get(i4)).c) {
                ((vx3) arrayList.get(i4)).b -= i2;
            }
        }
        aa9 aa9Var = aa9.B;
        if (aa9Var != null) {
            aa9Var.r -= i2;
            if (i2 != 0) {
                aa9Var.u = true;
            }
        }
        bw1Var.u5(false);
        ek5 ek5Var = bw1Var.M1;
        if (ek5Var != null) {
            if (ek5Var.W) {
                ek5Var.f(true);
            } else if (!bw1Var.Oc) {
                bw1Var.Nc = System.currentTimeMillis();
                byte b = 5;
                ol.r(new aq1(bw1Var, b));
                ol.e3(new aq1(bw1Var, b), 2000L);
            }
        }
        zt1 zt1Var = bw1Var.Q1;
        if (zt1Var != null && zt1Var.W) {
            zt1Var.f(true);
        }
        ek5 ek5Var2 = bw1Var.O1;
        if (ek5Var2 == null || !ek5Var2.W) {
            byte b2 = 6;
            ol.r(new aq1(bw1Var, b2));
            ol.e3(new aq1(bw1Var, b2), 2000L);
        } else {
            ek5Var2.f(true);
        }
        ek5 ek5Var3 = bw1Var.P1;
        if (ek5Var3 != null) {
            ek5Var3.f(true);
        }
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null) {
            ns1Var.M0();
        }
        d1b d1bVar = bw1Var.pd;
        if (d1bVar != null) {
            d1bVar.invalidate();
        }
        kw1 kw1Var = bw1Var.Jc;
        if (kw1Var == null || kw1Var.b <= 0) {
            return;
        }
        int childCount = kw1Var.a.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = kw1Var.a.getChildAt(i5);
            if (childAt instanceof ld2 ? kw1Var.a(((ld2) childAt).getMessageObject()) : childAt instanceof em1 ? kw1Var.a(((em1) childAt).getMessageObject()) : false) {
                return;
            }
        }
        kw1Var.b(0, 0L);
    }
}
