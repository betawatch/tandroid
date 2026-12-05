// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i6c extends g96 {
    public boolean I;
    public final /* synthetic */ f7c J;

    public i6c(f7c f7cVar) {
        this.J = f7cVar;
    }

    @Override // g96, fe9
    public final void a0(dj2 dj2Var, re9 re9Var) {
        boolean z = e21.a;
        try {
            super.a0(dj2Var, re9Var);
        } catch (IndexOutOfBoundsException e) {
            ef4.g(e, true);
            pl.e3(new pub(this, (byte) 9));
        }
    }

    @Override // g96
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // g96
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // g96, fe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, dj2 dj2Var, re9 re9Var) {
        int i2;
        r6c r6cVar;
        vj3 vj3Var;
        float f;
        int i3;
        View m;
        f7c f7cVar = this.J;
        r6c r6cVar2 = f7cVar.O;
        boolean z = false;
        if (r6cVar2.W1) {
            return 0;
        }
        boolean z2 = r6cVar2.getScrollState() == 1;
        int paddingTop = f7cVar.O.getPaddingTop();
        if (i < 0 && f7cVar.y > 0 && f7cVar.E == 2) {
            f7cVar.O.setOverScrollMode(0);
            int K0 = f7cVar.G.K0();
            if (K0 == 0 && (m = f7cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= pl.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = f7cVar.G.m(K0);
                if (m2 != null) {
                    int i4 = cq1.i(K0, 1, pl.M(tla.k1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = f7cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                f7cVar.O.setOverScrollMode(2);
                i2 = (int) wub.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            r6cVar = f7cVar.O;
            if (r6cVar.m3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                r6cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (f7cVar.E != 0 || f7cVar.y <= 0) {
                return super.n0(i2, dj2Var, re9Var);
            }
            int n0 = super.n0(i2, dj2Var, re9Var);
            vj3 vj3Var2 = f7cVar.x;
            if (vj3Var2 != null) {
                vj3Var2.a = n0;
            }
            int K02 = f7cVar.G.K0();
            View m4 = K02 == 0 ? f7cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < pl.M(4.0f)) {
                f7cVar.Z = 0L;
                f7cVar.a0 = false;
                f7cVar.E = (byte) 2;
                vj3 vj3Var3 = f7cVar.x;
                if (vj3Var3 != null) {
                    ValueAnimator valueAnimator = vj3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    mh3 mh3Var = vj3Var3.H;
                    if (mh3Var != null) {
                        mh3Var.removeCallbacks(vj3Var3.d0);
                    }
                    vj3Var3.x = 0.0f;
                    vj3Var3.y = false;
                    vj3Var3.e0 = false;
                    f7cVar.x.f(0.0f);
                    f7cVar.x.I = f7cVar.O;
                }
            } else {
                if (f7cVar.Z == 0) {
                    f7cVar.Z = System.currentTimeMillis();
                }
                if (f7cVar.E == 2 && (vj3Var = f7cVar.x) != null) {
                    vj3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - f7cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (f7cVar.a0 != z) {
                    f7cVar.a0 = z;
                    if (f7cVar.E == 2) {
                        try {
                            f7cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        vj3 vj3Var4 = f7cVar.x;
                        if (vj3Var4 != null) {
                            vj3Var4.a(z);
                        }
                    }
                }
                if (f7cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (f7cVar.O.m3 / pl.M(72.0f));
                    r6c r6cVar3 = f7cVar.O;
                    r6cVar3.setViewsOffset(r6cVar3.m3 - ((i * 0.2f) * M));
                }
                vj3 vj3Var5 = f7cVar.x;
                if (vj3Var5 != null) {
                    vj3Var5.f(top2);
                    f7cVar.x.I = f7cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        r6cVar = f7cVar.O;
        if (r6cVar.m3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            r6cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (f7cVar.E != 0) {
        }
        return super.n0(i2, dj2Var, re9Var);
    }

    @Override // fe9
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, re9Var, i);
            return;
        }
        i96 i96Var = new i96(recyclerView.getContext(), 0);
        i96Var.a = i;
        v0(i96Var);
    }
}
