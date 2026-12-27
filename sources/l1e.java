// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l1e extends vh6 {
    public boolean I;
    public final /* synthetic */ h2e J;

    public l1e(h2e h2eVar) {
        this.J = h2eVar;
    }

    @Override // vh6, bo9
    public final void a0(ul2 ul2Var, no9 no9Var) {
        boolean z = z31.a;
        try {
            super.a0(ul2Var, no9Var);
        } catch (IndexOutOfBoundsException e) {
            lk4.g(e, true);
            an.h3(new ptb(this, (byte) 25));
        }
    }

    @Override // vh6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // vh6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // vh6, bo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, ul2 ul2Var, no9 no9Var) {
        int i2;
        u1e u1eVar;
        co3 co3Var;
        float f;
        int i3;
        View m;
        h2e h2eVar = this.J;
        u1e u1eVar2 = h2eVar.R;
        boolean z = false;
        if (u1eVar2.Z1) {
            return 0;
        }
        boolean z2 = u1eVar2.getScrollState() == 1;
        int paddingTop = h2eVar.R.getPaddingTop();
        if (i < 0 && h2eVar.y > 0 && h2eVar.H == 2) {
            h2eVar.R.setOverScrollMode(0);
            int K0 = h2eVar.J.K0();
            if (K0 == 0 && (m = h2eVar.J.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= an.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = h2eVar.J.m(K0);
                if (m2 != null) {
                    int i4 = wr1.i(K0, 1, an.M(pwa.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = h2eVar.J.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                h2eVar.R.setOverScrollMode(2);
                i2 = (int) uwb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            u1eVar = h2eVar.R;
            if (u1eVar.p3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                u1eVar.setViewsOffset(f);
                i2 = i3;
            }
            if (h2eVar.H != 0 || h2eVar.y <= 0) {
                return super.n0(i2, ul2Var, no9Var);
            }
            int n0 = super.n0(i2, ul2Var, no9Var);
            co3 co3Var2 = h2eVar.x;
            if (co3Var2 != null) {
                co3Var2.a = n0;
            }
            int K02 = h2eVar.J.K0();
            View m4 = K02 == 0 ? h2eVar.J.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < an.M(4.0f)) {
                h2eVar.c0 = 0L;
                h2eVar.d0 = false;
                h2eVar.H = (byte) 2;
                co3 co3Var3 = h2eVar.x;
                if (co3Var3 != null) {
                    ValueAnimator valueAnimator = co3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ul3 ul3Var = co3Var3.H;
                    if (ul3Var != null) {
                        ul3Var.removeCallbacks(co3Var3.d0);
                    }
                    co3Var3.x = 0.0f;
                    co3Var3.y = false;
                    co3Var3.e0 = false;
                    h2eVar.x.f(0.0f);
                    h2eVar.x.I = h2eVar.R;
                }
            } else {
                if (h2eVar.c0 == 0) {
                    h2eVar.c0 = System.currentTimeMillis();
                }
                if (h2eVar.H == 2 && (co3Var = h2eVar.x) != null) {
                    co3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - h2eVar.c0;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (h2eVar.d0 != z) {
                    h2eVar.d0 = z;
                    if (h2eVar.H == 2) {
                        try {
                            h2eVar.R.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        co3 co3Var4 = h2eVar.x;
                        if (co3Var4 != null) {
                            co3Var4.a(z);
                        }
                    }
                }
                if (h2eVar.H == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (h2eVar.R.p3 / an.M(72.0f));
                    u1e u1eVar3 = h2eVar.R;
                    u1eVar3.setViewsOffset(u1eVar3.p3 - ((i * 0.2f) * M));
                }
                co3 co3Var5 = h2eVar.x;
                if (co3Var5 != null) {
                    co3Var5.f(top2);
                    h2eVar.x.I = h2eVar.R;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        u1eVar = h2eVar.R;
        if (u1eVar.p3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            u1eVar.setViewsOffset(f);
            i2 = i3;
        }
        if (h2eVar.H != 0) {
        }
        return super.n0(i2, ul2Var, no9Var);
    }

    @Override // bo9
    public final void u0(RecyclerView recyclerView, no9 no9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, no9Var, i);
            return;
        }
        xh6 xh6Var = new xh6(recyclerView.getContext(), 0);
        xh6Var.a = i;
        v0(xh6Var);
    }
}
