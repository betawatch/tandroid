// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class br1 extends s65 {
    public boolean S;
    public final /* synthetic */ cv1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br1(cv1 cv1Var, boolean z) {
        super(z);
        this.T = cv1Var;
    }

    @Override // s65
    public final boolean A1(View view) {
        if (view instanceof ec2) {
            return !((ec2) view).getMessageObject().O3();
        }
        return false;
    }

    @Override // y99
    public final int F() {
        if (this.S) {
            return (int) this.T.Q9;
        }
        return 0;
    }

    @Override // y99
    public final int I() {
        return this.S ? (int) this.T.Q9 : E();
    }

    @Override // y99
    public final int J() {
        return this.S ? (int) ((this.n - this.T.Q9) - B()) : super.J();
    }

    @Override // a66
    public final int W0() {
        return (int) this.T.Q9;
    }

    @Override // r65, a66, y99
    public final void a0(wh2 wh2Var, ka9 ka9Var) {
        yq1 yq1Var;
        lt1 lt1Var;
        cv1 cv1Var = this.T;
        int i = cv1Var.xb;
        if (i != 0 && cv1Var.yb != Integer.MIN_VALUE && (yq1Var = cv1Var.A0) != null && (lt1Var = cv1Var.D0) != null && !lt1Var.O && !yq1Var.W1) {
            y57 y57Var = (y57) cv1Var.G6[0].get(i);
            int indexOf = y57Var != null ? cv1Var.M6.indexOf(y57Var) : -1;
            if (indexOf >= 0) {
                int i2 = cv1Var.D0.K + indexOf;
                int paddingTop = cv1Var.yb - cv1Var.A0.getPaddingTop();
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                z56 z56Var = this.B;
                if (z56Var != null) {
                    z56Var.a = -1;
                }
            }
        }
        boolean z = g11.a;
        try {
            super.a0(wh2Var, ka9Var);
        } catch (Exception e) {
            yc4.g(e, true);
            gl.d3(new io1(this, (byte) 5));
        }
    }

    @Override // a66
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.Q9);
        }
        super.h1(i, i2, z);
    }

    @Override // a66, y99
    public final int j(ka9 ka9Var) {
        this.S = true;
        int A0 = A0(ka9Var);
        this.S = false;
        return A0;
    }

    @Override // r65, a66, y99
    public final int k(ka9 ka9Var) {
        this.S = true;
        int B0 = B0(ka9Var);
        this.S = false;
        return B0;
    }

    @Override // r65, a66, y99
    public final int l(ka9 ka9Var) {
        this.S = true;
        int C0 = C0(ka9Var);
        this.S = false;
        return C0;
    }

    @Override // r65, a66, y99
    public final int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        cv1 cv1Var = this.T;
        if (i < 0) {
            float f2 = cv1Var.la;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                cv1Var.la = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    cv1Var.la = 0.0f;
                    cv1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = cv1Var.A0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = cv1Var.A0.getChildAt(i4);
            float f4 = cv1Var.Q9;
            cv1Var.A0.getClass();
            if (RecyclerView.S(childAt) == (cv1Var.ob ? 0 : cv1Var.D0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, wh2Var, ka9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, wh2Var, ka9Var);
        }
        if (!cv1Var.td.f) {
            SparseArray[] sparseArrayArr = cv1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((fd2.T(cv1Var.e) && !cv1Var.e.megagroup) || (cv1Var.x4 && !cec.w(cv1Var.f))) && (i3 = cv1Var.g4) != 3 && i3 != 9 && i3 != 1 && cv1Var.A0.getScrollState() == 1)) {
                yq1 yq1Var = cv1Var.A0;
                if (!yq1Var.W1 && !yq1Var.c2 && !cv1Var.b8()) {
                    if (cv1Var.la == 0.0f && cv1Var.na != null) {
                        ArrayList arrayList = cv1Var.Rb;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = cv1Var.x4;
                            id2 id2Var = cv1Var.na;
                            if (z3) {
                                id2Var.h();
                            } else {
                                id2Var.f();
                            }
                        } else {
                            cv1Var.na.g((TLRPC.Chat) cv1Var.Rb.get(0));
                        }
                    }
                    Animator animator = cv1Var.oa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        cv1Var.oa.cancel();
                    }
                    float f5 = cv1Var.la;
                    float M = gl.M(110.0f);
                    float f6 = cv1Var.la;
                    if (f5 < M) {
                        float M2 = f6 / gl.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < gl.M(160.0f)) {
                            float M3 = (cv1Var.la - gl.M(110.0f)) / gl.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    cv1Var.la += f7;
                    int i5 = (int) f7;
                    a79 a79Var = a79.B;
                    if (a79Var != null) {
                        a79Var.r -= i5;
                        if (i5 != 0) {
                            a79Var.u = true;
                        }
                    }
                    cv1Var.A0.invalidate();
                }
            }
        }
        float f8 = cv1Var.la;
        yq1 yq1Var2 = cv1Var.A0;
        if (f8 == 0.0f) {
            yq1Var2.setOverScrollMode(0);
        } else {
            yq1Var2.setOverScrollMode(2);
        }
        if (cv1Var.na != null) {
            fm0 fm0Var = cv1Var.rd;
            if (cv1Var.la > 0.0f && cv1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            fm0Var.a(z2, true);
        }
        return i2;
    }

    @Override // y99
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        this.T.Qa = false;
        c66 c66Var = new c66(recyclerView.getContext(), 0);
        c66Var.a = i;
        v0(c66Var);
    }

    @Override // r65, a66, y99
    public final boolean x0() {
        return true;
    }

    @Override // s65
    public final boolean z1(int i) {
        int i2;
        y57 y57Var;
        t57 u7;
        byte b;
        cv1 cv1Var = this.T;
        lt1 lt1Var = cv1Var.D0;
        int i3 = lt1Var.K;
        if (i >= i3 && i < lt1Var.L && (i2 = i - i3) >= 0 && i2 < lt1Var.G().size() && (u7 = cv1Var.u7((y57Var = (y57) cv1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = u7.e;
            q57 d = u7.d(y57Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    q57 q57Var = (q57) arrayList.get(i4);
                    if (q57Var != d) {
                        byte b2 = q57Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && q57Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
