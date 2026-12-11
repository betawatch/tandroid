// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bk3 extends pa6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ zl3 L;
    public final /* synthetic */ am3 M;

    public bk3(am3 am3Var, zl3 zl3Var) {
        this.M = am3Var;
        this.L = zl3Var;
    }

    @Override // pa6
    public final int Q0() {
        zl3 zl3Var = this.L;
        return (zl3Var.s == 0 && this.M.y3() && zl3Var.w == 2) ? 1 : 0;
    }

    @Override // pa6, kf9
    public final void a0(mj2 mj2Var, wf9 wf9Var) {
        boolean z = o21.a;
        try {
            super.a0(mj2Var, wf9Var);
        } catch (IndexOutOfBoundsException e) {
            lf4.g(e, true);
            am.f3(new ak3(this.L, (byte) 0));
        }
    }

    @Override // pa6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // kf9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        zl3 zl3Var = this.L;
        if (zl3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new el(this, zl3Var, (byte) 14));
            this.K.addListener(new ni2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(r63.f);
            this.K.start();
        }
    }

    @Override // pa6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.L.a.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (r4.J2(r6) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r11.C() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0185, code lost:
    
        if (r8.C() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x01d9, code lost:
    
        if (r8.C() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0259, code lost:
    
        if (r8 <= (-1)) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r11.C() == false) goto L37;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [bk3, kf9] */
    /* JADX WARN: Type inference failed for: r8v12, types: [bk3, kf9] */
    @Override // pa6, kf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, mj2 mj2Var, wf9 wf9Var) {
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
        ek3 ek3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        am3 am3Var = this.M;
        UndoView[] undoViewArr = am3Var.z0;
        zl3 zl3Var = this.L;
        wl3 wl3Var = zl3Var.a;
        int i6 = 0;
        if (!wl3Var.W1) {
            boolean z6 = wl3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && am3Var.U != 0.0f) {
                aVar7 = ((e) am3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) am3Var).actionBar;
                }
                float f4 = am3Var.U - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                am3Var.b5(zl3Var, f3);
                return super.n0(i6, mj2Var, wf9Var);
            }
            if (am3Var.L && am3Var.a3 == 0) {
                aVar5 = ((e) am3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) am3Var).actionBar;
                }
                z = true;
                int paddingTop = zl3Var.a.getPaddingTop();
                M = (z || am3Var.H3.c() || am3Var.S) ? paddingTop : paddingTop - am.M(81.0f);
                if (am3Var.S && zl3Var.s == 0 && !am3Var.n2 && am3Var.Y2 == 0) {
                    if (am3Var.a3 == 0) {
                        li7 messagesController = am3Var.getMessagesController();
                        messagesController.getClass();
                        if (uma.l1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.T.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (zl3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !am3Var.H3.c())) && i < 0) {
                                        zl3Var.a.setOverScrollMode(0);
                                        int K0 = zl3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = zl3Var.c.m(K0)) == null || m.getBottom() - M > am.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !am3Var.H3.c()) {
                                                    float f5 = am3Var.O;
                                                    wl3 wl3Var2 = zl3Var.a;
                                                    if (f5 == 0.0f) {
                                                        wl3Var2.setOverScrollMode(0);
                                                    } else {
                                                        wl3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = zl3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                zl3Var.a.setOverScrollMode(2);
                                                i4 = (int) gwb.B(top, 0.25f, 0.45f, i);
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
                                            if (zl3Var.s == 0) {
                                                viewOffset = ((int) zl3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                zl3Var.a.setViewsOffset(f2);
                                            }
                                            if (zl3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, mj2Var, wf9Var);
                                            if (n0 == 0) {
                                                am3Var.b5(zl3Var, am3Var.U - (am3Var.F0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = zl3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                fk3 fk3Var = zl3Var.d;
                                                if (((jm3) fk3Var.N.get(i2)).a == 0) {
                                                    if (!((jm3) fk3Var.N.get(i2)).f || fk3Var.K) {
                                                        M2 = am.M(uma.k1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = am.M(uma.k1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!am3Var.H3.c()) {
                                                aVar3 = ((e) am3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) am3Var).actionBar;
                                                }
                                                i8 -= am.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) zl3Var.b.c) != null || am3Var.F0.g()) && !am3Var.H3.c() && !am3Var.S)) {
                                                i8 += am.M(81.0f);
                                            }
                                            if ((((ValueAnimator) zl3Var.b.c) != null || am3Var.F0.g()) && !am3Var.H3.c() && !am3Var.S) {
                                                aVar = ((e) am3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) am3Var).actionBar;
                                                }
                                                i8 += am.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (zl3Var.s == 0 && zl3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) zl3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    zl3Var.a.setViewsOffset(f2);
                                                }
                                                if (zl3Var.s == 0 || zl3Var.w == 0 || !am3Var.y3() || am3Var.S) {
                                                    n0 = super.n0(i3, mj2Var, wf9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !am3Var.H3.c() && z5 && am3Var.w3 == 0.0f) {
                                                        am3Var.b5(zl3Var, am3Var.U - (am3Var.F0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, mj2Var, wf9Var);
                                                ek3 ek3Var2 = zl3Var.n;
                                                if (ek3Var2 != null) {
                                                    ek3Var2.a = n02;
                                                }
                                                int K02 = zl3Var.c.K0();
                                                View m4 = K02 == 0 ? zl3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < am.M(4.0f)) {
                                                    am3Var.f3 = 0L;
                                                    am3Var.h3 = false;
                                                    boolean z9 = zl3Var.w != 2;
                                                    zl3Var.w = (byte) 2;
                                                    if (z9 && am.D1()) {
                                                        am.j2(jh6.M0(2131754920, null));
                                                    }
                                                    ek3 ek3Var3 = zl3Var.n;
                                                    if (ek3Var3 != null) {
                                                        ValueAnimator valueAnimator = ek3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        xh3 xh3Var = ek3Var3.H;
                                                        if (xh3Var != null) {
                                                            xh3Var.removeCallbacks(ek3Var3.d0);
                                                        }
                                                        ek3Var3.x = 0.0f;
                                                        ek3Var3.y = false;
                                                        ek3Var3.e0 = false;
                                                        zl3Var.n.f(0.0f);
                                                        zl3Var.n.I = zl3Var.a;
                                                    }
                                                } else {
                                                    if (am3Var.f3 == 0) {
                                                        am3Var.f3 = System.currentTimeMillis();
                                                    }
                                                    if (zl3Var.w == 2 && (ek3Var = zl3Var.n) != null) {
                                                        ek3Var.g();
                                                    }
                                                    if (z5 && !am3Var.H3.c() && !am3Var.S) {
                                                        M += am.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - am3Var.f3 > 220;
                                                    if (am3Var.h3 != z10) {
                                                        am3Var.h3 = z10;
                                                        if (zl3Var.w == 2) {
                                                            try {
                                                                zl3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            ek3 ek3Var4 = zl3Var.n;
                                                            if (ek3Var4 != null) {
                                                                ek3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (zl3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        zl3Var.a.setViewsOffset(kq1.h(i, 0.2f, f - (zl3Var.a.getViewOffset() / am.M(72.0f)), zl3Var.a.getViewOffset()));
                                                    }
                                                    ek3 ek3Var5 = zl3Var.n;
                                                    if (ek3Var5 != null) {
                                                        ek3Var5.f(top2);
                                                        zl3Var.n.I = zl3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (zl3Var.w == 1 && n02 == 0 && i < 0 && z6 && !am3Var.H3.c() && z5 && am3Var.w3 == 0.0f) {
                                                    am3Var.b5(zl3Var, am3Var.U - (am.U1(0.2f, 0.5f, am3Var.F0.o0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (zl3Var.s == 0) {
                                    }
                                    if (zl3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, mj2Var, wf9Var);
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
                            zl3Var.a.setOverScrollMode(0);
                            int K03 = zl3Var.c.K0();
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
                zl3Var.a.setOverScrollMode(0);
                int K032 = zl3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = zl3Var.a.getPaddingTop();
            if (z) {
            }
            if (am3Var.S) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            zl3Var.a.setOverScrollMode(0);
            int K0322 = zl3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // kf9
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, wf9Var, i);
            return;
        }
        ra6 ra6Var = new ra6(recyclerView.getContext(), 0);
        ra6Var.a = i;
        v0(ra6Var);
    }
}
