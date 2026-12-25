// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fo3 extends bi6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ dq3 L;
    public final /* synthetic */ eq3 M;

    public fo3(eq3 eq3Var, dq3 dq3Var) {
        this.M = eq3Var;
        this.L = dq3Var;
    }

    @Override // bi6
    public final int Q0() {
        dq3 dq3Var = this.L;
        return (dq3Var.s == 0 && this.M.F3() && dq3Var.w == 2) ? 1 : 0;
    }

    @Override // bi6, go9
    public final void a0(cm2 cm2Var, so9 so9Var) {
        boolean z = e41.a;
        try {
            super.a0(cm2Var, so9Var);
        } catch (IndexOutOfBoundsException e) {
            rk4.g(e, true);
            cn.g3(new eo3(this.L, (byte) 0));
        }
    }

    @Override // bi6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // go9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        dq3 dq3Var = this.L;
        if (dq3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new gm(this, dq3Var, (byte) 14));
            this.K.addListener(new xi2((Object) this, (byte) 12));
            this.K.setDuration(200L);
            this.K.setInterpolator(k93.f);
            this.K.start();
        }
    }

    @Override // bi6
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
    
        if (r11.E() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0185, code lost:
    
        if (r8.E() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x01d9, code lost:
    
        if (r8.E() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0259, code lost:
    
        if (r8 <= (-1)) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r11.E() == false) goto L37;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [fo3, go9] */
    /* JADX WARN: Type inference failed for: r8v12, types: [fo3, go9] */
    @Override // bi6, go9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, cm2 cm2Var, so9 so9Var) {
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
        io3 io3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        eq3 eq3Var = this.M;
        UndoView[] undoViewArr = eq3Var.C0;
        dq3 dq3Var = this.L;
        aq3 aq3Var = dq3Var.a;
        int i6 = 0;
        if (!aq3Var.Z1) {
            boolean z6 = aq3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && eq3Var.X != 0.0f) {
                aVar7 = ((e) eq3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) eq3Var).actionBar;
                }
                float f4 = eq3Var.X - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                eq3Var.i5(dq3Var, f3);
                return super.n0(i6, cm2Var, so9Var);
            }
            if (eq3Var.O && eq3Var.d3 == 0) {
                aVar5 = ((e) eq3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) eq3Var).actionBar;
                }
                z = true;
                int paddingTop = dq3Var.a.getPaddingTop();
                M = (z || eq3Var.K3.c() || eq3Var.V) ? paddingTop : paddingTop - cn.M(81.0f);
                if (eq3Var.V && dq3Var.s == 0 && !eq3Var.q2 && eq3Var.b3 == 0) {
                    if (eq3Var.d3 == 0) {
                        cq7 messagesController = eq3Var.getMessagesController();
                        messagesController.getClass();
                        if (xwa.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.W.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (dq3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !eq3Var.K3.c())) && i < 0) {
                                        dq3Var.a.setOverScrollMode(0);
                                        int K0 = dq3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = dq3Var.c.m(K0)) == null || m.getBottom() - M > cn.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !eq3Var.K3.c()) {
                                                    float f5 = eq3Var.R;
                                                    aq3 aq3Var2 = dq3Var.a;
                                                    if (f5 == 0.0f) {
                                                        aq3Var2.setOverScrollMode(0);
                                                    } else {
                                                        aq3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = dq3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                dq3Var.a.setOverScrollMode(2);
                                                i4 = (int) bxb.B(top, 0.25f, 0.45f, i);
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
                                            if (dq3Var.s == 0) {
                                                viewOffset = ((int) dq3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                dq3Var.a.setViewsOffset(f2);
                                            }
                                            if (dq3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, cm2Var, so9Var);
                                            if (n0 == 0) {
                                                eq3Var.i5(dq3Var, eq3Var.X - (eq3Var.I0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = dq3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                jo3 jo3Var = dq3Var.d;
                                                if (((nq3) jo3Var.Q.get(i2)).a == 0) {
                                                    if (!((nq3) jo3Var.Q.get(i2)).f || jo3Var.N) {
                                                        M2 = cn.M(xwa.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = cn.M(xwa.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!eq3Var.K3.c()) {
                                                aVar3 = ((e) eq3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) eq3Var).actionBar;
                                                }
                                                i8 -= cn.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) dq3Var.b.c) != null || eq3Var.I0.g()) && !eq3Var.K3.c() && !eq3Var.V)) {
                                                i8 += cn.M(81.0f);
                                            }
                                            if ((((ValueAnimator) dq3Var.b.c) != null || eq3Var.I0.g()) && !eq3Var.K3.c() && !eq3Var.V) {
                                                aVar = ((e) eq3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) eq3Var).actionBar;
                                                }
                                                i8 += cn.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (dq3Var.s == 0 && dq3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) dq3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    dq3Var.a.setViewsOffset(f2);
                                                }
                                                if (dq3Var.s == 0 || dq3Var.w == 0 || !eq3Var.F3() || eq3Var.V) {
                                                    n0 = super.n0(i3, cm2Var, so9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !eq3Var.K3.c() && z5 && eq3Var.z3 == 0.0f) {
                                                        eq3Var.i5(dq3Var, eq3Var.X - (eq3Var.I0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, cm2Var, so9Var);
                                                io3 io3Var2 = dq3Var.n;
                                                if (io3Var2 != null) {
                                                    io3Var2.a = n02;
                                                }
                                                int K02 = dq3Var.c.K0();
                                                View m4 = K02 == 0 ? dq3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < cn.M(4.0f)) {
                                                    eq3Var.i3 = 0L;
                                                    eq3Var.k3 = false;
                                                    boolean z9 = dq3Var.w != 2;
                                                    dq3Var.w = (byte) 2;
                                                    if (z9 && cn.E1()) {
                                                        cn.k2(uo6.M0(2131754920, null));
                                                    }
                                                    io3 io3Var3 = dq3Var.n;
                                                    if (io3Var3 != null) {
                                                        ValueAnimator valueAnimator = io3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        am3 am3Var = io3Var3.H;
                                                        if (am3Var != null) {
                                                            am3Var.removeCallbacks(io3Var3.d0);
                                                        }
                                                        io3Var3.x = 0.0f;
                                                        io3Var3.y = false;
                                                        io3Var3.e0 = false;
                                                        dq3Var.n.f(0.0f);
                                                        dq3Var.n.I = dq3Var.a;
                                                    }
                                                } else {
                                                    if (eq3Var.i3 == 0) {
                                                        eq3Var.i3 = System.currentTimeMillis();
                                                    }
                                                    if (dq3Var.w == 2 && (io3Var = dq3Var.n) != null) {
                                                        io3Var.g();
                                                    }
                                                    if (z5 && !eq3Var.K3.c() && !eq3Var.V) {
                                                        M += cn.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - eq3Var.i3 > 220;
                                                    if (eq3Var.k3 != z10) {
                                                        eq3Var.k3 = z10;
                                                        if (dq3Var.w == 2) {
                                                            try {
                                                                dq3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            io3 io3Var4 = dq3Var.n;
                                                            if (io3Var4 != null) {
                                                                io3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (dq3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        dq3Var.a.setViewsOffset(bs1.f(i, 0.2f, f - (dq3Var.a.getViewOffset() / cn.M(72.0f)), dq3Var.a.getViewOffset()));
                                                    }
                                                    io3 io3Var5 = dq3Var.n;
                                                    if (io3Var5 != null) {
                                                        io3Var5.f(top2);
                                                        dq3Var.n.I = dq3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (dq3Var.w == 1 && n02 == 0 && i < 0 && z6 && !eq3Var.K3.c() && z5 && eq3Var.z3 == 0.0f) {
                                                    eq3Var.i5(dq3Var, eq3Var.X - (cn.V1(0.2f, 0.5f, eq3Var.I0.r0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (dq3Var.s == 0) {
                                    }
                                    if (dq3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, cm2Var, so9Var);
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
                            dq3Var.a.setOverScrollMode(0);
                            int K03 = dq3Var.c.K0();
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
                dq3Var.a.setOverScrollMode(0);
                int K032 = dq3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = dq3Var.a.getPaddingTop();
            if (z) {
            }
            if (eq3Var.V) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            dq3Var.a.setOverScrollMode(0);
            int K0322 = dq3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // go9
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, so9Var, i);
            return;
        }
        di6 di6Var = new di6(recyclerView.getContext(), 0);
        di6Var.a = i;
        v0(di6Var);
    }
}
