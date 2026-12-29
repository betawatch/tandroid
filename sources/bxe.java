// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bxe extends xb6 {
    public boolean I;
    public final /* synthetic */ xxe J;

    public bxe(xxe xxeVar) {
        this.J = xxeVar;
    }

    @Override // xb6, nh9
    public final void a0(jj2 jj2Var, zh9 zh9Var) {
        boolean z = z21.a;
        try {
            super.a0(jj2Var, zh9Var);
        } catch (IndexOutOfBoundsException e) {
            ug4.g(e, true);
            nm.h3(new axe(this, (byte) 0));
        }
    }

    @Override // xb6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // xb6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // xb6, nh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, jj2 jj2Var, zh9 zh9Var) {
        int i2;
        kxe kxeVar;
        gl3 gl3Var;
        float f;
        int i3;
        View m;
        xxe xxeVar = this.J;
        kxe kxeVar2 = xxeVar.R;
        boolean z = false;
        if (kxeVar2.Z1) {
            return 0;
        }
        boolean z2 = kxeVar2.getScrollState() == 1;
        int paddingTop = xxeVar.R.getPaddingTop();
        if (i < 0 && xxeVar.y > 0 && xxeVar.H == 2) {
            xxeVar.R.setOverScrollMode(0);
            int K0 = xxeVar.J.K0();
            if (K0 == 0 && (m = xxeVar.J.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= nm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = xxeVar.J.m(K0);
                if (m2 != null) {
                    int i4 = oq1.i(K0, 1, nm.M(apa.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = xxeVar.J.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                xxeVar.R.setOverScrollMode(2);
                i2 = (int) mob.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            kxeVar = xxeVar.R;
            if (kxeVar.p3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                kxeVar.setViewsOffset(f);
                i2 = i3;
            }
            if (xxeVar.H != 0 || xxeVar.y <= 0) {
                return super.n0(i2, jj2Var, zh9Var);
            }
            int n0 = super.n0(i2, jj2Var, zh9Var);
            gl3 gl3Var2 = xxeVar.x;
            if (gl3Var2 != null) {
                gl3Var2.a = n0;
            }
            int K02 = xxeVar.J.K0();
            View m4 = K02 == 0 ? xxeVar.J.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < nm.M(4.0f)) {
                xxeVar.c0 = 0L;
                xxeVar.d0 = false;
                xxeVar.H = (byte) 2;
                gl3 gl3Var3 = xxeVar.x;
                if (gl3Var3 != null) {
                    ValueAnimator valueAnimator = gl3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    yi3 yi3Var = gl3Var3.H;
                    if (yi3Var != null) {
                        yi3Var.removeCallbacks(gl3Var3.d0);
                    }
                    gl3Var3.x = 0.0f;
                    gl3Var3.y = false;
                    gl3Var3.e0 = false;
                    xxeVar.x.f(0.0f);
                    xxeVar.x.I = xxeVar.R;
                }
            } else {
                if (xxeVar.c0 == 0) {
                    xxeVar.c0 = System.currentTimeMillis();
                }
                if (xxeVar.H == 2 && (gl3Var = xxeVar.x) != null) {
                    gl3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - xxeVar.c0;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (xxeVar.d0 != z) {
                    xxeVar.d0 = z;
                    if (xxeVar.H == 2) {
                        try {
                            xxeVar.R.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        gl3 gl3Var4 = xxeVar.x;
                        if (gl3Var4 != null) {
                            gl3Var4.a(z);
                        }
                    }
                }
                if (xxeVar.H == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (xxeVar.R.p3 / nm.M(72.0f));
                    kxe kxeVar3 = xxeVar.R;
                    kxeVar3.setViewsOffset(kxeVar3.p3 - ((i * 0.2f) * M));
                }
                gl3 gl3Var5 = xxeVar.x;
                if (gl3Var5 != null) {
                    gl3Var5.f(top2);
                    xxeVar.x.I = xxeVar.R;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        kxeVar = xxeVar.R;
        if (kxeVar.p3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            kxeVar.setViewsOffset(f);
            i2 = i3;
        }
        if (xxeVar.H != 0) {
        }
        return super.n0(i2, jj2Var, zh9Var);
    }

    @Override // nh9
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, zh9Var, i);
            return;
        }
        zb6 zb6Var = new zb6(recyclerView.getContext(), 0);
        zb6Var.a = i;
        v0(zb6Var);
    }
}
