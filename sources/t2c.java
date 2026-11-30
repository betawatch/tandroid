// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t2c extends e76 {
    public boolean I;
    public final /* synthetic */ r3c J;

    public t2c(r3c r3cVar) {
        this.J = r3cVar;
    }

    @Override // e76, fb9
    public final void a0(xh2 xh2Var, rb9 rb9Var) {
        boolean z = g11.a;
        try {
            super.a0(xh2Var, rb9Var);
        } catch (IndexOutOfBoundsException e) {
            ed4.g(e, true);
            hl.d3(new y1c(this, (byte) 1));
        }
    }

    @Override // e76
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // e76
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // e76, fb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, xh2 xh2Var, rb9 rb9Var) {
        int i2;
        c3c c3cVar;
        ji3 ji3Var;
        float f;
        int i3;
        View m;
        r3c r3cVar = this.J;
        c3c c3cVar2 = r3cVar.O;
        boolean z = false;
        if (c3cVar2.W1) {
            return 0;
        }
        boolean z2 = c3cVar2.getScrollState() == 1;
        int paddingTop = r3cVar.O.getPaddingTop();
        if (i < 0 && r3cVar.y > 0 && r3cVar.E == 2) {
            r3cVar.O.setOverScrollMode(0);
            int K0 = r3cVar.G.K0();
            if (K0 == 0 && (m = r3cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= hl.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = r3cVar.G.m(K0);
                if (m2 != null) {
                    int h = dp1.h(K0, 1, hl.M(qia.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (h < Math.abs(i)) {
                        i2 = -h;
                    }
                }
            } else if (K0 == 0) {
                View m3 = r3cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                r3cVar.O.setOverScrollMode(2);
                i2 = (int) irb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            c3cVar = r3cVar.O;
            if (c3cVar.m3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                c3cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (r3cVar.E != 0 || r3cVar.y <= 0) {
                return super.n0(i2, xh2Var, rb9Var);
            }
            int n0 = super.n0(i2, xh2Var, rb9Var);
            ji3 ji3Var2 = r3cVar.x;
            if (ji3Var2 != null) {
                ji3Var2.a = n0;
            }
            int K02 = r3cVar.G.K0();
            View m4 = K02 == 0 ? r3cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < hl.M(4.0f)) {
                r3cVar.Z = 0L;
                r3cVar.a0 = false;
                r3cVar.E = (byte) 2;
                ji3 ji3Var3 = r3cVar.x;
                if (ji3Var3 != null) {
                    ValueAnimator valueAnimator = ji3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ag3 ag3Var = ji3Var3.H;
                    if (ag3Var != null) {
                        ag3Var.removeCallbacks(ji3Var3.d0);
                    }
                    ji3Var3.x = 0.0f;
                    ji3Var3.y = false;
                    ji3Var3.e0 = false;
                    r3cVar.x.f(0.0f);
                    r3cVar.x.I = r3cVar.O;
                }
            } else {
                if (r3cVar.Z == 0) {
                    r3cVar.Z = System.currentTimeMillis();
                }
                if (r3cVar.E == 2 && (ji3Var = r3cVar.x) != null) {
                    ji3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - r3cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (r3cVar.a0 != z) {
                    r3cVar.a0 = z;
                    if (r3cVar.E == 2) {
                        try {
                            r3cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        ji3 ji3Var4 = r3cVar.x;
                        if (ji3Var4 != null) {
                            ji3Var4.a(z);
                        }
                    }
                }
                if (r3cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (r3cVar.O.m3 / hl.M(72.0f));
                    c3c c3cVar3 = r3cVar.O;
                    c3cVar3.setViewsOffset(c3cVar3.m3 - ((i * 0.2f) * M));
                }
                ji3 ji3Var5 = r3cVar.x;
                if (ji3Var5 != null) {
                    ji3Var5.f(top2);
                    r3cVar.x.I = r3cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        c3cVar = r3cVar.O;
        if (c3cVar.m3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            c3cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (r3cVar.E != 0) {
        }
        return super.n0(i2, xh2Var, rb9Var);
    }

    @Override // fb9
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, rb9Var, i);
            return;
        }
        g76 g76Var = new g76(recyclerView.getContext(), 0);
        g76Var.a = i;
        v0(g76Var);
    }
}
