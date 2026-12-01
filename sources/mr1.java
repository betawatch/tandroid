// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mr1 extends t85 {
    public boolean S;
    public final /* synthetic */ ov1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr1(ov1 ov1Var, boolean z) {
        super(z);
        this.T = ov1Var;
    }

    @Override // t85
    public final boolean A1(View view) {
        if (view instanceof yc2) {
            return !((yc2) view).getMessageObject().O3();
        }
        return false;
    }

    @Override // jc9
    public final int F() {
        if (this.S) {
            return (int) this.T.R9;
        }
        return 0;
    }

    @Override // jc9
    public final int I() {
        return this.S ? (int) this.T.R9 : E();
    }

    @Override // jc9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.R9) - B()) : super.J();
    }

    @Override // b86
    public final int W0() {
        return (int) this.T.R9;
    }

    @Override // s85, b86, jc9
    public final void a0(qi2 qi2Var, vc9 vc9Var) {
        jr1 jr1Var;
        xt1 xt1Var;
        ov1 ov1Var = this.T;
        int i = ov1Var.yb;
        if (i != 0 && ov1Var.zb != Integer.MIN_VALUE && (jr1Var = ov1Var.A0) != null && (xt1Var = ov1Var.D0) != null && !xt1Var.O && !jr1Var.W1) {
            a87 a87Var = (a87) ov1Var.G6[0].get(i);
            int indexOf = a87Var != null ? ov1Var.M6.indexOf(a87Var) : -1;
            if (indexOf >= 0) {
                int i2 = ov1Var.D0.K + indexOf;
                int paddingTop = ov1Var.zb - ov1Var.A0.getPaddingTop();
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                a86 a86Var = this.B;
                if (a86Var != null) {
                    a86Var.a = -1;
                }
            }
        }
        boolean z = r11.a;
        try {
            super.a0(qi2Var, vc9Var);
        } catch (Exception e) {
            ae4.g(e, true);
            gl.d3(new no1(this, (byte) 7));
        }
    }

    @Override // b86
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.R9);
        }
        super.h1(i, i2, z);
    }

    @Override // b86, jc9
    public final int j(vc9 vc9Var) {
        this.S = true;
        int A0 = A0(vc9Var);
        this.S = false;
        return A0;
    }

    @Override // s85, b86, jc9
    public final int k(vc9 vc9Var) {
        this.S = true;
        int B0 = B0(vc9Var);
        this.S = false;
        return B0;
    }

    @Override // s85, b86, jc9
    public final int l(vc9 vc9Var) {
        this.S = true;
        int C0 = C0(vc9Var);
        this.S = false;
        return C0;
    }

    @Override // s85, b86, jc9
    public final int n0(int i, qi2 qi2Var, vc9 vc9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        ov1 ov1Var = this.T;
        if (i < 0) {
            float f2 = ov1Var.ma;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                ov1Var.ma = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    ov1Var.ma = 0.0f;
                    ov1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = ov1Var.A0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = ov1Var.A0.getChildAt(i4);
            float f4 = ov1Var.R9;
            ov1Var.A0.getClass();
            if (RecyclerView.S(childAt) == (ov1Var.pb ? 0 : ov1Var.D0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, qi2Var, vc9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, qi2Var, vc9Var);
        }
        if (!ov1Var.wd.f) {
            SparseArray[] sparseArrayArr = ov1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((ae2.T(ov1Var.e) && !ov1Var.e.megagroup) || (ov1Var.x4 && !ogc.w(ov1Var.f))) && (i3 = ov1Var.g4) != 3 && i3 != 9 && i3 != 1 && ov1Var.A0.getScrollState() == 1)) {
                jr1 jr1Var = ov1Var.A0;
                if (!jr1Var.W1 && !jr1Var.c2 && !ov1Var.a8()) {
                    if (ov1Var.ma == 0.0f && ov1Var.oa != null) {
                        ArrayList arrayList = ov1Var.Ub;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = ov1Var.x4;
                            de2 de2Var = ov1Var.oa;
                            if (z3) {
                                de2Var.h();
                            } else {
                                de2Var.f();
                            }
                        } else {
                            ov1Var.oa.g((TLRPC.Chat) ov1Var.Ub.get(0));
                        }
                    }
                    Animator animator = ov1Var.pa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        ov1Var.pa.cancel();
                    }
                    float f5 = ov1Var.ma;
                    float M = gl.M(110.0f);
                    float f6 = ov1Var.ma;
                    if (f5 < M) {
                        float M2 = f6 / gl.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < gl.M(160.0f)) {
                            float M3 = (ov1Var.ma - gl.M(110.0f)) / gl.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    ov1Var.ma += f7;
                    int i5 = (int) f7;
                    i99 i99Var = i99.B;
                    if (i99Var != null) {
                        i99Var.r -= i5;
                        if (i5 != 0) {
                            i99Var.u = true;
                        }
                    }
                    ov1Var.A0.invalidate();
                }
            }
        }
        float f8 = ov1Var.ma;
        jr1 jr1Var2 = ov1Var.A0;
        if (f8 == 0.0f) {
            jr1Var2.setOverScrollMode(0);
        } else {
            jr1Var2.setOverScrollMode(2);
        }
        if (ov1Var.oa != null) {
            qm0 qm0Var = ov1Var.ud;
            if (ov1Var.ma > 0.0f && ov1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            qm0Var.a(z2, true);
        }
        return i2;
    }

    @Override // jc9
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        this.T.Ra = false;
        d86 d86Var = new d86(recyclerView.getContext(), 0);
        d86Var.a = i;
        v0(d86Var);
    }

    @Override // s85, b86, jc9
    public final boolean x0() {
        return true;
    }

    @Override // t85
    public final boolean z1(int i) {
        int i2;
        a87 a87Var;
        v77 t7;
        byte b;
        ov1 ov1Var = this.T;
        xt1 xt1Var = ov1Var.D0;
        int i3 = xt1Var.K;
        if (i >= i3 && i < xt1Var.L && (i2 = i - i3) >= 0 && i2 < xt1Var.G().size() && (t7 = ov1Var.t7((a87Var = (a87) ov1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = t7.e;
            s77 d = t7.d(a87Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    s77 s77Var = (s77) arrayList.get(i4);
                    if (s77Var != d) {
                        byte b2 = s77Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && s77Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
