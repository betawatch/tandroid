// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j7c extends ra6 {
    public boolean I;
    public final /* synthetic */ f8c J;

    public j7c(f8c f8cVar) {
        this.J = f8cVar;
    }

    @Override // ra6, tf9
    public final void a0(mj2 mj2Var, fg9 fg9Var) {
        boolean z = o21.a;
        try {
            super.a0(mj2Var, fg9Var);
        } catch (IndexOutOfBoundsException e) {
            mf4.g(e, true);
            bm.f3(new psb(this, (byte) 15));
        }
    }

    @Override // ra6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // ra6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // ra6, tf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, mj2 mj2Var, fg9 fg9Var) {
        int i2;
        s7c s7cVar;
        fk3 fk3Var;
        float f;
        int i3;
        View m;
        f8c f8cVar = this.J;
        s7c s7cVar2 = f8cVar.O;
        boolean z = false;
        if (s7cVar2.W1) {
            return 0;
        }
        boolean z2 = s7cVar2.getScrollState() == 1;
        int paddingTop = f8cVar.O.getPaddingTop();
        if (i < 0 && f8cVar.y > 0 && f8cVar.E == 2) {
            f8cVar.O.setOverScrollMode(0);
            int K0 = f8cVar.G.K0();
            if (K0 == 0 && (m = f8cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= bm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = f8cVar.G.m(K0);
                if (m2 != null) {
                    int j = nq1.j(K0, 1, bm.M(bna.k1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (j < Math.abs(i)) {
                        i2 = -j;
                    }
                }
            } else if (K0 == 0) {
                View m3 = f8cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                f8cVar.O.setOverScrollMode(2);
                i2 = (int) kwb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            s7cVar = f8cVar.O;
            if (s7cVar.n3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                s7cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (f8cVar.E != 0 || f8cVar.y <= 0) {
                return super.n0(i2, mj2Var, fg9Var);
            }
            int n0 = super.n0(i2, mj2Var, fg9Var);
            fk3 fk3Var2 = f8cVar.x;
            if (fk3Var2 != null) {
                fk3Var2.a = n0;
            }
            int K02 = f8cVar.G.K0();
            View m4 = K02 == 0 ? f8cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < bm.M(4.0f)) {
                f8cVar.Z = 0L;
                f8cVar.a0 = false;
                f8cVar.E = (byte) 2;
                fk3 fk3Var3 = f8cVar.x;
                if (fk3Var3 != null) {
                    ValueAnimator valueAnimator = fk3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    yh3 yh3Var = fk3Var3.H;
                    if (yh3Var != null) {
                        yh3Var.removeCallbacks(fk3Var3.d0);
                    }
                    fk3Var3.x = 0.0f;
                    fk3Var3.y = false;
                    fk3Var3.e0 = false;
                    f8cVar.x.f(0.0f);
                    f8cVar.x.I = f8cVar.O;
                }
            } else {
                if (f8cVar.Z == 0) {
                    f8cVar.Z = System.currentTimeMillis();
                }
                if (f8cVar.E == 2 && (fk3Var = f8cVar.x) != null) {
                    fk3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - f8cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (f8cVar.a0 != z) {
                    f8cVar.a0 = z;
                    if (f8cVar.E == 2) {
                        try {
                            f8cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        fk3 fk3Var4 = f8cVar.x;
                        if (fk3Var4 != null) {
                            fk3Var4.a(z);
                        }
                    }
                }
                if (f8cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (f8cVar.O.n3 / bm.M(72.0f));
                    s7c s7cVar3 = f8cVar.O;
                    s7cVar3.setViewsOffset(s7cVar3.n3 - ((i * 0.2f) * M));
                }
                fk3 fk3Var5 = f8cVar.x;
                if (fk3Var5 != null) {
                    fk3Var5.f(top2);
                    f8cVar.x.I = f8cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        s7cVar = f8cVar.O;
        if (s7cVar.n3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            s7cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (f8cVar.E != 0) {
        }
        return super.n0(i2, mj2Var, fg9Var);
    }

    @Override // tf9
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, fg9Var, i);
            return;
        }
        ta6 ta6Var = new ta6(recyclerView.getContext(), 0);
        ta6Var.a = i;
        v0(ta6Var);
    }
}
