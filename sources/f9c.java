// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f9c extends ob6 {
    public boolean I;
    public final /* synthetic */ bac J;

    public f9c(bac bacVar) {
        this.J = bacVar;
    }

    @Override // ob6, qg9
    public final void a0(yj2 yj2Var, ch9 ch9Var) {
        boolean z = o21.a;
        try {
            super.a0(yj2Var, ch9Var);
        } catch (IndexOutOfBoundsException e) {
            cg4.g(e, true);
            bm.f3(new fub(this, (byte) 16));
        }
    }

    @Override // ob6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // ob6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // ob6, qg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, yj2 yj2Var, ch9 ch9Var) {
        int i2;
        o9c o9cVar;
        sk3 sk3Var;
        float f;
        int i3;
        View m;
        bac bacVar = this.J;
        o9c o9cVar2 = bacVar.O;
        boolean z = false;
        if (o9cVar2.W1) {
            return 0;
        }
        boolean z2 = o9cVar2.getScrollState() == 1;
        int paddingTop = bacVar.O.getPaddingTop();
        if (i < 0 && bacVar.y > 0 && bacVar.E == 2) {
            bacVar.O.setOverScrollMode(0);
            int K0 = bacVar.G.K0();
            if (K0 == 0 && (m = bacVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= bm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = bacVar.G.m(K0);
                if (m2 != null) {
                    int l = ds1.l(K0, 1, bm.M(hoa.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (l < Math.abs(i)) {
                        i2 = -l;
                    }
                }
            } else if (K0 == 0) {
                View m3 = bacVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                bacVar.O.setOverScrollMode(2);
                i2 = (int) l4c.z(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            o9cVar = bacVar.O;
            if (o9cVar.n3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                o9cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (bacVar.E != 0 || bacVar.y <= 0) {
                return super.n0(i2, yj2Var, ch9Var);
            }
            int n0 = super.n0(i2, yj2Var, ch9Var);
            sk3 sk3Var2 = bacVar.x;
            if (sk3Var2 != null) {
                sk3Var2.a = n0;
            }
            int K02 = bacVar.G.K0();
            View m4 = K02 == 0 ? bacVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < bm.M(4.0f)) {
                bacVar.Z = 0L;
                bacVar.a0 = false;
                bacVar.E = (byte) 2;
                sk3 sk3Var3 = bacVar.x;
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
                    bacVar.x.f(0.0f);
                    bacVar.x.I = bacVar.O;
                }
            } else {
                if (bacVar.Z == 0) {
                    bacVar.Z = System.currentTimeMillis();
                }
                if (bacVar.E == 2 && (sk3Var = bacVar.x) != null) {
                    sk3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - bacVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (bacVar.a0 != z) {
                    bacVar.a0 = z;
                    if (bacVar.E == 2) {
                        try {
                            bacVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        sk3 sk3Var4 = bacVar.x;
                        if (sk3Var4 != null) {
                            sk3Var4.a(z);
                        }
                    }
                }
                if (bacVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (bacVar.O.n3 / bm.M(72.0f));
                    o9c o9cVar3 = bacVar.O;
                    o9cVar3.setViewsOffset(o9cVar3.n3 - ((i * 0.2f) * M));
                }
                sk3 sk3Var5 = bacVar.x;
                if (sk3Var5 != null) {
                    sk3Var5.f(top2);
                    bacVar.x.I = bacVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        o9cVar = bacVar.O;
        if (o9cVar.n3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            o9cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (bacVar.E != 0) {
        }
        return super.n0(i2, yj2Var, ch9Var);
    }

    @Override // qg9
    public final void u0(RecyclerView recyclerView, ch9 ch9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, ch9Var, i);
            return;
        }
        qb6 qb6Var = new qb6(recyclerView.getContext(), 0);
        qb6Var.a = i;
        v0(qb6Var);
    }
}
