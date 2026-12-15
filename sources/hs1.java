// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hs1 extends bc5 {
    public boolean S;
    public final /* synthetic */ gw1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs1(gw1 gw1Var, boolean z) {
        super(z);
        this.T = gw1Var;
    }

    @Override // bc5
    public final boolean A1(View view) {
        if (view instanceof yd2) {
            return !((yd2) view).getMessageObject().Q3();
        }
        return false;
    }

    @Override // pg9
    public final int F() {
        if (this.S) {
            return (int) this.T.R9;
        }
        return 0;
    }

    @Override // pg9
    public final int I() {
        return this.S ? (int) this.T.R9 : E();
    }

    @Override // pg9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.R9) - B()) : super.J();
    }

    @Override // nb6
    public final int W0() {
        return (int) this.T.R9;
    }

    @Override // ac5, nb6, pg9
    public final void a0(yj2 yj2Var, bh9 bh9Var) {
        es1 es1Var;
        pu1 pu1Var;
        gw1 gw1Var = this.T;
        int i = gw1Var.Gb;
        if (i != 0 && gw1Var.Hb != Integer.MIN_VALUE && (es1Var = gw1Var.A0) != null && (pu1Var = gw1Var.D0) != null && !pu1Var.O && !es1Var.W1) {
            ab7 ab7Var = (ab7) gw1Var.G6[0].get(i);
            int indexOf = ab7Var != null ? gw1Var.M6.indexOf(ab7Var) : -1;
            if (indexOf >= 0) {
                int i2 = gw1Var.D0.K + indexOf;
                int paddingTop = gw1Var.Hb - gw1Var.A0.getPaddingTop();
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                mb6 mb6Var = this.B;
                if (mb6Var != null) {
                    mb6Var.a = -1;
                }
            }
        }
        boolean z = o21.a;
        try {
            super.a0(yj2Var, bh9Var);
        } catch (Exception e) {
            bg4.g(e, true);
            bm.f3(new hp1(this, (byte) 7));
        }
    }

    @Override // nb6
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.R9);
        }
        super.h1(i, i2, z);
    }

    @Override // nb6, pg9
    public final int j(bh9 bh9Var) {
        this.S = true;
        int A0 = A0(bh9Var);
        this.S = false;
        return A0;
    }

    @Override // ac5, nb6, pg9
    public final int k(bh9 bh9Var) {
        this.S = true;
        int B0 = B0(bh9Var);
        this.S = false;
        return B0;
    }

    @Override // ac5, nb6, pg9
    public final int l(bh9 bh9Var) {
        this.S = true;
        int C0 = C0(bh9Var);
        this.S = false;
        return C0;
    }

    @Override // ac5, nb6, pg9
    public final int n0(int i, yj2 yj2Var, bh9 bh9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        gw1 gw1Var = this.T;
        if (i < 0) {
            float f2 = gw1Var.pa;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                gw1Var.pa = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    gw1Var.pa = 0.0f;
                    gw1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = gw1Var.A0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = gw1Var.A0.getChildAt(i4);
            float f4 = gw1Var.R9;
            gw1Var.A0.getClass();
            if (RecyclerView.T(childAt) == (gw1Var.sb ? 0 : gw1Var.D0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, yj2Var, bh9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, yj2Var, bh9Var);
        }
        if (!gw1Var.Ed.f) {
            SparseArray[] sparseArrayArr = gw1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((bf2.T(gw1Var.e) && !gw1Var.e.megagroup) || (gw1Var.x4 && !rlc.w(gw1Var.f))) && (i3 = gw1Var.g4) != 3 && i3 != 9 && i3 != 1 && gw1Var.A0.getScrollState() == 1)) {
                es1 es1Var = gw1Var.A0;
                if (!es1Var.W1 && !es1Var.c2 && !gw1Var.Y7()) {
                    if (gw1Var.pa == 0.0f && gw1Var.ra != null) {
                        ArrayList arrayList = gw1Var.cc;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = gw1Var.x4;
                            hf2 hf2Var = gw1Var.ra;
                            if (z3) {
                                hf2Var.g();
                            } else {
                                hf2Var.e();
                            }
                        } else {
                            gw1Var.ra.f((TLRPC.Chat) gw1Var.cc.get(0));
                        }
                    }
                    Animator animator = gw1Var.sa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        gw1Var.sa.cancel();
                    }
                    float f5 = gw1Var.pa;
                    float M = bm.M(110.0f);
                    float f6 = gw1Var.pa;
                    if (f5 < M) {
                        float M2 = f6 / bm.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < bm.M(160.0f)) {
                            float M3 = (gw1Var.pa - bm.M(110.0f)) / bm.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    gw1Var.pa += f7;
                    int i5 = (int) f7;
                    td9 td9Var = td9.B;
                    if (td9Var != null) {
                        td9Var.r -= i5;
                        if (i5 != 0) {
                            td9Var.u = true;
                        }
                    }
                    gw1Var.A0.invalidate();
                }
            }
        }
        float f8 = gw1Var.pa;
        es1 es1Var2 = gw1Var.A0;
        if (f8 == 0.0f) {
            es1Var2.setOverScrollMode(0);
        } else {
            es1Var2.setOverScrollMode(2);
        }
        if (gw1Var.ra != null) {
            on0 on0Var = gw1Var.Cd;
            if (gw1Var.pa > 0.0f && gw1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            on0Var.a(z2, true);
        }
        return i2;
    }

    @Override // pg9
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        this.T.Ua = false;
        pb6 pb6Var = new pb6(recyclerView.getContext(), 0);
        pb6Var.a = i;
        v0(pb6Var);
    }

    @Override // ac5, nb6, pg9
    public final boolean x0() {
        return true;
    }

    @Override // bc5
    public final boolean z1(int i) {
        int i2;
        ab7 ab7Var;
        va7 r7;
        byte b;
        gw1 gw1Var = this.T;
        pu1 pu1Var = gw1Var.D0;
        int i3 = pu1Var.K;
        if (i >= i3 && i < pu1Var.L && (i2 = i - i3) >= 0 && i2 < pu1Var.G().size() && (r7 = gw1Var.r7((ab7Var = (ab7) gw1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = r7.e;
            sa7 d = r7.d(ab7Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    sa7 sa7Var = (sa7) arrayList.get(i4);
                    if (sa7Var != d) {
                        byte b2 = sa7Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && sa7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
