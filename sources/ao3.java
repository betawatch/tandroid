// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ao3 extends xh6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ yp3 L;
    public final /* synthetic */ zp3 M;

    public ao3(zp3 zp3Var, yp3 yp3Var) {
        this.M = zp3Var;
        this.L = yp3Var;
    }

    @Override // xh6
    public final int Q0() {
        yp3 yp3Var = this.L;
        return (yp3Var.s == 0 && this.M.F3() && yp3Var.w == 2) ? 1 : 0;
    }

    @Override // xh6, ap9
    public final void a0(vl2 vl2Var, mp9 mp9Var) {
        boolean z = a41.a;
        try {
            super.a0(vl2Var, mp9Var);
        } catch (IndexOutOfBoundsException e) {
            mk4.g(e, true);
            an.h3(new zn3(this.L, (byte) 0));
        }
    }

    @Override // xh6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // ap9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        yp3 yp3Var = this.L;
        if (yp3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new em(this, yp3Var, (byte) 14));
            this.K.addListener(new qi2((Object) this, (byte) 12));
            this.K.setDuration(200L);
            this.K.setInterpolator(d93.f);
            this.K.start();
        }
    }

    @Override // xh6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.L.a.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (r4.Q2(r6) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r11.D() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0185, code lost:
    
        if (r8.D() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x01d9, code lost:
    
        if (r8.D() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0259, code lost:
    
        if (r8 <= (-1)) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r11.D() == false) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x028f  */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r5v4, types: [ao3, ap9] */
    /* JADX WARN: Type inference failed for: r8v12, types: [ao3, ap9] */
    @Override // xh6, ap9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, vl2 vl2Var, mp9 mp9Var) {
        boolean z;
        int M;
        ?? r20;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        float f;
        int i3;
        int i4;
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int i5;
        int M2;
        View m;
        int n0;
        do3 do3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        zp3 zp3Var = this.M;
        UndoView[] undoViewArr = zp3Var.C0;
        yp3 yp3Var = this.L;
        vp3 vp3Var = yp3Var.a;
        int i6 = 0;
        if (!vp3Var.Z1) {
            boolean z6 = vp3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && zp3Var.X != 0.0f) {
                aVar7 = ((e) zp3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) zp3Var).actionBar;
                }
                float f4 = zp3Var.X - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                zp3Var.i5(yp3Var, f3);
                return super.n0(i6, vl2Var, mp9Var);
            }
            if (zp3Var.O && zp3Var.d3 == 0) {
                aVar5 = ((e) zp3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) zp3Var).actionBar;
                }
                z = true;
                int paddingTop = yp3Var.a.getPaddingTop();
                M = (z || zp3Var.K3.c() || zp3Var.V) ? paddingTop : paddingTop - an.M(81.0f);
                if (zp3Var.V && yp3Var.s == 0 && !zp3Var.q2 && zp3Var.b3 == 0) {
                    if (zp3Var.d3 == 0) {
                        kq7 messagesController = zp3Var.getMessagesController();
                        messagesController.getClass();
                        if (pxa.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.W.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (yp3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !zp3Var.K3.c())) && i < 0) {
                                        yp3Var.a.setOverScrollMode(0);
                                        int K0 = yp3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = yp3Var.c.m(K0)) == null || m.getBottom() - M > an.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !zp3Var.K3.c()) {
                                                    float f5 = zp3Var.R;
                                                    vp3 vp3Var2 = yp3Var.a;
                                                    if (f5 == 0.0f) {
                                                        vp3Var2.setOverScrollMode(0);
                                                    } else {
                                                        vp3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = yp3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                yp3Var.a.setOverScrollMode(2);
                                                i4 = (int) ayb.B(top, 0.25f, 0.45f, i);
                                                if (i4 > -1) {
                                                    i4 = -1;
                                                }
                                                UndoView undoView = undoViewArr[0];
                                                if (undoView != null && undoView.getVisibility() == 0) {
                                                    boolean z8 = z4;
                                                    undoViewArr[0].d(z8 ? 1 : 0, z8);
                                                }
                                            }
                                            i3 = i4;
                                            if (yp3Var.s == 0) {
                                                viewOffset = ((int) yp3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                yp3Var.a.setViewsOffset(f2);
                                            }
                                            if (yp3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, vl2Var, mp9Var);
                                            if (n0 == 0) {
                                                zp3Var.i5(yp3Var, zp3Var.X - (zp3Var.I0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = yp3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                eo3 eo3Var = yp3Var.d;
                                                if (((iq3) eo3Var.Q.get(i2)).a == 0) {
                                                    if (!((iq3) eo3Var.Q.get(i2)).f || eo3Var.N) {
                                                        M2 = an.M(pxa.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = an.M(pxa.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!zp3Var.K3.c()) {
                                                aVar3 = ((e) zp3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) zp3Var).actionBar;
                                                }
                                                i8 -= an.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) yp3Var.b.c) != null || zp3Var.I0.g()) && !zp3Var.K3.c() && !zp3Var.V)) {
                                                i8 += an.M(81.0f);
                                            }
                                            if ((((ValueAnimator) yp3Var.b.c) != null || zp3Var.I0.g()) && !zp3Var.K3.c() && !zp3Var.V) {
                                                aVar = ((e) zp3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) zp3Var).actionBar;
                                                }
                                                i8 += an.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (yp3Var.s == 0 && yp3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) yp3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    yp3Var.a.setViewsOffset(f2);
                                                }
                                                if (yp3Var.s == 0 || yp3Var.w == 0 || !zp3Var.F3() || zp3Var.V) {
                                                    n0 = super.n0(i3, vl2Var, mp9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !zp3Var.K3.c() && z5 && zp3Var.z3 == 0.0f) {
                                                        zp3Var.i5(yp3Var, zp3Var.X - (zp3Var.I0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, vl2Var, mp9Var);
                                                do3 do3Var2 = yp3Var.n;
                                                if (do3Var2 != null) {
                                                    do3Var2.a = n02;
                                                }
                                                int K02 = yp3Var.c.K0();
                                                View m4 = K02 == 0 ? yp3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < an.M(4.0f)) {
                                                    zp3Var.i3 = 0L;
                                                    zp3Var.k3 = false;
                                                    boolean z9 = yp3Var.w != 2;
                                                    yp3Var.w = (byte) 2;
                                                    if (z9 && an.E1()) {
                                                        an.k2(qo6.M0(2131754920, null));
                                                    }
                                                    do3 do3Var3 = yp3Var.n;
                                                    if (do3Var3 != null) {
                                                        ValueAnimator valueAnimator = do3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        vl3 vl3Var = do3Var3.H;
                                                        if (vl3Var != null) {
                                                            vl3Var.removeCallbacks(do3Var3.d0);
                                                        }
                                                        do3Var3.x = 0.0f;
                                                        do3Var3.y = false;
                                                        do3Var3.e0 = false;
                                                        yp3Var.n.f(0.0f);
                                                        yp3Var.n.I = yp3Var.a;
                                                    }
                                                } else {
                                                    if (zp3Var.i3 == 0) {
                                                        zp3Var.i3 = System.currentTimeMillis();
                                                    }
                                                    if (yp3Var.w == 2 && (do3Var = yp3Var.n) != null) {
                                                        do3Var.g();
                                                    }
                                                    if (z5 && !zp3Var.K3.c() && !zp3Var.V) {
                                                        M += an.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - zp3Var.i3 > 220;
                                                    if (zp3Var.k3 != z10) {
                                                        zp3Var.k3 = z10;
                                                        if (yp3Var.w == 2) {
                                                            try {
                                                                yp3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            do3 do3Var4 = yp3Var.n;
                                                            if (do3Var4 != null) {
                                                                do3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (yp3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        yp3Var.a.setViewsOffset(xr1.f(i, 0.2f, f - (yp3Var.a.getViewOffset() / an.M(72.0f)), yp3Var.a.getViewOffset()));
                                                    }
                                                    do3 do3Var5 = yp3Var.n;
                                                    if (do3Var5 != null) {
                                                        do3Var5.f(top2);
                                                        yp3Var.n.I = yp3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (yp3Var.w == 1 && n02 == 0 && i < 0 && z6 && !zp3Var.K3.c() && z5 && zp3Var.z3 == 0.0f) {
                                                    zp3Var.i5(yp3Var, zp3Var.X - (an.V1(0.2f, 0.5f, zp3Var.I0.r0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (yp3Var.s == 0) {
                                    }
                                    if (yp3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, vl2Var, mp9Var);
                                    if (n0 == 0) {
                                    }
                                    return n0;
                                }
                            }
                            i2 = 0;
                            z5 = z2;
                            z4 = z3;
                            if (i2 == 0) {
                            }
                            yp3Var.a.setOverScrollMode(0);
                            int K03 = yp3Var.c.K0();
                            f = 1.0f;
                            if (K03 == 0) {
                            }
                            if (!z6) {
                            }
                        }
                    }
                    r20 = 1;
                } else {
                    r20 = 1;
                }
                z2 = z;
                z3 = r20;
                i2 = 0;
                z5 = z2;
                z4 = z3;
                if (i2 == 0) {
                }
                yp3Var.a.setOverScrollMode(0);
                int K032 = yp3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = yp3Var.a.getPaddingTop();
            if (z) {
            }
            if (zp3Var.V) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            yp3Var.a.setOverScrollMode(0);
            int K0322 = yp3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // ap9
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, mp9Var, i);
            return;
        }
        zh6 zh6Var = new zh6(recyclerView.getContext(), 0);
        zh6Var.a = i;
        v0(zh6Var);
    }
}
