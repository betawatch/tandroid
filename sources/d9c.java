// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d9c extends nb6 {
    public boolean I;
    public final /* synthetic */ z9c J;

    public d9c(z9c z9cVar) {
        this.J = z9cVar;
    }

    @Override // nb6, pg9
    public final void a0(yj2 yj2Var, bh9 bh9Var) {
        boolean z = o21.a;
        try {
            super.a0(yj2Var, bh9Var);
        } catch (IndexOutOfBoundsException e) {
            bg4.g(e, true);
            bm.f3(new cub(this, (byte) 16));
        }
    }

    @Override // nb6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // nb6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // nb6, pg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, yj2 yj2Var, bh9 bh9Var) {
        int i2;
        m9c m9cVar;
        sk3 sk3Var;
        float f;
        int i3;
        View m;
        z9c z9cVar = this.J;
        m9c m9cVar2 = z9cVar.O;
        boolean z = false;
        if (m9cVar2.W1) {
            return 0;
        }
        boolean z2 = m9cVar2.getScrollState() == 1;
        int paddingTop = z9cVar.O.getPaddingTop();
        if (i < 0 && z9cVar.y > 0 && z9cVar.E == 2) {
            z9cVar.O.setOverScrollMode(0);
            int K0 = z9cVar.G.K0();
            if (K0 == 0 && (m = z9cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= bm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = z9cVar.G.m(K0);
                if (m2 != null) {
                    int l = ds1.l(K0, 1, bm.M(goa.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (l < Math.abs(i)) {
                        i2 = -l;
                    }
                }
            } else if (K0 == 0) {
                View m3 = z9cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                z9cVar.O.setOverScrollMode(2);
                i2 = (int) j4c.z(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            m9cVar = z9cVar.O;
            if (m9cVar.n3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                m9cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (z9cVar.E != 0 || z9cVar.y <= 0) {
                return super.n0(i2, yj2Var, bh9Var);
            }
            int n0 = super.n0(i2, yj2Var, bh9Var);
            sk3 sk3Var2 = z9cVar.x;
            if (sk3Var2 != null) {
                sk3Var2.a = n0;
            }
            int K02 = z9cVar.G.K0();
            View m4 = K02 == 0 ? z9cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < bm.M(4.0f)) {
                z9cVar.Z = 0L;
                z9cVar.a0 = false;
                z9cVar.E = (byte) 2;
                sk3 sk3Var3 = z9cVar.x;
                if (sk3Var3 != null) {
                    ValueAnimator valueAnimator = sk3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ki3 ki3Var = sk3Var3.H;
                    if (ki3Var != null) {
                        ki3Var.removeCallbacks(sk3Var3.d0);
                    }
                    sk3Var3.x = 0.0f;
                    sk3Var3.y = false;
                    sk3Var3.e0 = false;
                    z9cVar.x.f(0.0f);
                    z9cVar.x.I = z9cVar.O;
                }
            } else {
                if (z9cVar.Z == 0) {
                    z9cVar.Z = System.currentTimeMillis();
                }
                if (z9cVar.E == 2 && (sk3Var = z9cVar.x) != null) {
                    sk3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - z9cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (z9cVar.a0 != z) {
                    z9cVar.a0 = z;
                    if (z9cVar.E == 2) {
                        try {
                            z9cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        sk3 sk3Var4 = z9cVar.x;
                        if (sk3Var4 != null) {
                            sk3Var4.a(z);
                        }
                    }
                }
                if (z9cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (z9cVar.O.n3 / bm.M(72.0f));
                    m9c m9cVar3 = z9cVar.O;
                    m9cVar3.setViewsOffset(m9cVar3.n3 - ((i * 0.2f) * M));
                }
                sk3 sk3Var5 = z9cVar.x;
                if (sk3Var5 != null) {
                    sk3Var5.f(top2);
                    z9cVar.x.I = z9cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        m9cVar = z9cVar.O;
        if (m9cVar.n3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            m9cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (z9cVar.E != 0) {
        }
        return super.n0(i2, yj2Var, bh9Var);
    }

    @Override // pg9
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, bh9Var, i);
            return;
        }
        pb6 pb6Var = new pb6(recyclerView.getContext(), 0);
        pb6Var.a = i;
        v0(pb6Var);
    }
}
