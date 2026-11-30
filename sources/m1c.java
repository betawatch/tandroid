// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m1c extends a66 {
    public boolean I;
    public final /* synthetic */ k2c J;

    public m1c(k2c k2cVar) {
        this.J = k2cVar;
    }

    @Override // a66, y99
    public final void a0(wh2 wh2Var, ka9 ka9Var) {
        boolean z = g11.a;
        try {
            super.a0(wh2Var, ka9Var);
        } catch (IndexOutOfBoundsException e) {
            yc4.g(e, true);
            gl.d3(new l1c(this, (byte) 0));
        }
    }

    @Override // a66
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // a66
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // a66, y99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        int i2;
        v1c v1cVar;
        gi3 gi3Var;
        float f;
        int i3;
        View m;
        k2c k2cVar = this.J;
        v1c v1cVar2 = k2cVar.O;
        boolean z = false;
        if (v1cVar2.W1) {
            return 0;
        }
        boolean z2 = v1cVar2.getScrollState() == 1;
        int paddingTop = k2cVar.O.getPaddingTop();
        if (i < 0 && k2cVar.y > 0 && k2cVar.E == 2) {
            k2cVar.O.setOverScrollMode(0);
            int K0 = k2cVar.G.K0();
            if (K0 == 0 && (m = k2cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= gl.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = k2cVar.G.m(K0);
                if (m2 != null) {
                    int h = dp1.h(K0, 1, gl.M(kha.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (h < Math.abs(i)) {
                        i2 = -h;
                    }
                }
            } else if (K0 == 0) {
                View m3 = k2cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                k2cVar.O.setOverScrollMode(2);
                i2 = (int) mqb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            v1cVar = k2cVar.O;
            if (v1cVar.m3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                v1cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (k2cVar.E != 0 || k2cVar.y <= 0) {
                return super.n0(i2, wh2Var, ka9Var);
            }
            int n0 = super.n0(i2, wh2Var, ka9Var);
            gi3 gi3Var2 = k2cVar.x;
            if (gi3Var2 != null) {
                gi3Var2.a = n0;
            }
            int K02 = k2cVar.G.K0();
            View m4 = K02 == 0 ? k2cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < gl.M(4.0f)) {
                k2cVar.Z = 0L;
                k2cVar.a0 = false;
                k2cVar.E = (byte) 2;
                gi3 gi3Var3 = k2cVar.x;
                if (gi3Var3 != null) {
                    ValueAnimator valueAnimator = gi3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    xf3 xf3Var = gi3Var3.H;
                    if (xf3Var != null) {
                        xf3Var.removeCallbacks(gi3Var3.d0);
                    }
                    gi3Var3.x = 0.0f;
                    gi3Var3.y = false;
                    gi3Var3.e0 = false;
                    k2cVar.x.f(0.0f);
                    k2cVar.x.I = k2cVar.O;
                }
            } else {
                if (k2cVar.Z == 0) {
                    k2cVar.Z = System.currentTimeMillis();
                }
                if (k2cVar.E == 2 && (gi3Var = k2cVar.x) != null) {
                    gi3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - k2cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (k2cVar.a0 != z) {
                    k2cVar.a0 = z;
                    if (k2cVar.E == 2) {
                        try {
                            k2cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        gi3 gi3Var4 = k2cVar.x;
                        if (gi3Var4 != null) {
                            gi3Var4.a(z);
                        }
                    }
                }
                if (k2cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (k2cVar.O.m3 / gl.M(72.0f));
                    v1c v1cVar3 = k2cVar.O;
                    v1cVar3.setViewsOffset(v1cVar3.m3 - ((i * 0.2f) * M));
                }
                gi3 gi3Var5 = k2cVar.x;
                if (gi3Var5 != null) {
                    gi3Var5.f(top2);
                    k2cVar.x.I = k2cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        v1cVar = k2cVar.O;
        if (v1cVar.m3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            v1cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (k2cVar.E != 0) {
        }
        return super.n0(i2, wh2Var, ka9Var);
    }

    @Override // y99
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, ka9Var, i);
            return;
        }
        c66 c66Var = new c66(recyclerView.getContext(), 0);
        c66Var.a = i;
        v0(c66Var);
    }
}
