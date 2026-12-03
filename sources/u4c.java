// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class u4c extends w86 {
    public boolean I;
    public final /* synthetic */ r5c J;

    public u4c(r5c r5cVar) {
        this.J = r5cVar;
    }

    @Override // w86, ad9
    public final void a0(ej2 ej2Var, md9 md9Var) {
        boolean z = e21.a;
        try {
            super.a0(ej2Var, md9Var);
        } catch (IndexOutOfBoundsException e) {
            ve4.g(e, true);
            pl.e3(new byb(this, (byte) 4));
        }
    }

    @Override // w86
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // w86
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // w86, ad9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, ej2 ej2Var, md9 md9Var) {
        int i2;
        d5c d5cVar;
        wj3 wj3Var;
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
                if (m.getBottom() - paddingTop <= pl.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = r5cVar.G.m(K0);
                if (m2 != null) {
                    int i4 = dq1.i(K0, 1, pl.M(mka.k1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = r5cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                r5cVar.O.setOverScrollMode(2);
                i2 = (int) zzb.z(top, 0.25f, 0.45f, i);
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
                return super.n0(i2, ej2Var, md9Var);
            }
            int n0 = super.n0(i2, ej2Var, md9Var);
            wj3 wj3Var2 = r5cVar.x;
            if (wj3Var2 != null) {
                wj3Var2.a = n0;
            }
            int K02 = r5cVar.G.K0();
            View m4 = K02 == 0 ? r5cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < pl.M(4.0f)) {
                r5cVar.Z = 0L;
                r5cVar.a0 = false;
                r5cVar.E = (byte) 2;
                wj3 wj3Var3 = r5cVar.x;
                if (wj3Var3 != null) {
                    ValueAnimator valueAnimator = wj3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    nh3 nh3Var = wj3Var3.H;
                    if (nh3Var != null) {
                        nh3Var.removeCallbacks(wj3Var3.d0);
                    }
                    wj3Var3.x = 0.0f;
                    wj3Var3.y = false;
                    wj3Var3.e0 = false;
                    r5cVar.x.f(0.0f);
                    r5cVar.x.I = r5cVar.O;
                }
            } else {
                if (r5cVar.Z == 0) {
                    r5cVar.Z = System.currentTimeMillis();
                }
                if (r5cVar.E == 2 && (wj3Var = r5cVar.x) != null) {
                    wj3Var.g();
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
                        wj3 wj3Var4 = r5cVar.x;
                        if (wj3Var4 != null) {
                            wj3Var4.a(z);
                        }
                    }
                }
                if (r5cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (r5cVar.O.m3 / pl.M(72.0f));
                    d5c d5cVar3 = r5cVar.O;
                    d5cVar3.setViewsOffset(d5cVar3.m3 - ((i * 0.2f) * M));
                }
                wj3 wj3Var5 = r5cVar.x;
                if (wj3Var5 != null) {
                    wj3Var5.f(top2);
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
        return super.n0(i2, ej2Var, md9Var);
    }

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, md9Var, i);
            return;
        }
        y86 y86Var = new y86(recyclerView.getContext(), 0);
        y86Var.a = i;
        v0(y86Var);
    }
}
