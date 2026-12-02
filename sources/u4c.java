// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class u4c extends v86 {
    public boolean I;
    public final /* synthetic */ r5c J;

    public u4c(r5c r5cVar) {
        this.J = r5cVar;
    }

    @Override // v86, ad9
    public final void a0(dj2 dj2Var, md9 md9Var) {
        boolean z = d21.a;
        try {
            super.a0(dj2Var, md9Var);
        } catch (IndexOutOfBoundsException e) {
            ve4.g(e, true);
            ol.d3(new dyb(this, (byte) 3));
        }
    }

    @Override // v86
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // v86
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // v86, ad9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, dj2 dj2Var, md9 md9Var) {
        int i2;
        d5c d5cVar;
        vj3 vj3Var;
        float f;
        int i3;
        View m;
        r5c r5cVar = this.J;
        d5c d5cVar2 = r5cVar.O;
        boolean z = false;
        if (d5cVar2.W1) {
            return 0;
        }
        boolean z2 = d5cVar2.getScrollState() == 1;
        int paddingTop = r5cVar.O.getPaddingTop();
        if (i < 0 && r5cVar.y > 0 && r5cVar.E == 2) {
            r5cVar.O.setOverScrollMode(0);
            int K0 = r5cVar.G.K0();
            if (K0 == 0 && (m = r5cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= ol.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = r5cVar.G.m(K0);
                if (m2 != null) {
                    int h = cq1.h(K0, 1, ol.M(mka.k1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (h < Math.abs(i)) {
                        i2 = -h;
                    }
                }
            } else if (K0 == 0) {
                View m3 = r5cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                r5cVar.O.setOverScrollMode(2);
                i2 = (int) utb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            d5cVar = r5cVar.O;
            if (d5cVar.m3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                d5cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (r5cVar.E != 0 || r5cVar.y <= 0) {
                return super.n0(i2, dj2Var, md9Var);
            }
            int n0 = super.n0(i2, dj2Var, md9Var);
            vj3 vj3Var2 = r5cVar.x;
            if (vj3Var2 != null) {
                vj3Var2.a = n0;
            }
            int K02 = r5cVar.G.K0();
            View m4 = K02 == 0 ? r5cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < ol.M(4.0f)) {
                r5cVar.Z = 0L;
                r5cVar.a0 = false;
                r5cVar.E = (byte) 2;
                vj3 vj3Var3 = r5cVar.x;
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
                    r5cVar.x.f(0.0f);
                    r5cVar.x.I = r5cVar.O;
                }
            } else {
                if (r5cVar.Z == 0) {
                    r5cVar.Z = System.currentTimeMillis();
                }
                if (r5cVar.E == 2 && (vj3Var = r5cVar.x) != null) {
                    vj3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - r5cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (r5cVar.a0 != z) {
                    r5cVar.a0 = z;
                    if (r5cVar.E == 2) {
                        try {
                            r5cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        vj3 vj3Var4 = r5cVar.x;
                        if (vj3Var4 != null) {
                            vj3Var4.a(z);
                        }
                    }
                }
                if (r5cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (r5cVar.O.m3 / ol.M(72.0f));
                    d5c d5cVar3 = r5cVar.O;
                    d5cVar3.setViewsOffset(d5cVar3.m3 - ((i * 0.2f) * M));
                }
                vj3 vj3Var5 = r5cVar.x;
                if (vj3Var5 != null) {
                    vj3Var5.f(top2);
                    r5cVar.x.I = r5cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        d5cVar = r5cVar.O;
        if (d5cVar.m3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            d5cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (r5cVar.E != 0) {
        }
        return super.n0(i2, dj2Var, md9Var);
    }

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, md9Var, i);
            return;
        }
        x86 x86Var = new x86(recyclerView.getContext(), 0);
        x86Var.a = i;
        v0(x86Var);
    }
}
