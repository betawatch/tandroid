// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class st1 extends sh5 {
    public boolean S;
    public final /* synthetic */ rx1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st1(rx1 rx1Var, boolean z) {
        super(z);
        this.T = rx1Var;
    }

    @Override // sh5
    public final boolean A1(View view) {
        if (view instanceof wf2) {
            return !((wf2) view).getMessageObject().a4();
        }
        return false;
    }

    @Override // ap9
    public final int F() {
        if (this.S) {
            return (int) this.T.Y9;
        }
        return 0;
    }

    @Override // ap9
    public final int I() {
        return this.S ? (int) this.T.Y9 : E();
    }

    @Override // ap9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.Y9) - B()) : super.J();
    }

    @Override // xh6
    public final int W0() {
        return (int) this.T.Y9;
    }

    @Override // rh5, xh6, ap9
    public final void a0(vl2 vl2Var, mp9 mp9Var) {
        pt1 pt1Var;
        zv1 zv1Var;
        rx1 rx1Var = this.T;
        int i = rx1Var.Nb;
        if (i != 0 && rx1Var.Ob != Integer.MIN_VALUE && (pt1Var = rx1Var.E0) != null && (zv1Var = rx1Var.H0) != null && !zv1Var.R && !pt1Var.Z1) {
            vh7 vh7Var = (vh7) rx1Var.L6[0].get(i);
            int indexOf = vh7Var != null ? rx1Var.R6.indexOf(vh7Var) : -1;
            if (indexOf >= 0) {
                int i2 = rx1Var.H0.N + indexOf;
                int paddingTop = rx1Var.Ob - rx1Var.E0.getPaddingTop();
                wf2 V6 = rx1Var.V6();
                if (V6 != null && pxa.B0) {
                    rx1Var.id(V6, indexOf);
                    paddingTop -= V6.getCompactMessageSpacing();
                }
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                wh6 wh6Var = this.B;
                if (wh6Var != null) {
                    wh6Var.a = -1;
                }
            }
        }
        boolean z = a41.a;
        try {
            super.a0(vl2Var, mp9Var);
        } catch (Exception e) {
            mk4.g(e, true);
            an.h3(new tq1(this, (byte) 8));
        }
    }

    @Override // xh6
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.Y9);
        }
        super.h1(i, i2, z);
    }

    @Override // xh6, ap9
    public final int j(mp9 mp9Var) {
        this.S = true;
        int A0 = A0(mp9Var);
        this.S = false;
        return A0;
    }

    @Override // rh5, xh6, ap9
    public final int k(mp9 mp9Var) {
        this.S = true;
        int B0 = B0(mp9Var);
        this.S = false;
        return B0;
    }

    @Override // rh5, xh6, ap9
    public final int l(mp9 mp9Var) {
        this.S = true;
        int C0 = C0(mp9Var);
        this.S = false;
        return C0;
    }

    @Override // rh5, xh6, ap9
    public final int n0(int i, vl2 vl2Var, mp9 mp9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        rx1 rx1Var = this.T;
        if (i < 0) {
            float f2 = rx1Var.wa;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                rx1Var.wa = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    rx1Var.wa = 0.0f;
                    rx1Var.E0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = rx1Var.E0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = rx1Var.E0.getChildAt(i4);
            float f4 = rx1Var.Y9;
            rx1Var.E0.getClass();
            if (RecyclerView.U(childAt) == (rx1Var.zb ? 0 : rx1Var.H0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, vl2Var, mp9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, vl2Var, mp9Var);
        }
        if (!rx1Var.Nd.f) {
            SparseArray[] sparseArrayArr = rx1Var.t6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((yg2.T(rx1Var.e) && !rx1Var.e.megagroup) || (rx1Var.B4 && !zfe.w(rx1Var.f))) && (i3 = rx1Var.k4) != 3 && i3 != 9 && i3 != 1 && rx1Var.E0.getScrollState() == 1)) {
                pt1 pt1Var = rx1Var.E0;
                if (!pt1Var.Z1 && !pt1Var.f2 && !rx1Var.m8()) {
                    if (rx1Var.wa == 0.0f && rx1Var.ya != null) {
                        ArrayList arrayList = rx1Var.jc;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = rx1Var.B4;
                            eh2 eh2Var = rx1Var.ya;
                            if (z3) {
                                eh2Var.g();
                            } else {
                                eh2Var.e();
                            }
                        } else {
                            rx1Var.ya.f((TLRPC.Chat) rx1Var.jc.get(0));
                        }
                    }
                    Animator animator = rx1Var.za;
                    if (animator != null) {
                        animator.removeAllListeners();
                        rx1Var.za.cancel();
                    }
                    float f5 = rx1Var.wa;
                    float M = an.M(110.0f);
                    float f6 = rx1Var.wa;
                    if (f5 < M) {
                        float M2 = f6 / an.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < an.M(160.0f)) {
                            float M3 = (rx1Var.wa - an.M(110.0f)) / an.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    rx1Var.wa += f7;
                    int i5 = (int) f7;
                    fm9 fm9Var = fm9.B;
                    if (fm9Var != null) {
                        fm9Var.r -= i5;
                        if (i5 != 0) {
                            fm9Var.u = true;
                        }
                    }
                    rx1Var.E0.invalidate();
                }
            }
        }
        float f8 = rx1Var.wa;
        pt1 pt1Var2 = rx1Var.E0;
        if (f8 == 0.0f) {
            pt1Var2.setOverScrollMode(0);
        } else {
            pt1Var2.setOverScrollMode(2);
        }
        if (rx1Var.ya != null) {
            bp0 bp0Var = rx1Var.Ld;
            if (rx1Var.wa > 0.0f && rx1Var.E0.getScrollState() == 1) {
                z2 = true;
            }
            bp0Var.a(z2, true);
        }
        return i2;
    }

    @Override // ap9
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        this.T.bb = false;
        zh6 zh6Var = new zh6(recyclerView.getContext(), 0);
        zh6Var.a = i;
        v0(zh6Var);
    }

    @Override // rh5, xh6, ap9
    public final boolean x0() {
        return true;
    }

    @Override // sh5
    public final boolean z1(int i) {
        int i2;
        vh7 vh7Var;
        qh7 D7;
        byte b;
        rx1 rx1Var = this.T;
        zv1 zv1Var = rx1Var.H0;
        int i3 = zv1Var.N;
        if (i >= i3 && i < zv1Var.O && (i2 = i - i3) >= 0 && i2 < zv1Var.G().size() && (D7 = rx1Var.D7((vh7Var = (vh7) rx1Var.H0.G().get(i2)))) != null) {
            ArrayList arrayList = D7.e;
            nh7 e = D7.e(vh7Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    nh7 nh7Var = (nh7) arrayList.get(i4);
                    if (nh7Var != e) {
                        byte b2 = nh7Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && nh7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
