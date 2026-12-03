// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t4c extends u86 {
    public boolean I;
    public final /* synthetic */ q5c J;

    public t4c(q5c q5cVar) {
        this.J = q5cVar;
    }

    @Override // u86, zc9
    public final void a0(dj2 dj2Var, ld9 ld9Var) {
        boolean z = d21.a;
        try {
            super.a0(dj2Var, ld9Var);
        } catch (IndexOutOfBoundsException e) {
            ue4.g(e, true);
            ol.d3(new cyb(this, (byte) 3));
        }
    }

    @Override // u86
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // u86
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // u86, zc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, dj2 dj2Var, ld9 ld9Var) {
        int i2;
        c5c c5cVar;
        vj3 vj3Var;
        float f;
        int i3;
        View m;
        q5c q5cVar = this.J;
        c5c c5cVar2 = q5cVar.O;
        boolean z = false;
        if (c5cVar2.W1) {
            return 0;
        }
        boolean z2 = c5cVar2.getScrollState() == 1;
        int paddingTop = q5cVar.O.getPaddingTop();
        if (i < 0 && q5cVar.y > 0 && q5cVar.E == 2) {
            q5cVar.O.setOverScrollMode(0);
            int K0 = q5cVar.G.K0();
            if (K0 == 0 && (m = q5cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= ol.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = q5cVar.G.m(K0);
                if (m2 != null) {
                    int h = cq1.h(K0, 1, ol.M(lka.k1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (h < Math.abs(i)) {
                        i2 = -h;
                    }
                }
            } else if (K0 == 0) {
                View m3 = q5cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                q5cVar.O.setOverScrollMode(2);
                i2 = (int) ttb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            c5cVar = q5cVar.O;
            if (c5cVar.m3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                c5cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (q5cVar.E != 0 || q5cVar.y <= 0) {
                return super.n0(i2, dj2Var, ld9Var);
            }
            int n0 = super.n0(i2, dj2Var, ld9Var);
            vj3 vj3Var2 = q5cVar.x;
            if (vj3Var2 != null) {
                vj3Var2.a = n0;
            }
            int K02 = q5cVar.G.K0();
            View m4 = K02 == 0 ? q5cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < ol.M(4.0f)) {
                q5cVar.Z = 0L;
                q5cVar.a0 = false;
                q5cVar.E = (byte) 2;
                vj3 vj3Var3 = q5cVar.x;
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
                    q5cVar.x.f(0.0f);
                    q5cVar.x.I = q5cVar.O;
                }
            } else {
                if (q5cVar.Z == 0) {
                    q5cVar.Z = System.currentTimeMillis();
                }
                if (q5cVar.E == 2 && (vj3Var = q5cVar.x) != null) {
                    vj3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - q5cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (q5cVar.a0 != z) {
                    q5cVar.a0 = z;
                    if (q5cVar.E == 2) {
                        try {
                            q5cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        vj3 vj3Var4 = q5cVar.x;
                        if (vj3Var4 != null) {
                            vj3Var4.a(z);
                        }
                    }
                }
                if (q5cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (q5cVar.O.m3 / ol.M(72.0f));
                    c5c c5cVar3 = q5cVar.O;
                    c5cVar3.setViewsOffset(c5cVar3.m3 - ((i * 0.2f) * M));
                }
                vj3 vj3Var5 = q5cVar.x;
                if (vj3Var5 != null) {
                    vj3Var5.f(top2);
                    q5cVar.x.I = q5cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        c5cVar = q5cVar.O;
        if (c5cVar.m3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            c5cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (q5cVar.E != 0) {
        }
        return super.n0(i2, dj2Var, ld9Var);
    }

    @Override // zc9
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, ld9Var, i);
            return;
        }
        w86 w86Var = new w86(recyclerView.getContext(), 0);
        w86Var.a = i;
        v0(w86Var);
    }
}
