// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d7c extends pa6 {
    public boolean I;
    public final /* synthetic */ z7c J;

    public d7c(z7c z7cVar) {
        this.J = z7cVar;
    }

    @Override // pa6, kf9
    public final void a0(mj2 mj2Var, wf9 wf9Var) {
        boolean z = o21.a;
        try {
            super.a0(mj2Var, wf9Var);
        } catch (IndexOutOfBoundsException e) {
            lf4.g(e, true);
            am.f3(new hub(this, (byte) 13));
        }
    }

    @Override // pa6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // pa6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // pa6, kf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, mj2 mj2Var, wf9 wf9Var) {
        int i2;
        m7c m7cVar;
        ek3 ek3Var;
        float f;
        int i3;
        View m;
        z7c z7cVar = this.J;
        m7c m7cVar2 = z7cVar.O;
        boolean z = false;
        if (m7cVar2.W1) {
            return 0;
        }
        boolean z2 = m7cVar2.getScrollState() == 1;
        int paddingTop = z7cVar.O.getPaddingTop();
        if (i < 0 && z7cVar.y > 0 && z7cVar.E == 2) {
            z7cVar.O.setOverScrollMode(0);
            int K0 = z7cVar.G.K0();
            if (K0 == 0 && (m = z7cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= am.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = z7cVar.G.m(K0);
                if (m2 != null) {
                    int j = kq1.j(K0, 1, am.M(uma.k1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (j < Math.abs(i)) {
                        i2 = -j;
                    }
                }
            } else if (K0 == 0) {
                View m3 = z7cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                z7cVar.O.setOverScrollMode(2);
                i2 = (int) gwb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            m7cVar = z7cVar.O;
            if (m7cVar.n3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                m7cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (z7cVar.E != 0 || z7cVar.y <= 0) {
                return super.n0(i2, mj2Var, wf9Var);
            }
            int n0 = super.n0(i2, mj2Var, wf9Var);
            ek3 ek3Var2 = z7cVar.x;
            if (ek3Var2 != null) {
                ek3Var2.a = n0;
            }
            int K02 = z7cVar.G.K0();
            View m4 = K02 == 0 ? z7cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < am.M(4.0f)) {
                z7cVar.Z = 0L;
                z7cVar.a0 = false;
                z7cVar.E = (byte) 2;
                ek3 ek3Var3 = z7cVar.x;
                if (ek3Var3 != null) {
                    ValueAnimator valueAnimator = ek3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    xh3 xh3Var = ek3Var3.H;
                    if (xh3Var != null) {
                        xh3Var.removeCallbacks(ek3Var3.d0);
                    }
                    ek3Var3.x = 0.0f;
                    ek3Var3.y = false;
                    ek3Var3.e0 = false;
                    z7cVar.x.f(0.0f);
                    z7cVar.x.I = z7cVar.O;
                }
            } else {
                if (z7cVar.Z == 0) {
                    z7cVar.Z = System.currentTimeMillis();
                }
                if (z7cVar.E == 2 && (ek3Var = z7cVar.x) != null) {
                    ek3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - z7cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (z7cVar.a0 != z) {
                    z7cVar.a0 = z;
                    if (z7cVar.E == 2) {
                        try {
                            z7cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        ek3 ek3Var4 = z7cVar.x;
                        if (ek3Var4 != null) {
                            ek3Var4.a(z);
                        }
                    }
                }
                if (z7cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (z7cVar.O.n3 / am.M(72.0f));
                    m7c m7cVar3 = z7cVar.O;
                    m7cVar3.setViewsOffset(m7cVar3.n3 - ((i * 0.2f) * M));
                }
                ek3 ek3Var5 = z7cVar.x;
                if (ek3Var5 != null) {
                    ek3Var5.f(top2);
                    z7cVar.x.I = z7cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        m7cVar = z7cVar.O;
        if (m7cVar.n3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            m7cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (z7cVar.E != 0) {
        }
        return super.n0(i2, mj2Var, wf9Var);
    }

    @Override // kf9
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, wf9Var, i);
            return;
        }
        ra6 ra6Var = new ra6(recyclerView.getContext(), 0);
        ra6Var.a = i;
        v0(ra6Var);
    }
}
