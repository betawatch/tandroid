// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mr1 extends wa5 {
    public boolean S;
    public final /* synthetic */ wu1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr1(wu1 wu1Var, boolean z) {
        super(z);
        this.T = wu1Var;
    }

    @Override // cc9
    public final int F() {
        if (this.S) {
            return (int) this.T.Y9;
        }
        return 0;
    }

    @Override // cc9
    public final int I() {
        return this.S ? (int) this.T.Y9 : E();
    }

    @Override // cc9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.Y9) - B()) : super.J();
    }

    @Override // l86
    public final int W0() {
        return (int) this.T.Y9;
    }

    @Override // va5, l86, cc9
    public final void a0(xh2 xh2Var, oc9 oc9Var) {
        jr1 jr1Var;
        nt1 nt1Var;
        wu1 wu1Var = this.T;
        int i = wu1Var.Nb;
        if (i != 0 && wu1Var.Ob != Integer.MIN_VALUE && (jr1Var = wu1Var.E0) != null && (nt1Var = wu1Var.H0) != null && !nt1Var.R && !jr1Var.Z1) {
            z77 z77Var = (z77) wu1Var.L6[0].get(i);
            int indexOf = z77Var != null ? wu1Var.R6.indexOf(z77Var) : -1;
            if (indexOf >= 0) {
                int i2 = wu1Var.H0.N + indexOf;
                int paddingTop = wu1Var.Ob - wu1Var.E0.getPaddingTop();
                hc2 V6 = wu1Var.V6();
                if (V6 != null && oia.B0) {
                    wu1Var.kd(V6, indexOf);
                    paddingTop -= V6.getCompactMessageSpacing();
                }
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                k86 k86Var = this.B;
                if (k86Var != null) {
                    k86Var.a = -1;
                }
            }
        }
        boolean z = n21.a;
        try {
            super.a0(xh2Var, oc9Var);
        } catch (Exception e) {
            qe4.g(e, true);
            pm.h3(new ro1(this, (byte) 8));
        }
    }

    @Override // l86
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.Y9);
        }
        super.h1(i, i2, z);
    }

    @Override // l86, cc9
    public final int j(oc9 oc9Var) {
        this.S = true;
        int A0 = A0(oc9Var);
        this.S = false;
        return A0;
    }

    @Override // va5, l86, cc9
    public final int k(oc9 oc9Var) {
        this.S = true;
        int B0 = B0(oc9Var);
        this.S = false;
        return B0;
    }

    @Override // va5, l86, cc9
    public final int l(oc9 oc9Var) {
        this.S = true;
        int C0 = C0(oc9Var);
        this.S = false;
        return C0;
    }

    @Override // va5, l86, cc9
    public final int n0(int i, xh2 xh2Var, oc9 oc9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        wu1 wu1Var = this.T;
        if (i < 0) {
            float f2 = wu1Var.wa;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                wu1Var.wa = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    wu1Var.wa = 0.0f;
                    wu1Var.E0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = wu1Var.E0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = wu1Var.E0.getChildAt(i4);
            float f4 = wu1Var.Y9;
            wu1Var.E0.getClass();
            if (RecyclerView.U(childAt) == (wu1Var.zb ? 0 : wu1Var.H0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, xh2Var, oc9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, xh2Var, oc9Var);
        }
        if (!wu1Var.Nd.f) {
            SparseArray[] sparseArrayArr = wu1Var.t6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((gd2.T(wu1Var.e) && !wu1Var.e.megagroup) || (wu1Var.B4 && !iif.w(wu1Var.f))) && (i3 = wu1Var.k4) != 3 && i3 != 9 && i3 != 1 && wu1Var.E0.getScrollState() == 1)) {
                jr1 jr1Var = wu1Var.E0;
                if (!jr1Var.Z1 && !jr1Var.f2 && !wu1Var.m8()) {
                    if (wu1Var.wa == 0.0f && wu1Var.ya != null) {
                        ArrayList arrayList = wu1Var.jc;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = wu1Var.B4;
                            md2 md2Var = wu1Var.ya;
                            if (z3) {
                                md2Var.g();
                            } else {
                                md2Var.e();
                            }
                        } else {
                            wu1Var.ya.f((iqb) wu1Var.jc.get(0));
                        }
                    }
                    Animator animator = wu1Var.za;
                    if (animator != null) {
                        animator.removeAllListeners();
                        wu1Var.za.cancel();
                    }
                    float f5 = wu1Var.wa;
                    float M = pm.M(110.0f);
                    float f6 = wu1Var.wa;
                    if (f5 < M) {
                        float M2 = f6 / pm.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < pm.M(160.0f)) {
                            float M3 = (wu1Var.wa - pm.M(110.0f)) / pm.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    wu1Var.wa += f7;
                    int i5 = (int) f7;
                    l99 l99Var = l99.B;
                    if (l99Var != null) {
                        l99Var.r -= i5;
                        if (i5 != 0) {
                            l99Var.u = true;
                        }
                    }
                    wu1Var.E0.invalidate();
                }
            }
        }
        float f8 = wu1Var.wa;
        jr1 jr1Var2 = wu1Var.E0;
        if (f8 == 0.0f) {
            jr1Var2.setOverScrollMode(0);
        } else {
            jr1Var2.setOverScrollMode(2);
        }
        if (wu1Var.ya != null) {
            zn0 zn0Var = wu1Var.Ld;
            if (wu1Var.wa > 0.0f && wu1Var.E0.getScrollState() == 1) {
                z2 = true;
            }
            zn0Var.a(z2, true);
        }
        return i2;
    }

    @Override // cc9
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        this.T.bb = false;
        n86 n86Var = new n86(recyclerView.getContext(), 0);
        n86Var.a = i;
        v0(n86Var);
    }

    @Override // va5, l86, cc9
    public final boolean x0() {
        return true;
    }

    @Override // wa5
    public final boolean z1(int i) {
        int i2;
        z77 z77Var;
        u77 D7;
        byte b;
        wu1 wu1Var = this.T;
        nt1 nt1Var = wu1Var.H0;
        int i3 = nt1Var.N;
        if (i >= i3 && i < nt1Var.O && (i2 = i - i3) >= 0 && i2 < nt1Var.G().size() && (D7 = wu1Var.D7((z77Var = (z77) wu1Var.H0.G().get(i2)))) != null) {
            ArrayList arrayList = D7.e;
            r77 e = D7.e(z77Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    r77 r77Var = (r77) arrayList.get(i4);
                    if (r77Var != e) {
                        byte b2 = r77Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && r77Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
