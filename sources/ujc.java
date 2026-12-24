// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ujc extends di6 {
    public boolean I;
    public final /* synthetic */ qkc J;

    public ujc(qkc qkcVar) {
        this.J = qkcVar;
    }

    @Override // di6, gp9
    public final void a0(em2 em2Var, sp9 sp9Var) {
        boolean z = g41.a;
        try {
            super.a0(em2Var, sp9Var);
        } catch (IndexOutOfBoundsException e) {
            tk4.g(e, true);
            cn.g3(new vub(this, (byte) 25));
        }
    }

    @Override // di6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // di6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // di6, gp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, em2 em2Var, sp9 sp9Var) {
        int i2;
        dkc dkcVar;
        ko3 ko3Var;
        float f;
        int i3;
        View m;
        qkc qkcVar = this.J;
        dkc dkcVar2 = qkcVar.R;
        boolean z = false;
        if (dkcVar2.Z1) {
            return 0;
        }
        boolean z2 = dkcVar2.getScrollState() == 1;
        int paddingTop = qkcVar.R.getPaddingTop();
        if (i < 0 && qkcVar.y > 0 && qkcVar.H == 2) {
            qkcVar.R.setOverScrollMode(0);
            int K0 = qkcVar.J.K0();
            if (K0 == 0 && (m = qkcVar.J.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= cn.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = qkcVar.J.m(K0);
                if (m2 != null) {
                    int i4 = ds1.i(K0, 1, cn.M(yxa.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = qkcVar.J.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                qkcVar.R.setOverScrollMode(2);
                i2 = (int) xyb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            dkcVar = qkcVar.R;
            if (dkcVar.p3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                dkcVar.setViewsOffset(f);
                i2 = i3;
            }
            if (qkcVar.H != 0 || qkcVar.y <= 0) {
                return super.n0(i2, em2Var, sp9Var);
            }
            int n0 = super.n0(i2, em2Var, sp9Var);
            ko3 ko3Var2 = qkcVar.x;
            if (ko3Var2 != null) {
                ko3Var2.a = n0;
            }
            int K02 = qkcVar.J.K0();
            View m4 = K02 == 0 ? qkcVar.J.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < cn.M(4.0f)) {
                qkcVar.c0 = 0L;
                qkcVar.d0 = false;
                qkcVar.H = (byte) 2;
                ko3 ko3Var3 = qkcVar.x;
                if (ko3Var3 != null) {
                    ValueAnimator valueAnimator = ko3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    cm3 cm3Var = ko3Var3.H;
                    if (cm3Var != null) {
                        cm3Var.removeCallbacks(ko3Var3.d0);
                    }
                    ko3Var3.x = 0.0f;
                    ko3Var3.y = false;
                    ko3Var3.e0 = false;
                    qkcVar.x.f(0.0f);
                    qkcVar.x.I = qkcVar.R;
                }
            } else {
                if (qkcVar.c0 == 0) {
                    qkcVar.c0 = System.currentTimeMillis();
                }
                if (qkcVar.H == 2 && (ko3Var = qkcVar.x) != null) {
                    ko3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - qkcVar.c0;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (qkcVar.d0 != z) {
                    qkcVar.d0 = z;
                    if (qkcVar.H == 2) {
                        try {
                            qkcVar.R.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        ko3 ko3Var4 = qkcVar.x;
                        if (ko3Var4 != null) {
                            ko3Var4.a(z);
                        }
                    }
                }
                if (qkcVar.H == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (qkcVar.R.p3 / cn.M(72.0f));
                    dkc dkcVar3 = qkcVar.R;
                    dkcVar3.setViewsOffset(dkcVar3.p3 - ((i * 0.2f) * M));
                }
                ko3 ko3Var5 = qkcVar.x;
                if (ko3Var5 != null) {
                    ko3Var5.f(top2);
                    qkcVar.x.I = qkcVar.R;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        dkcVar = qkcVar.R;
        if (dkcVar.p3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            dkcVar.setViewsOffset(f);
            i2 = i3;
        }
        if (qkcVar.H != 0) {
        }
        return super.n0(i2, em2Var, sp9Var);
    }

    @Override // gp9
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, sp9Var, i);
            return;
        }
        fi6 fi6Var = new fi6(recyclerView.getContext(), 0);
        fi6Var.a = i;
        v0(fi6Var);
    }
}
