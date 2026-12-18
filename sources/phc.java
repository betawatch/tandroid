// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class phc extends ug6 {
    public boolean I;
    public final /* synthetic */ lic J;

    public phc(lic licVar) {
        this.J = licVar;
    }

    @Override // ug6, nn9
    public final void a0(bl2 bl2Var, zn9 zn9Var) {
        boolean z = g31.a;
        try {
            super.a0(bl2Var, zn9Var);
        } catch (IndexOutOfBoundsException e) {
            pj4.g(e, true);
            cm.f3(new stb(this, (byte) 22));
        }
    }

    @Override // ug6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // ug6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // ug6, nn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, bl2 bl2Var, zn9 zn9Var) {
        int i2;
        yhc yhcVar;
        fn3 fn3Var;
        float f;
        int i3;
        View m;
        lic licVar = this.J;
        yhc yhcVar2 = licVar.R;
        boolean z = false;
        if (yhcVar2.Z1) {
            return 0;
        }
        boolean z2 = yhcVar2.getScrollState() == 1;
        int paddingTop = licVar.R.getPaddingTop();
        if (i < 0 && licVar.y > 0 && licVar.H == 2) {
            licVar.R.setOverScrollMode(0);
            int K0 = licVar.J.K0();
            if (K0 == 0 && (m = licVar.J.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= cm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = licVar.J.m(K0);
                if (m2 != null) {
                    int i4 = fr1.i(K0, 1, cm.M(hwa.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = licVar.J.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                licVar.R.setOverScrollMode(2);
                i2 = (int) cyb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            yhcVar = licVar.R;
            if (yhcVar.q3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                yhcVar.setViewsOffset(f);
                i2 = i3;
            }
            if (licVar.H != 0 || licVar.y <= 0) {
                return super.n0(i2, bl2Var, zn9Var);
            }
            int n0 = super.n0(i2, bl2Var, zn9Var);
            fn3 fn3Var2 = licVar.x;
            if (fn3Var2 != null) {
                fn3Var2.a = n0;
            }
            int K02 = licVar.J.K0();
            View m4 = K02 == 0 ? licVar.J.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < cm.M(4.0f)) {
                licVar.c0 = 0L;
                licVar.d0 = false;
                licVar.H = (byte) 2;
                fn3 fn3Var3 = licVar.x;
                if (fn3Var3 != null) {
                    ValueAnimator valueAnimator = fn3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    yk3 yk3Var = fn3Var3.H;
                    if (yk3Var != null) {
                        yk3Var.removeCallbacks(fn3Var3.d0);
                    }
                    fn3Var3.x = 0.0f;
                    fn3Var3.y = false;
                    fn3Var3.e0 = false;
                    licVar.x.f(0.0f);
                    licVar.x.I = licVar.R;
                }
            } else {
                if (licVar.c0 == 0) {
                    licVar.c0 = System.currentTimeMillis();
                }
                if (licVar.H == 2 && (fn3Var = licVar.x) != null) {
                    fn3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - licVar.c0;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (licVar.d0 != z) {
                    licVar.d0 = z;
                    if (licVar.H == 2) {
                        try {
                            licVar.R.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        fn3 fn3Var4 = licVar.x;
                        if (fn3Var4 != null) {
                            fn3Var4.a(z);
                        }
                    }
                }
                if (licVar.H == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (licVar.R.q3 / cm.M(72.0f));
                    yhc yhcVar3 = licVar.R;
                    yhcVar3.setViewsOffset(yhcVar3.q3 - ((i * 0.2f) * M));
                }
                fn3 fn3Var5 = licVar.x;
                if (fn3Var5 != null) {
                    fn3Var5.f(top2);
                    licVar.x.I = licVar.R;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        yhcVar = licVar.R;
        if (yhcVar.q3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            yhcVar.setViewsOffset(f);
            i2 = i3;
        }
        if (licVar.H != 0) {
        }
        return super.n0(i2, bl2Var, zn9Var);
    }

    @Override // nn9
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, zn9Var, i);
            return;
        }
        wg6 wg6Var = new wg6(recyclerView.getContext(), 0);
        wg6Var.a = i;
        v0(wg6Var);
    }
}
