// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class di3 extends a66 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ ck3 L;
    public final /* synthetic */ dk3 M;

    public di3(dk3 dk3Var, ck3 ck3Var) {
        this.M = dk3Var;
        this.L = ck3Var;
    }

    @Override // a66
    public final int Q0() {
        ck3 ck3Var = this.L;
        return (ck3Var.s == 0 && this.M.x3() && ck3Var.w == 2) ? 1 : 0;
    }

    @Override // a66, y99
    public final void a0(wh2 wh2Var, ka9 ka9Var) {
        boolean z = g11.a;
        try {
            super.a0(wh2Var, ka9Var);
        } catch (IndexOutOfBoundsException e) {
            yc4.g(e, true);
            gl.d3(new ci3(this.L, (byte) 0));
        }
    }

    @Override // a66
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // y99
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        ck3 ck3Var = this.L;
        if (ck3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new kk(this, ck3Var, (byte) 13));
            this.K.addListener(new ln2(this, (byte) 7));
            this.K.setDuration(200L);
            this.K.setInterpolator(t43.f);
            this.K.start();
        }
    }

    @Override // a66
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.L.a.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (r4.I2(r6) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r11.z() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0185, code lost:
    
        if (r8.z() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x01d9, code lost:
    
        if (r8.z() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0259, code lost:
    
        if (r8 <= (-1)) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r11.z() == false) goto L37;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [di3, y99] */
    /* JADX WARN: Type inference failed for: r8v12, types: [di3, y99] */
    @Override // a66, y99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, wh2 wh2Var, ka9 ka9Var) {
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
        gi3 gi3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        dk3 dk3Var = this.M;
        UndoView[] undoViewArr = dk3Var.z0;
        ck3 ck3Var = this.L;
        zj3 zj3Var = ck3Var.a;
        int i6 = 0;
        if (!zj3Var.W1) {
            boolean z6 = zj3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && dk3Var.U != 0.0f) {
                aVar7 = ((e) dk3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) dk3Var).actionBar;
                }
                float f4 = dk3Var.U - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                dk3Var.Z4(ck3Var, f3);
                return super.n0(i6, wh2Var, ka9Var);
            }
            if (dk3Var.L && dk3Var.a3 == 0) {
                aVar5 = ((e) dk3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) dk3Var).actionBar;
                }
                z = true;
                int paddingTop = ck3Var.a.getPaddingTop();
                M = (z || dk3Var.H3.c() || dk3Var.S) ? paddingTop : paddingTop - gl.M(81.0f);
                if (dk3Var.S && ck3Var.s == 0 && !dk3Var.n2 && dk3Var.Y2 == 0) {
                    if (dk3Var.a3 == 0) {
                        ce7 messagesController = dk3Var.getMessagesController();
                        messagesController.getClass();
                        if (kha.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.R.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (ck3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !dk3Var.H3.c())) && i < 0) {
                                        ck3Var.a.setOverScrollMode(0);
                                        int K0 = ck3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = ck3Var.c.m(K0)) == null || m.getBottom() - M > gl.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !dk3Var.H3.c()) {
                                                    float f5 = dk3Var.O;
                                                    zj3 zj3Var2 = ck3Var.a;
                                                    if (f5 == 0.0f) {
                                                        zj3Var2.setOverScrollMode(0);
                                                    } else {
                                                        zj3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = ck3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                ck3Var.a.setOverScrollMode(2);
                                                i4 = (int) mqb.B(top, 0.25f, 0.45f, i);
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
                                            if (ck3Var.s == 0) {
                                                viewOffset = ((int) ck3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                ck3Var.a.setViewsOffset(f2);
                                            }
                                            if (ck3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, wh2Var, ka9Var);
                                            if (n0 == 0) {
                                                dk3Var.Z4(ck3Var, dk3Var.U - (dk3Var.F0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = ck3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                hi3 hi3Var = ck3Var.d;
                                                if (((nk3) hi3Var.N.get(i2)).a == 0) {
                                                    if (!((nk3) hi3Var.N.get(i2)).f || hi3Var.K) {
                                                        M2 = gl.M(kha.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = gl.M(kha.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!dk3Var.H3.c()) {
                                                aVar3 = ((e) dk3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) dk3Var).actionBar;
                                                }
                                                i8 -= gl.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) ck3Var.b.c) != null || dk3Var.F0.g()) && !dk3Var.H3.c() && !dk3Var.S)) {
                                                i8 += gl.M(81.0f);
                                            }
                                            if ((((ValueAnimator) ck3Var.b.c) != null || dk3Var.F0.g()) && !dk3Var.H3.c() && !dk3Var.S) {
                                                aVar = ((e) dk3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) dk3Var).actionBar;
                                                }
                                                i8 += gl.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (ck3Var.s == 0 && ck3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) ck3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    ck3Var.a.setViewsOffset(f2);
                                                }
                                                if (ck3Var.s == 0 || ck3Var.w == 0 || !dk3Var.x3() || dk3Var.S) {
                                                    n0 = super.n0(i3, wh2Var, ka9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !dk3Var.H3.c() && z5 && dk3Var.w3 == 0.0f) {
                                                        dk3Var.Z4(ck3Var, dk3Var.U - (dk3Var.F0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, wh2Var, ka9Var);
                                                gi3 gi3Var2 = ck3Var.n;
                                                if (gi3Var2 != null) {
                                                    gi3Var2.a = n02;
                                                }
                                                int K02 = ck3Var.c.K0();
                                                View m4 = K02 == 0 ? ck3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < gl.M(4.0f)) {
                                                    dk3Var.f3 = 0L;
                                                    dk3Var.h3 = false;
                                                    boolean z9 = ck3Var.w != 2;
                                                    ck3Var.w = (byte) 2;
                                                    if (z9 && gl.B1()) {
                                                        gl.h2(sc6.M0(2131754920, null));
                                                    }
                                                    gi3 gi3Var3 = ck3Var.n;
                                                    if (gi3Var3 != null) {
                                                        ValueAnimator valueAnimator = gi3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        xf3 xf3Var = gi3Var3.H;
                                                        if (xf3Var != null) {
                                                            xf3Var.removeCallbacks(gi3Var3.d0);
                                                        }
                                                        gi3Var3.x = 0.0f;
                                                        gi3Var3.y = false;
                                                        gi3Var3.e0 = false;
                                                        ck3Var.n.f(0.0f);
                                                        ck3Var.n.I = ck3Var.a;
                                                    }
                                                } else {
                                                    if (dk3Var.f3 == 0) {
                                                        dk3Var.f3 = System.currentTimeMillis();
                                                    }
                                                    if (ck3Var.w == 2 && (gi3Var = ck3Var.n) != null) {
                                                        gi3Var.g();
                                                    }
                                                    if (z5 && !dk3Var.H3.c() && !dk3Var.S) {
                                                        M += gl.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - dk3Var.f3 > 220;
                                                    if (dk3Var.h3 != z10) {
                                                        dk3Var.h3 = z10;
                                                        if (ck3Var.w == 2) {
                                                            try {
                                                                ck3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            gi3 gi3Var4 = ck3Var.n;
                                                            if (gi3Var4 != null) {
                                                                gi3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (ck3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        ck3Var.a.setViewsOffset(dp1.v(i, 0.2f, f - (ck3Var.a.getViewOffset() / gl.M(72.0f)), ck3Var.a.getViewOffset()));
                                                    }
                                                    gi3 gi3Var5 = ck3Var.n;
                                                    if (gi3Var5 != null) {
                                                        gi3Var5.f(top2);
                                                        ck3Var.n.I = ck3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (ck3Var.w == 1 && n02 == 0 && i < 0 && z6 && !dk3Var.H3.c() && z5 && dk3Var.w3 == 0.0f) {
                                                    dk3Var.Z4(ck3Var, dk3Var.U - (gl.S1(0.2f, 0.5f, dk3Var.F0.o0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (ck3Var.s == 0) {
                                    }
                                    if (ck3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, wh2Var, ka9Var);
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
                            ck3Var.a.setOverScrollMode(0);
                            int K03 = ck3Var.c.K0();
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
                ck3Var.a.setOverScrollMode(0);
                int K032 = ck3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = ck3Var.a.getPaddingTop();
            if (z) {
            }
            if (dk3Var.S) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            ck3Var.a.setOverScrollMode(0);
            int K0322 = ck3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // y99
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        if (this.M.x3() && i == 1) {
            super.u0(recyclerView, ka9Var, i);
            return;
        }
        c66 c66Var = new c66(recyclerView.getContext(), 0);
        c66Var.a = i;
        v0(c66Var);
    }
}
