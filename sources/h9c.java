// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h9c extends qb6 {
    public boolean I;
    public final /* synthetic */ dac J;

    public h9c(dac dacVar) {
        this.J = dacVar;
    }

    @Override // qb6, sg9
    public final void a0(yj2 yj2Var, eh9 eh9Var) {
        boolean z = o21.a;
        try {
            super.a0(yj2Var, eh9Var);
        } catch (IndexOutOfBoundsException e) {
            cg4.g(e, true);
            bm.f3(new wrb(this, (byte) 17));
        }
    }

    @Override // qb6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // qb6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // qb6, sg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, yj2 yj2Var, eh9 eh9Var) {
        int i2;
        q9c q9cVar;
        sk3 sk3Var;
        float f;
        int i3;
        View m;
        dac dacVar = this.J;
        q9c q9cVar2 = dacVar.O;
        boolean z = false;
        if (q9cVar2.W1) {
            return 0;
        }
        boolean z2 = q9cVar2.getScrollState() == 1;
        int paddingTop = dacVar.O.getPaddingTop();
        if (i < 0 && dacVar.y > 0 && dacVar.E == 2) {
            dacVar.O.setOverScrollMode(0);
            int K0 = dacVar.G.K0();
            if (K0 == 0 && (m = dacVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= bm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = dacVar.G.m(K0);
                if (m2 != null) {
                    int l = ds1.l(K0, 1, bm.M(joa.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (l < Math.abs(i)) {
                        i2 = -l;
                    }
                }
            } else if (K0 == 0) {
                View m3 = dacVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                dacVar.O.setOverScrollMode(2);
                i2 = (int) n4c.z(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            q9cVar = dacVar.O;
            if (q9cVar.n3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                q9cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (dacVar.E != 0 || dacVar.y <= 0) {
                return super.n0(i2, yj2Var, eh9Var);
            }
            int n0 = super.n0(i2, yj2Var, eh9Var);
            sk3 sk3Var2 = dacVar.x;
            if (sk3Var2 != null) {
                sk3Var2.a = n0;
            }
            int K02 = dacVar.G.K0();
            View m4 = K02 == 0 ? dacVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < bm.M(4.0f)) {
                dacVar.Z = 0L;
                dacVar.a0 = false;
                dacVar.E = (byte) 2;
                sk3 sk3Var3 = dacVar.x;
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
                    dacVar.x.f(0.0f);
                    dacVar.x.I = dacVar.O;
                }
            } else {
                if (dacVar.Z == 0) {
                    dacVar.Z = System.currentTimeMillis();
                }
                if (dacVar.E == 2 && (sk3Var = dacVar.x) != null) {
                    sk3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - dacVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (dacVar.a0 != z) {
                    dacVar.a0 = z;
                    if (dacVar.E == 2) {
                        try {
                            dacVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        sk3 sk3Var4 = dacVar.x;
                        if (sk3Var4 != null) {
                            sk3Var4.a(z);
                        }
                    }
                }
                if (dacVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (dacVar.O.n3 / bm.M(72.0f));
                    q9c q9cVar3 = dacVar.O;
                    q9cVar3.setViewsOffset(q9cVar3.n3 - ((i * 0.2f) * M));
                }
                sk3 sk3Var5 = dacVar.x;
                if (sk3Var5 != null) {
                    sk3Var5.f(top2);
                    dacVar.x.I = dacVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        q9cVar = dacVar.O;
        if (q9cVar.n3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            q9cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (dacVar.E != 0) {
        }
        return super.n0(i2, yj2Var, eh9Var);
    }

    @Override // sg9
    public final void u0(RecyclerView recyclerView, eh9 eh9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, eh9Var, i);
            return;
        }
        sb6 sb6Var = new sb6(recyclerView.getContext(), 0);
        sb6Var.a = i;
        v0(sb6Var);
    }
}
