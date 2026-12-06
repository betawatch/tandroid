// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p6c extends l96 {
    public boolean I;
    public final /* synthetic */ l7c J;

    public p6c(l7c l7cVar) {
        this.J = l7cVar;
    }

    @Override // l96, pe9
    public final void a0(ij2 ij2Var, bf9 bf9Var) {
        boolean z = j21.a;
        try {
            super.a0(ij2Var, bf9Var);
        } catch (IndexOutOfBoundsException e) {
            if4.g(e, true);
            ul.e3(new wub(this, (byte) 9));
        }
    }

    @Override // l96
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // l96
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // l96, pe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        int i2;
        y6c y6cVar;
        bk3 bk3Var;
        float f;
        int i3;
        View m;
        l7c l7cVar = this.J;
        y6c y6cVar2 = l7cVar.O;
        boolean z = false;
        if (y6cVar2.W1) {
            return 0;
        }
        boolean z2 = y6cVar2.getScrollState() == 1;
        int paddingTop = l7cVar.O.getPaddingTop();
        if (i < 0 && l7cVar.y > 0 && l7cVar.E == 2) {
            l7cVar.O.setOverScrollMode(0);
            int K0 = l7cVar.G.K0();
            if (K0 == 0 && (m = l7cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= ul.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = l7cVar.G.m(K0);
                if (m2 != null) {
                    int j = iq1.j(K0, 1, ul.M(fma.k1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (j < Math.abs(i)) {
                        i2 = -j;
                    }
                }
            } else if (K0 == 0) {
                View m3 = l7cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                l7cVar.O.setOverScrollMode(2);
                i2 = (int) pvb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            y6cVar = l7cVar.O;
            if (y6cVar.n3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                y6cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (l7cVar.E != 0 || l7cVar.y <= 0) {
                return super.n0(i2, ij2Var, bf9Var);
            }
            int n0 = super.n0(i2, ij2Var, bf9Var);
            bk3 bk3Var2 = l7cVar.x;
            if (bk3Var2 != null) {
                bk3Var2.a = n0;
            }
            int K02 = l7cVar.G.K0();
            View m4 = K02 == 0 ? l7cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < ul.M(4.0f)) {
                l7cVar.Z = 0L;
                l7cVar.a0 = false;
                l7cVar.E = (byte) 2;
                bk3 bk3Var3 = l7cVar.x;
                if (bk3Var3 != null) {
                    ValueAnimator valueAnimator = bk3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    sh3 sh3Var = bk3Var3.H;
                    if (sh3Var != null) {
                        sh3Var.removeCallbacks(bk3Var3.d0);
                    }
                    bk3Var3.x = 0.0f;
                    bk3Var3.y = false;
                    bk3Var3.e0 = false;
                    l7cVar.x.f(0.0f);
                    l7cVar.x.I = l7cVar.O;
                }
            } else {
                if (l7cVar.Z == 0) {
                    l7cVar.Z = System.currentTimeMillis();
                }
                if (l7cVar.E == 2 && (bk3Var = l7cVar.x) != null) {
                    bk3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - l7cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (l7cVar.a0 != z) {
                    l7cVar.a0 = z;
                    if (l7cVar.E == 2) {
                        try {
                            l7cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        bk3 bk3Var4 = l7cVar.x;
                        if (bk3Var4 != null) {
                            bk3Var4.a(z);
                        }
                    }
                }
                if (l7cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (l7cVar.O.n3 / ul.M(72.0f));
                    y6c y6cVar3 = l7cVar.O;
                    y6cVar3.setViewsOffset(y6cVar3.n3 - ((i * 0.2f) * M));
                }
                bk3 bk3Var5 = l7cVar.x;
                if (bk3Var5 != null) {
                    bk3Var5.f(top2);
                    l7cVar.x.I = l7cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        y6cVar = l7cVar.O;
        if (y6cVar.n3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            y6cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (l7cVar.E != 0) {
        }
        return super.n0(i2, ij2Var, bf9Var);
    }

    @Override // pe9
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, bf9Var, i);
            return;
        }
        n96 n96Var = new n96(recyclerView.getContext(), 0);
        n96Var.a = i;
        v0(n96Var);
    }
}
