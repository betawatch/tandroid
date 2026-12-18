// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class at1 extends ug5 {
    public boolean S;
    public final /* synthetic */ zw1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(zw1 zw1Var, boolean z) {
        super(z);
        this.T = zw1Var;
    }

    @Override // ug5
    public final boolean A1(View view) {
        if (view instanceof bf2) {
            return !((bf2) view).getMessageObject().T3();
        }
        return false;
    }

    @Override // nn9
    public final int F() {
        if (this.S) {
            return (int) this.T.V9;
        }
        return 0;
    }

    @Override // nn9
    public final int I() {
        return this.S ? (int) this.T.V9 : E();
    }

    @Override // nn9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.V9) - B()) : super.J();
    }

    @Override // ug6
    public final int W0() {
        return (int) this.T.V9;
    }

    @Override // tg5, ug6, nn9
    public final void a0(bl2 bl2Var, zn9 zn9Var) {
        xs1 xs1Var;
        iv1 iv1Var;
        zw1 zw1Var = this.T;
        int i = zw1Var.Kb;
        if (i != 0 && zw1Var.Lb != Integer.MIN_VALUE && (xs1Var = zw1Var.D0) != null && (iv1Var = zw1Var.G0) != null && !iv1Var.R && !xs1Var.Z1) {
            ug7 ug7Var = (ug7) zw1Var.J6[0].get(i);
            int indexOf = ug7Var != null ? zw1Var.P6.indexOf(ug7Var) : -1;
            if (indexOf >= 0) {
                int i2 = zw1Var.G0.N + indexOf;
                int paddingTop = zw1Var.Lb - zw1Var.D0.getPaddingTop();
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                tg6 tg6Var = this.B;
                if (tg6Var != null) {
                    tg6Var.a = -1;
                }
            }
        }
        boolean z = g31.a;
        try {
            super.a0(bl2Var, zn9Var);
        } catch (Exception e) {
            pj4.g(e, true);
            cm.f3(new fq1(this, (byte) 6));
        }
    }

    @Override // ug6
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.V9);
        }
        super.h1(i, i2, z);
    }

    @Override // ug6, nn9
    public final int j(zn9 zn9Var) {
        this.S = true;
        int A0 = A0(zn9Var);
        this.S = false;
        return A0;
    }

    @Override // tg5, ug6, nn9
    public final int k(zn9 zn9Var) {
        this.S = true;
        int B0 = B0(zn9Var);
        this.S = false;
        return B0;
    }

    @Override // tg5, ug6, nn9
    public final int l(zn9 zn9Var) {
        this.S = true;
        int C0 = C0(zn9Var);
        this.S = false;
        return C0;
    }

    @Override // tg5, ug6, nn9
    public final int n0(int i, bl2 bl2Var, zn9 zn9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        zw1 zw1Var = this.T;
        if (i < 0) {
            float f2 = zw1Var.ta;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                zw1Var.ta = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    zw1Var.ta = 0.0f;
                    zw1Var.D0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = zw1Var.D0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = zw1Var.D0.getChildAt(i4);
            float f4 = zw1Var.V9;
            zw1Var.D0.getClass();
            if (RecyclerView.U(childAt) == (zw1Var.wb ? 0 : zw1Var.G0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, bl2Var, zn9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, bl2Var, zn9Var);
        }
        if (!zw1Var.Id.f) {
            SparseArray[] sparseArrayArr = zw1Var.r6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((dg2.T(zw1Var.e) && !zw1Var.e.megagroup) || (zw1Var.A4 && !muc.w(zw1Var.f))) && (i3 = zw1Var.j4) != 3 && i3 != 9 && i3 != 1 && zw1Var.D0.getScrollState() == 1)) {
                xs1 xs1Var = zw1Var.D0;
                if (!xs1Var.Z1 && !xs1Var.f2 && !zw1Var.f8()) {
                    if (zw1Var.ta == 0.0f && zw1Var.va != null) {
                        ArrayList arrayList = zw1Var.gc;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = zw1Var.A4;
                            jg2 jg2Var = zw1Var.va;
                            if (z3) {
                                jg2Var.g();
                            } else {
                                jg2Var.e();
                            }
                        } else {
                            zw1Var.va.f((TLRPC.Chat) zw1Var.gc.get(0));
                        }
                    }
                    Animator animator = zw1Var.wa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        zw1Var.wa.cancel();
                    }
                    float f5 = zw1Var.ta;
                    float M = cm.M(110.0f);
                    float f6 = zw1Var.ta;
                    if (f5 < M) {
                        float M2 = f6 / cm.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < cm.M(160.0f)) {
                            float M3 = (zw1Var.ta - cm.M(110.0f)) / cm.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    zw1Var.ta += f7;
                    int i5 = (int) f7;
                    rk9 rk9Var = rk9.B;
                    if (rk9Var != null) {
                        rk9Var.r -= i5;
                        if (i5 != 0) {
                            rk9Var.u = true;
                        }
                    }
                    zw1Var.D0.invalidate();
                }
            }
        }
        float f8 = zw1Var.ta;
        xs1 xs1Var2 = zw1Var.D0;
        if (f8 == 0.0f) {
            xs1Var2.setOverScrollMode(0);
        } else {
            xs1Var2.setOverScrollMode(2);
        }
        if (zw1Var.va != null) {
            fo0 fo0Var = zw1Var.Gd;
            if (zw1Var.ta > 0.0f && zw1Var.D0.getScrollState() == 1) {
                z2 = true;
            }
            fo0Var.a(z2, true);
        }
        return i2;
    }

    @Override // nn9
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        this.T.Ya = false;
        wg6 wg6Var = new wg6(recyclerView.getContext(), 0);
        wg6Var.a = i;
        v0(wg6Var);
    }

    @Override // tg5, ug6, nn9
    public final boolean x0() {
        return true;
    }

    @Override // ug5
    public final boolean z1(int i) {
        int i2;
        ug7 ug7Var;
        pg7 y7;
        byte b;
        zw1 zw1Var = this.T;
        iv1 iv1Var = zw1Var.G0;
        int i3 = iv1Var.N;
        if (i >= i3 && i < iv1Var.O && (i2 = i - i3) >= 0 && i2 < iv1Var.G().size() && (y7 = zw1Var.y7((ug7Var = (ug7) zw1Var.G0.G().get(i2)))) != null) {
            ArrayList arrayList = y7.e;
            mg7 d = y7.d(ug7Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    mg7 mg7Var = (mg7) arrayList.get(i4);
                    if (mg7Var != d) {
                        byte b2 = mg7Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && mg7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
