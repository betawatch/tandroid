// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ks1 extends hb5 {
    public boolean S;
    public final /* synthetic */ kw1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks1(kw1 kw1Var, boolean z) {
        super(z);
        this.T = kw1Var;
    }

    @Override // hb5
    public final boolean A1(View view) {
        if (view instanceof vd2) {
            return !((vd2) view).getMessageObject().P3();
        }
        return false;
    }

    @Override // tf9
    public final int F() {
        if (this.S) {
            return (int) this.T.R9;
        }
        return 0;
    }

    @Override // tf9
    public final int I() {
        return this.S ? (int) this.T.R9 : E();
    }

    @Override // tf9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.R9) - B()) : super.J();
    }

    @Override // ra6
    public final int W0() {
        return (int) this.T.R9;
    }

    @Override // gb5, ra6, tf9
    public final void a0(mj2 mj2Var, fg9 fg9Var) {
        hs1 hs1Var;
        tu1 tu1Var;
        kw1 kw1Var = this.T;
        int i = kw1Var.Db;
        if (i != 0 && kw1Var.Eb != Integer.MIN_VALUE && (hs1Var = kw1Var.A0) != null && (tu1Var = kw1Var.D0) != null && !tu1Var.O && !hs1Var.W1) {
            pa7 pa7Var = (pa7) kw1Var.G6[0].get(i);
            int indexOf = pa7Var != null ? kw1Var.M6.indexOf(pa7Var) : -1;
            if (indexOf >= 0) {
                int i2 = kw1Var.D0.K + indexOf;
                int paddingTop = kw1Var.Eb - kw1Var.A0.getPaddingTop();
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                qa6 qa6Var = this.B;
                if (qa6Var != null) {
                    qa6Var.a = -1;
                }
            }
        }
        boolean z = o21.a;
        try {
            super.a0(mj2Var, fg9Var);
        } catch (Exception e) {
            mf4.g(e, true);
            bm.f3(new wj1(this, (byte) 9));
        }
    }

    @Override // ra6
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.R9);
        }
        super.h1(i, i2, z);
    }

    @Override // ra6, tf9
    public final int j(fg9 fg9Var) {
        this.S = true;
        int A0 = A0(fg9Var);
        this.S = false;
        return A0;
    }

    @Override // gb5, ra6, tf9
    public final int k(fg9 fg9Var) {
        this.S = true;
        int B0 = B0(fg9Var);
        this.S = false;
        return B0;
    }

    @Override // gb5, ra6, tf9
    public final int l(fg9 fg9Var) {
        this.S = true;
        int C0 = C0(fg9Var);
        this.S = false;
        return C0;
    }

    @Override // gb5, ra6, tf9
    public final int n0(int i, mj2 mj2Var, fg9 fg9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        kw1 kw1Var = this.T;
        if (i < 0) {
            float f2 = kw1Var.ma;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                kw1Var.ma = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    kw1Var.ma = 0.0f;
                    kw1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = kw1Var.A0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = kw1Var.A0.getChildAt(i4);
            float f4 = kw1Var.R9;
            kw1Var.A0.getClass();
            if (RecyclerView.S(childAt) == (kw1Var.pb ? 0 : kw1Var.D0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, mj2Var, fg9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, mj2Var, fg9Var);
        }
        if (!kw1Var.Bd.f) {
            SparseArray[] sparseArrayArr = kw1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((we2.T(kw1Var.e) && !kw1Var.e.megagroup) || (kw1Var.x4 && !bkc.w(kw1Var.f))) && (i3 = kw1Var.g4) != 3 && i3 != 9 && i3 != 1 && kw1Var.A0.getScrollState() == 1)) {
                hs1 hs1Var = kw1Var.A0;
                if (!hs1Var.W1 && !hs1Var.c2 && !kw1Var.b8()) {
                    if (kw1Var.ma == 0.0f && kw1Var.oa != null) {
                        ArrayList arrayList = kw1Var.Zb;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = kw1Var.x4;
                            ze2 ze2Var = kw1Var.oa;
                            if (z3) {
                                ze2Var.h();
                            } else {
                                ze2Var.f();
                            }
                        } else {
                            kw1Var.oa.g((TLRPC.Chat) kw1Var.Zb.get(0));
                        }
                    }
                    Animator animator = kw1Var.pa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        kw1Var.pa.cancel();
                    }
                    float f5 = kw1Var.ma;
                    float M = bm.M(110.0f);
                    float f6 = kw1Var.ma;
                    if (f5 < M) {
                        float M2 = f6 / bm.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < bm.M(160.0f)) {
                            float M3 = (kw1Var.ma - bm.M(110.0f)) / bm.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    kw1Var.ma += f7;
                    int i5 = (int) f7;
                    xc9 xc9Var = xc9.B;
                    if (xc9Var != null) {
                        xc9Var.r -= i5;
                        if (i5 != 0) {
                            xc9Var.u = true;
                        }
                    }
                    kw1Var.A0.invalidate();
                }
            }
        }
        float f8 = kw1Var.ma;
        hs1 hs1Var2 = kw1Var.A0;
        if (f8 == 0.0f) {
            hs1Var2.setOverScrollMode(0);
        } else {
            hs1Var2.setOverScrollMode(2);
        }
        if (kw1Var.oa != null) {
            nn0 nn0Var = kw1Var.zd;
            if (kw1Var.ma > 0.0f && kw1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            nn0Var.a(z2, true);
        }
        return i2;
    }

    @Override // tf9
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        this.T.Ra = false;
        ta6 ta6Var = new ta6(recyclerView.getContext(), 0);
        ta6Var.a = i;
        v0(ta6Var);
    }

    @Override // gb5, ra6, tf9
    public final boolean x0() {
        return true;
    }

    @Override // hb5
    public final boolean z1(int i) {
        int i2;
        pa7 pa7Var;
        ka7 u7;
        byte b;
        kw1 kw1Var = this.T;
        tu1 tu1Var = kw1Var.D0;
        int i3 = tu1Var.K;
        if (i >= i3 && i < tu1Var.L && (i2 = i - i3) >= 0 && i2 < tu1Var.G().size() && (u7 = kw1Var.u7((pa7Var = (pa7) kw1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = u7.e;
            ha7 d = u7.d(pa7Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ha7 ha7Var = (ha7) arrayList.get(i4);
                    if (ha7Var != d) {
                        byte b2 = ha7Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && ha7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
