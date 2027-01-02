// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fr1 extends a95 {
    public boolean S;
    public final /* synthetic */ ku1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr1(ku1 ku1Var, boolean z) {
        super(z);
        this.T = ku1Var;
    }

    @Override // k89
    public final int F() {
        if (this.S) {
            return (int) this.T.Y9;
        }
        return 0;
    }

    @Override // k89
    public final int I() {
        return this.S ? (int) this.T.Y9 : E();
    }

    @Override // k89
    public final int J() {
        return this.S ? (int) ((this.n - this.T.Y9) - B()) : super.J();
    }

    @Override // h66
    public final int W0() {
        return (int) this.T.Y9;
    }

    @Override // z85, h66, k89
    public final void a0(bh2 bh2Var, w89 w89Var) {
        cr1 cr1Var;
        et1 et1Var;
        ku1 ku1Var = this.T;
        int i = ku1Var.Nb;
        if (i != 0 && ku1Var.Ob != Integer.MIN_VALUE && (cr1Var = ku1Var.E0) != null && (et1Var = ku1Var.H0) != null && !et1Var.R && !cr1Var.Z1) {
            n57 n57Var = (n57) ku1Var.L6[0].get(i);
            int indexOf = n57Var != null ? ku1Var.R6.indexOf(n57Var) : -1;
            if (indexOf >= 0) {
                int i2 = ku1Var.H0.N + indexOf;
                int paddingTop = ku1Var.Ob - ku1Var.E0.getPaddingTop();
                nb2 V6 = ku1Var.V6();
                if (V6 != null && yda.B0) {
                    ku1Var.kd(V6, indexOf);
                    paddingTop -= V6.getCompactMessageSpacing();
                }
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                g66 g66Var = this.B;
                if (g66Var != null) {
                    g66Var.a = -1;
                }
            }
        }
        boolean z = i21.a;
        try {
            super.a0(bh2Var, w89Var);
        } catch (Exception e) {
            xc4.g(e, true);
            pm.h3(new ko1(this, (byte) 8));
        }
    }

    @Override // h66
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.Y9);
        }
        super.h1(i, i2, z);
    }

    @Override // h66, k89
    public final int j(w89 w89Var) {
        this.S = true;
        int A0 = A0(w89Var);
        this.S = false;
        return A0;
    }

    @Override // z85, h66, k89
    public final int k(w89 w89Var) {
        this.S = true;
        int B0 = B0(w89Var);
        this.S = false;
        return B0;
    }

    @Override // z85, h66, k89
    public final int l(w89 w89Var) {
        this.S = true;
        int C0 = C0(w89Var);
        this.S = false;
        return C0;
    }

    @Override // z85, h66, k89
    public final int n0(int i, bh2 bh2Var, w89 w89Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        ku1 ku1Var = this.T;
        if (i < 0) {
            float f2 = ku1Var.wa;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                ku1Var.wa = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    ku1Var.wa = 0.0f;
                    ku1Var.E0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = ku1Var.E0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = ku1Var.E0.getChildAt(i4);
            float f4 = ku1Var.Y9;
            ku1Var.E0.getClass();
            if (RecyclerView.U(childAt) == (ku1Var.zb ? 0 : ku1Var.H0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, bh2Var, w89Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, bh2Var, w89Var);
        }
        if (!ku1Var.Nd.f) {
            SparseArray[] sparseArrayArr = ku1Var.t6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((lc2.T(ku1Var.e) && !ku1Var.e.megagroup) || (ku1Var.B4 && !hif.w(ku1Var.f))) && (i3 = ku1Var.k4) != 3 && i3 != 9 && i3 != 1 && ku1Var.E0.getScrollState() == 1)) {
                cr1 cr1Var = ku1Var.E0;
                if (!cr1Var.Z1 && !cr1Var.f2 && !ku1Var.m8()) {
                    if (ku1Var.wa == 0.0f && ku1Var.ya != null) {
                        ArrayList arrayList = ku1Var.jc;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = ku1Var.B4;
                            rc2 rc2Var = ku1Var.ya;
                            if (z3) {
                                rc2Var.g();
                            } else {
                                rc2Var.e();
                            }
                        } else {
                            ku1Var.ya.f((jlb) ku1Var.jc.get(0));
                        }
                    }
                    Animator animator = ku1Var.za;
                    if (animator != null) {
                        animator.removeAllListeners();
                        ku1Var.za.cancel();
                    }
                    float f5 = ku1Var.wa;
                    float M = pm.M(110.0f);
                    float f6 = ku1Var.wa;
                    if (f5 < M) {
                        float M2 = f6 / pm.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < pm.M(160.0f)) {
                            float M3 = (ku1Var.wa - pm.M(110.0f)) / pm.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    ku1Var.wa += f7;
                    int i5 = (int) f7;
                    w59 w59Var = w59.B;
                    if (w59Var != null) {
                        w59Var.r -= i5;
                        if (i5 != 0) {
                            w59Var.u = true;
                        }
                    }
                    ku1Var.E0.invalidate();
                }
            }
        }
        float f8 = ku1Var.wa;
        cr1 cr1Var2 = ku1Var.E0;
        if (f8 == 0.0f) {
            cr1Var2.setOverScrollMode(0);
        } else {
            cr1Var2.setOverScrollMode(2);
        }
        if (ku1Var.ya != null) {
            wn0 wn0Var = ku1Var.Ld;
            if (ku1Var.wa > 0.0f && ku1Var.E0.getScrollState() == 1) {
                z2 = true;
            }
            wn0Var.a(z2, true);
        }
        return i2;
    }

    @Override // k89
    public final void u0(RecyclerView recyclerView, w89 w89Var, int i) {
        this.T.bb = false;
        j66 j66Var = new j66(recyclerView.getContext(), 0);
        j66Var.a = i;
        v0(j66Var);
    }

    @Override // z85, h66, k89
    public final boolean x0() {
        return true;
    }

    @Override // a95
    public final boolean z1(int i) {
        int i2;
        n57 n57Var;
        i57 D7;
        byte b;
        ku1 ku1Var = this.T;
        et1 et1Var = ku1Var.H0;
        int i3 = et1Var.N;
        if (i >= i3 && i < et1Var.O && (i2 = i - i3) >= 0 && i2 < et1Var.G().size() && (D7 = ku1Var.D7((n57Var = (n57) ku1Var.H0.G().get(i2)))) != null) {
            ArrayList arrayList = D7.e;
            f57 e = D7.e(n57Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    f57 f57Var = (f57) arrayList.get(i4);
                    if (f57Var != e) {
                        byte b2 = f57Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && f57Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
