// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kic extends bi6 {
    public boolean I;
    public final /* synthetic */ gjc J;

    public kic(gjc gjcVar) {
        this.J = gjcVar;
    }

    @Override // bi6, go9
    public final void a0(cm2 cm2Var, so9 so9Var) {
        boolean z = e41.a;
        try {
            super.a0(cm2Var, so9Var);
        } catch (IndexOutOfBoundsException e) {
            rk4.g(e, true);
            cn.g3(new tsb(this, (byte) 27));
        }
    }

    @Override // bi6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // bi6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // bi6, go9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, cm2 cm2Var, so9 so9Var) {
        int i2;
        tic ticVar;
        io3 io3Var;
        float f;
        int i3;
        View m;
        gjc gjcVar = this.J;
        tic ticVar2 = gjcVar.R;
        boolean z = false;
        if (ticVar2.Z1) {
            return 0;
        }
        boolean z2 = ticVar2.getScrollState() == 1;
        int paddingTop = gjcVar.R.getPaddingTop();
        if (i < 0 && gjcVar.y > 0 && gjcVar.H == 2) {
            gjcVar.R.setOverScrollMode(0);
            int K0 = gjcVar.J.K0();
            if (K0 == 0 && (m = gjcVar.J.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= cn.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = gjcVar.J.m(K0);
                if (m2 != null) {
                    int i4 = bs1.i(K0, 1, cn.M(xwa.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = gjcVar.J.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                gjcVar.R.setOverScrollMode(2);
                i2 = (int) bxb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            ticVar = gjcVar.R;
            if (ticVar.p3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                ticVar.setViewsOffset(f);
                i2 = i3;
            }
            if (gjcVar.H != 0 || gjcVar.y <= 0) {
                return super.n0(i2, cm2Var, so9Var);
            }
            int n0 = super.n0(i2, cm2Var, so9Var);
            io3 io3Var2 = gjcVar.x;
            if (io3Var2 != null) {
                io3Var2.a = n0;
            }
            int K02 = gjcVar.J.K0();
            View m4 = K02 == 0 ? gjcVar.J.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < cn.M(4.0f)) {
                gjcVar.c0 = 0L;
                gjcVar.d0 = false;
                gjcVar.H = (byte) 2;
                io3 io3Var3 = gjcVar.x;
                if (io3Var3 != null) {
                    ValueAnimator valueAnimator = io3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    am3 am3Var = io3Var3.H;
                    if (am3Var != null) {
                        am3Var.removeCallbacks(io3Var3.d0);
                    }
                    io3Var3.x = 0.0f;
                    io3Var3.y = false;
                    io3Var3.e0 = false;
                    gjcVar.x.f(0.0f);
                    gjcVar.x.I = gjcVar.R;
                }
            } else {
                if (gjcVar.c0 == 0) {
                    gjcVar.c0 = System.currentTimeMillis();
                }
                if (gjcVar.H == 2 && (io3Var = gjcVar.x) != null) {
                    io3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - gjcVar.c0;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (gjcVar.d0 != z) {
                    gjcVar.d0 = z;
                    if (gjcVar.H == 2) {
                        try {
                            gjcVar.R.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        io3 io3Var4 = gjcVar.x;
                        if (io3Var4 != null) {
                            io3Var4.a(z);
                        }
                    }
                }
                if (gjcVar.H == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (gjcVar.R.p3 / cn.M(72.0f));
                    tic ticVar3 = gjcVar.R;
                    ticVar3.setViewsOffset(ticVar3.p3 - ((i * 0.2f) * M));
                }
                io3 io3Var5 = gjcVar.x;
                if (io3Var5 != null) {
                    io3Var5.f(top2);
                    gjcVar.x.I = gjcVar.R;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        ticVar = gjcVar.R;
        if (ticVar.p3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            ticVar.setViewsOffset(f);
            i2 = i3;
        }
        if (gjcVar.H != 0) {
        }
        return super.n0(i2, cm2Var, so9Var);
    }

    @Override // go9
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, so9Var, i);
            return;
        }
        di6 di6Var = new di6(recyclerView.getContext(), 0);
        di6Var.a = i;
        v0(di6Var);
    }
}
