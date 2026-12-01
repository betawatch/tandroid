// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class b4c extends a86 {
    public boolean I;
    public final /* synthetic */ y4c J;

    public b4c(y4c y4cVar) {
        this.J = y4cVar;
    }

    @Override // a86, kc9
    public final void a0(qi2 qi2Var, wc9 wc9Var) {
        boolean z = r11.a;
        try {
            super.a0(qi2Var, wc9Var);
        } catch (IndexOutOfBoundsException e) {
            zd4.g(e, true);
            gl.d3(new hxb(this, (byte) 5));
        }
    }

    @Override // a86
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // a86
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // a86, kc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, qi2 qi2Var, wc9 wc9Var) {
        int i2;
        k4c k4cVar;
        cj3 cj3Var;
        float f;
        int i3;
        View m;
        y4c y4cVar = this.J;
        k4c k4cVar2 = y4cVar.O;
        boolean z = false;
        if (k4cVar2.W1) {
            return 0;
        }
        boolean z2 = k4cVar2.getScrollState() == 1;
        int paddingTop = y4cVar.O.getPaddingTop();
        if (i < 0 && y4cVar.y > 0 && y4cVar.E == 2) {
            y4cVar.O.setOverScrollMode(0);
            int K0 = y4cVar.G.K0();
            if (K0 == 0 && (m = y4cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= gl.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = y4cVar.G.m(K0);
                if (m2 != null) {
                    int h = pp1.h(K0, 1, gl.M(wja.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (h < Math.abs(i)) {
                        i2 = -h;
                    }
                }
            } else if (K0 == 0) {
                View m3 = y4cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                y4cVar.O.setOverScrollMode(2);
                i2 = (int) psb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            k4cVar = y4cVar.O;
            if (k4cVar.m3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                k4cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (y4cVar.E != 0 || y4cVar.y <= 0) {
                return super.n0(i2, qi2Var, wc9Var);
            }
            int n0 = super.n0(i2, qi2Var, wc9Var);
            cj3 cj3Var2 = y4cVar.x;
            if (cj3Var2 != null) {
                cj3Var2.a = n0;
            }
            int K02 = y4cVar.G.K0();
            View m4 = K02 == 0 ? y4cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < gl.M(4.0f)) {
                y4cVar.Z = 0L;
                y4cVar.a0 = false;
                y4cVar.E = (byte) 2;
                cj3 cj3Var3 = y4cVar.x;
                if (cj3Var3 != null) {
                    ValueAnimator valueAnimator = cj3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    tg3 tg3Var = cj3Var3.H;
                    if (tg3Var != null) {
                        tg3Var.removeCallbacks(cj3Var3.d0);
                    }
                    cj3Var3.x = 0.0f;
                    cj3Var3.y = false;
                    cj3Var3.e0 = false;
                    y4cVar.x.f(0.0f);
                    y4cVar.x.I = y4cVar.O;
                }
            } else {
                if (y4cVar.Z == 0) {
                    y4cVar.Z = System.currentTimeMillis();
                }
                if (y4cVar.E == 2 && (cj3Var = y4cVar.x) != null) {
                    cj3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - y4cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (y4cVar.a0 != z) {
                    y4cVar.a0 = z;
                    if (y4cVar.E == 2) {
                        try {
                            y4cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        cj3 cj3Var4 = y4cVar.x;
                        if (cj3Var4 != null) {
                            cj3Var4.a(z);
                        }
                    }
                }
                if (y4cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (y4cVar.O.m3 / gl.M(72.0f));
                    k4c k4cVar3 = y4cVar.O;
                    k4cVar3.setViewsOffset(k4cVar3.m3 - ((i * 0.2f) * M));
                }
                cj3 cj3Var5 = y4cVar.x;
                if (cj3Var5 != null) {
                    cj3Var5.f(top2);
                    y4cVar.x.I = y4cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        k4cVar = y4cVar.O;
        if (k4cVar.m3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            k4cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (y4cVar.E != 0) {
        }
        return super.n0(i2, qi2Var, wc9Var);
    }

    @Override // kc9
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, wc9Var, i);
            return;
        }
        c86 c86Var = new c86(recyclerView.getContext(), 0);
        c86Var.a = i;
        v0(c86Var);
    }
}
