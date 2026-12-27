// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rt1 extends qh5 {
    public boolean S;
    public final /* synthetic */ qx1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt1(qx1 qx1Var, boolean z) {
        super(z);
        this.T = qx1Var;
    }

    @Override // qh5
    public final boolean A1(View view) {
        if (view instanceof vf2) {
            return !((vf2) view).getMessageObject().a4();
        }
        return false;
    }

    @Override // bo9
    public final int F() {
        if (this.S) {
            return (int) this.T.Y9;
        }
        return 0;
    }

    @Override // bo9
    public final int I() {
        return this.S ? (int) this.T.Y9 : E();
    }

    @Override // bo9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.Y9) - B()) : super.J();
    }

    @Override // vh6
    public final int W0() {
        return (int) this.T.Y9;
    }

    @Override // ph5, vh6, bo9
    public final void a0(ul2 ul2Var, no9 no9Var) {
        ot1 ot1Var;
        yv1 yv1Var;
        qx1 qx1Var = this.T;
        int i = qx1Var.Nb;
        if (i != 0 && qx1Var.Ob != Integer.MIN_VALUE && (ot1Var = qx1Var.E0) != null && (yv1Var = qx1Var.H0) != null && !yv1Var.R && !ot1Var.Z1) {
            hh7 hh7Var = (hh7) qx1Var.L6[0].get(i);
            int indexOf = hh7Var != null ? qx1Var.R6.indexOf(hh7Var) : -1;
            if (indexOf >= 0) {
                int i2 = qx1Var.H0.N + indexOf;
                int paddingTop = qx1Var.Ob - qx1Var.E0.getPaddingTop();
                vf2 V6 = qx1Var.V6();
                if (V6 != null && pwa.B0) {
                    qx1Var.id(V6, indexOf);
                    paddingTop -= V6.getCompactMessageSpacing();
                }
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                uh6 uh6Var = this.B;
                if (uh6Var != null) {
                    uh6Var.a = -1;
                }
            }
        }
        boolean z = z31.a;
        try {
            super.a0(ul2Var, no9Var);
        } catch (Exception e) {
            lk4.g(e, true);
            an.h3(new sq1(this, (byte) 8));
        }
    }

    @Override // vh6
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.Y9);
        }
        super.h1(i, i2, z);
    }

    @Override // vh6, bo9
    public final int j(no9 no9Var) {
        this.S = true;
        int A0 = A0(no9Var);
        this.S = false;
        return A0;
    }

    @Override // ph5, vh6, bo9
    public final int k(no9 no9Var) {
        this.S = true;
        int B0 = B0(no9Var);
        this.S = false;
        return B0;
    }

    @Override // ph5, vh6, bo9
    public final int l(no9 no9Var) {
        this.S = true;
        int C0 = C0(no9Var);
        this.S = false;
        return C0;
    }

    @Override // ph5, vh6, bo9
    public final int n0(int i, ul2 ul2Var, no9 no9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        qx1 qx1Var = this.T;
        if (i < 0) {
            float f2 = qx1Var.wa;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                qx1Var.wa = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    qx1Var.wa = 0.0f;
                    qx1Var.E0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = qx1Var.E0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = qx1Var.E0.getChildAt(i4);
            float f4 = qx1Var.Y9;
            qx1Var.E0.getClass();
            if (RecyclerView.U(childAt) == (qx1Var.zb ? 0 : qx1Var.H0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, ul2Var, no9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, ul2Var, no9Var);
        }
        if (!qx1Var.Nd.f) {
            SparseArray[] sparseArrayArr = qx1Var.t6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((xg2.T(qx1Var.e) && !qx1Var.e.megagroup) || (qx1Var.B4 && !nee.w(qx1Var.f))) && (i3 = qx1Var.k4) != 3 && i3 != 9 && i3 != 1 && qx1Var.E0.getScrollState() == 1)) {
                ot1 ot1Var = qx1Var.E0;
                if (!ot1Var.Z1 && !ot1Var.f2 && !qx1Var.m8()) {
                    if (qx1Var.wa == 0.0f && qx1Var.ya != null) {
                        ArrayList arrayList = qx1Var.jc;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = qx1Var.B4;
                            dh2 dh2Var = qx1Var.ya;
                            if (z3) {
                                dh2Var.g();
                            } else {
                                dh2Var.e();
                            }
                        } else {
                            qx1Var.ya.f((TLRPC.Chat) qx1Var.jc.get(0));
                        }
                    }
                    Animator animator = qx1Var.za;
                    if (animator != null) {
                        animator.removeAllListeners();
                        qx1Var.za.cancel();
                    }
                    float f5 = qx1Var.wa;
                    float M = an.M(110.0f);
                    float f6 = qx1Var.wa;
                    if (f5 < M) {
                        float M2 = f6 / an.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < an.M(160.0f)) {
                            float M3 = (qx1Var.wa - an.M(110.0f)) / an.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    qx1Var.wa += f7;
                    int i5 = (int) f7;
                    gl9 gl9Var = gl9.B;
                    if (gl9Var != null) {
                        gl9Var.r -= i5;
                        if (i5 != 0) {
                            gl9Var.u = true;
                        }
                    }
                    qx1Var.E0.invalidate();
                }
            }
        }
        float f8 = qx1Var.wa;
        ot1 ot1Var2 = qx1Var.E0;
        if (f8 == 0.0f) {
            ot1Var2.setOverScrollMode(0);
        } else {
            ot1Var2.setOverScrollMode(2);
        }
        if (qx1Var.ya != null) {
            bp0 bp0Var = qx1Var.Ld;
            if (qx1Var.wa > 0.0f && qx1Var.E0.getScrollState() == 1) {
                z2 = true;
            }
            bp0Var.a(z2, true);
        }
        return i2;
    }

    @Override // bo9
    public final void u0(RecyclerView recyclerView, no9 no9Var, int i) {
        this.T.bb = false;
        xh6 xh6Var = new xh6(recyclerView.getContext(), 0);
        xh6Var.a = i;
        v0(xh6Var);
    }

    @Override // ph5, vh6, bo9
    public final boolean x0() {
        return true;
    }

    @Override // qh5
    public final boolean z1(int i) {
        int i2;
        hh7 hh7Var;
        ch7 D7;
        byte b;
        qx1 qx1Var = this.T;
        yv1 yv1Var = qx1Var.H0;
        int i3 = yv1Var.N;
        if (i >= i3 && i < yv1Var.O && (i2 = i - i3) >= 0 && i2 < yv1Var.G().size() && (D7 = qx1Var.D7((hh7Var = (hh7) qx1Var.H0.G().get(i2)))) != null) {
            ArrayList arrayList = D7.e;
            zg7 e = D7.e(hh7Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    zg7 zg7Var = (zg7) arrayList.get(i4);
                    if (zg7Var != e) {
                        byte b2 = zg7Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && zg7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
