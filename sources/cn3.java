// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cn3 extends ug6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ ap3 L;
    public final /* synthetic */ bp3 M;

    public cn3(bp3 bp3Var, ap3 ap3Var) {
        this.M = bp3Var;
        this.L = ap3Var;
    }

    @Override // ug6
    public final int Q0() {
        ap3 ap3Var = this.L;
        return (ap3Var.s == 0 && this.M.F3() && ap3Var.w == 2) ? 1 : 0;
    }

    @Override // ug6, nn9
    public final void a0(bl2 bl2Var, zn9 zn9Var) {
        boolean z = g31.a;
        try {
            super.a0(bl2Var, zn9Var);
        } catch (IndexOutOfBoundsException e) {
            pj4.g(e, true);
            cm.f3(new bn3(this.L, (byte) 0));
        }
    }

    @Override // ug6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // nn9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        ap3 ap3Var = this.L;
        if (ap3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new gl(this, ap3Var, (byte) 14));
            this.K.addListener(new bk2(this, (byte) 10));
            this.K.setDuration(200L);
            this.K.setInterpolator(i83.f);
            this.K.start();
        }
    }

    @Override // ug6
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
    
        if (r11.B() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0185, code lost:
    
        if (r8.B() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x01d9, code lost:
    
        if (r8.B() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0259, code lost:
    
        if (r8 <= (-1)) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r11.B() == false) goto L37;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [cn3, nn9] */
    /* JADX WARN: Type inference failed for: r8v12, types: [cn3, nn9] */
    @Override // ug6, nn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, bl2 bl2Var, zn9 zn9Var) {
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
        fn3 fn3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        bp3 bp3Var = this.M;
        UndoView[] undoViewArr = bp3Var.C0;
        ap3 ap3Var = this.L;
        xo3 xo3Var = ap3Var.a;
        int i6 = 0;
        if (!xo3Var.Z1) {
            boolean z6 = xo3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && bp3Var.X != 0.0f) {
                aVar7 = ((e) bp3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) bp3Var).actionBar;
                }
                float f4 = bp3Var.X - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                bp3Var.i5(ap3Var, f3);
                return super.n0(i6, bl2Var, zn9Var);
            }
            if (bp3Var.O && bp3Var.d3 == 0) {
                aVar5 = ((e) bp3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) bp3Var).actionBar;
                }
                z = true;
                int paddingTop = ap3Var.a.getPaddingTop();
                M = (z || bp3Var.K3.c() || bp3Var.V) ? paddingTop : paddingTop - cm.M(81.0f);
                if (bp3Var.V && ap3Var.s == 0 && !bp3Var.q2 && bp3Var.b3 == 0) {
                    if (bp3Var.d3 == 0) {
                        ep7 messagesController = bp3Var.getMessagesController();
                        messagesController.getClass();
                        if (hwa.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.W.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (ap3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !bp3Var.K3.c())) && i < 0) {
                                        ap3Var.a.setOverScrollMode(0);
                                        int K0 = ap3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = ap3Var.c.m(K0)) == null || m.getBottom() - M > cm.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !bp3Var.K3.c()) {
                                                    float f5 = bp3Var.R;
                                                    xo3 xo3Var2 = ap3Var.a;
                                                    if (f5 == 0.0f) {
                                                        xo3Var2.setOverScrollMode(0);
                                                    } else {
                                                        xo3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = ap3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                ap3Var.a.setOverScrollMode(2);
                                                i4 = (int) cyb.B(top, 0.25f, 0.45f, i);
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
                                            if (ap3Var.s == 0) {
                                                viewOffset = ((int) ap3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                ap3Var.a.setViewsOffset(f2);
                                            }
                                            if (ap3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, bl2Var, zn9Var);
                                            if (n0 == 0) {
                                                bp3Var.i5(ap3Var, bp3Var.X - (bp3Var.I0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = ap3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                gn3 gn3Var = ap3Var.d;
                                                if (((kp3) gn3Var.Q.get(i2)).a == 0) {
                                                    if (!((kp3) gn3Var.Q.get(i2)).f || gn3Var.N) {
                                                        M2 = cm.M(hwa.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = cm.M(hwa.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!bp3Var.K3.c()) {
                                                aVar3 = ((e) bp3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) bp3Var).actionBar;
                                                }
                                                i8 -= cm.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) ap3Var.b.c) != null || bp3Var.I0.g()) && !bp3Var.K3.c() && !bp3Var.V)) {
                                                i8 += cm.M(81.0f);
                                            }
                                            if ((((ValueAnimator) ap3Var.b.c) != null || bp3Var.I0.g()) && !bp3Var.K3.c() && !bp3Var.V) {
                                                aVar = ((e) bp3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) bp3Var).actionBar;
                                                }
                                                i8 += cm.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (ap3Var.s == 0 && ap3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) ap3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    ap3Var.a.setViewsOffset(f2);
                                                }
                                                if (ap3Var.s == 0 || ap3Var.w == 0 || !bp3Var.F3() || bp3Var.V) {
                                                    n0 = super.n0(i3, bl2Var, zn9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !bp3Var.K3.c() && z5 && bp3Var.z3 == 0.0f) {
                                                        bp3Var.i5(ap3Var, bp3Var.X - (bp3Var.I0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, bl2Var, zn9Var);
                                                fn3 fn3Var2 = ap3Var.n;
                                                if (fn3Var2 != null) {
                                                    fn3Var2.a = n02;
                                                }
                                                int K02 = ap3Var.c.K0();
                                                View m4 = K02 == 0 ? ap3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < cm.M(4.0f)) {
                                                    bp3Var.i3 = 0L;
                                                    bp3Var.k3 = false;
                                                    boolean z9 = ap3Var.w != 2;
                                                    ap3Var.w = (byte) 2;
                                                    if (z9 && cm.D1()) {
                                                        cm.j2(on6.M0(2131754920, null));
                                                    }
                                                    fn3 fn3Var3 = ap3Var.n;
                                                    if (fn3Var3 != null) {
                                                        ValueAnimator valueAnimator = fn3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        yk3 yk3Var = fn3Var3.H;
                                                        if (yk3Var != null) {
                                                            yk3Var.removeCallbacks(fn3Var3.d0);
                                                        }
                                                        fn3Var3.x = 0.0f;
                                                        fn3Var3.y = false;
                                                        fn3Var3.e0 = false;
                                                        ap3Var.n.f(0.0f);
                                                        ap3Var.n.I = ap3Var.a;
                                                    }
                                                } else {
                                                    if (bp3Var.i3 == 0) {
                                                        bp3Var.i3 = System.currentTimeMillis();
                                                    }
                                                    if (ap3Var.w == 2 && (fn3Var = ap3Var.n) != null) {
                                                        fn3Var.g();
                                                    }
                                                    if (z5 && !bp3Var.K3.c() && !bp3Var.V) {
                                                        M += cm.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - bp3Var.i3 > 220;
                                                    if (bp3Var.k3 != z10) {
                                                        bp3Var.k3 = z10;
                                                        if (ap3Var.w == 2) {
                                                            try {
                                                                ap3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            fn3 fn3Var4 = ap3Var.n;
                                                            if (fn3Var4 != null) {
                                                                fn3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (ap3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        ap3Var.a.setViewsOffset(fr1.f(i, 0.2f, f - (ap3Var.a.getViewOffset() / cm.M(72.0f)), ap3Var.a.getViewOffset()));
                                                    }
                                                    fn3 fn3Var5 = ap3Var.n;
                                                    if (fn3Var5 != null) {
                                                        fn3Var5.f(top2);
                                                        ap3Var.n.I = ap3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (ap3Var.w == 1 && n02 == 0 && i < 0 && z6 && !bp3Var.K3.c() && z5 && bp3Var.z3 == 0.0f) {
                                                    bp3Var.i5(ap3Var, bp3Var.X - (cm.U1(0.2f, 0.5f, bp3Var.I0.r0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (ap3Var.s == 0) {
                                    }
                                    if (ap3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, bl2Var, zn9Var);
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
                            ap3Var.a.setOverScrollMode(0);
                            int K03 = ap3Var.c.K0();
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
                ap3Var.a.setOverScrollMode(0);
                int K032 = ap3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = ap3Var.a.getPaddingTop();
            if (z) {
            }
            if (bp3Var.V) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            ap3Var.a.setOverScrollMode(0);
            int K0322 = ap3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // nn9
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, zn9Var, i);
            return;
        }
        wg6 wg6Var = new wg6(recyclerView.getContext(), 0);
        wg6Var.a = i;
        v0(wg6Var);
    }
}
