// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sj3 extends v86 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ ql3 L;
    public final /* synthetic */ rl3 M;

    public sj3(rl3 rl3Var, ql3 ql3Var) {
        this.M = rl3Var;
        this.L = ql3Var;
    }

    @Override // v86
    public final int Q0() {
        ql3 ql3Var = this.L;
        return (ql3Var.s == 0 && this.M.y3() && ql3Var.w == 2) ? 1 : 0;
    }

    @Override // v86, ad9
    public final void a0(dj2 dj2Var, md9 md9Var) {
        boolean z = d21.a;
        try {
            super.a0(dj2Var, md9Var);
        } catch (IndexOutOfBoundsException e) {
            ve4.g(e, true);
            ol.d3(new rj3(this.L, (byte) 0));
        }
    }

    @Override // v86
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // ad9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        ql3 ql3Var = this.L;
        if (ql3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new sk(this, ql3Var, (byte) 14));
            this.K.addListener(new ei2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(j63.f);
            this.K.start();
        }
    }

    @Override // v86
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
    /* JADX WARN: Type inference failed for: r5v4, types: [ad9, sj3] */
    /* JADX WARN: Type inference failed for: r8v12, types: [ad9, sj3] */
    @Override // v86, ad9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, dj2 dj2Var, md9 md9Var) {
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
        vj3 vj3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        rl3 rl3Var = this.M;
        UndoView[] undoViewArr = rl3Var.z0;
        ql3 ql3Var = this.L;
        nl3 nl3Var = ql3Var.a;
        int i6 = 0;
        if (!nl3Var.W1) {
            boolean z6 = nl3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && rl3Var.U != 0.0f) {
                aVar7 = ((e) rl3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) rl3Var).actionBar;
                }
                float f4 = rl3Var.U - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                rl3Var.a5(ql3Var, f3);
                return super.n0(i6, dj2Var, md9Var);
            }
            if (rl3Var.L && rl3Var.a3 == 0) {
                aVar5 = ((e) rl3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) rl3Var).actionBar;
                }
                z = true;
                int paddingTop = ql3Var.a.getPaddingTop();
                M = (z || rl3Var.H3.c() || rl3Var.S) ? paddingTop : paddingTop - ol.M(81.0f);
                if (rl3Var.S && ql3Var.s == 0 && !rl3Var.n2 && rl3Var.Y2 == 0) {
                    if (rl3Var.a3 == 0) {
                        zg7 messagesController = rl3Var.getMessagesController();
                        messagesController.getClass();
                        if (mka.l1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.R.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (ql3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !rl3Var.H3.c())) && i < 0) {
                                        ql3Var.a.setOverScrollMode(0);
                                        int K0 = ql3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = ql3Var.c.m(K0)) == null || m.getBottom() - M > ol.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !rl3Var.H3.c()) {
                                                    float f5 = rl3Var.O;
                                                    nl3 nl3Var2 = ql3Var.a;
                                                    if (f5 == 0.0f) {
                                                        nl3Var2.setOverScrollMode(0);
                                                    } else {
                                                        nl3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = ql3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                ql3Var.a.setOverScrollMode(2);
                                                i4 = (int) utb.B(top, 0.25f, 0.45f, i);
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
                                            if (ql3Var.s == 0) {
                                                viewOffset = ((int) ql3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                ql3Var.a.setViewsOffset(f2);
                                            }
                                            if (ql3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, dj2Var, md9Var);
                                            if (n0 == 0) {
                                                rl3Var.a5(ql3Var, rl3Var.U - (rl3Var.F0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = ql3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                wj3 wj3Var = ql3Var.d;
                                                if (((am3) wj3Var.N.get(i2)).a == 0) {
                                                    if (!((am3) wj3Var.N.get(i2)).f || wj3Var.K) {
                                                        M2 = ol.M(mka.k1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = ol.M(mka.k1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!rl3Var.H3.c()) {
                                                aVar3 = ((e) rl3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) rl3Var).actionBar;
                                                }
                                                i8 -= ol.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) ql3Var.b.c) != null || rl3Var.F0.g()) && !rl3Var.H3.c() && !rl3Var.S)) {
                                                i8 += ol.M(81.0f);
                                            }
                                            if ((((ValueAnimator) ql3Var.b.c) != null || rl3Var.F0.g()) && !rl3Var.H3.c() && !rl3Var.S) {
                                                aVar = ((e) rl3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) rl3Var).actionBar;
                                                }
                                                i8 += ol.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (ql3Var.s == 0 && ql3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) ql3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    ql3Var.a.setViewsOffset(f2);
                                                }
                                                if (ql3Var.s == 0 || ql3Var.w == 0 || !rl3Var.y3() || rl3Var.S) {
                                                    n0 = super.n0(i3, dj2Var, md9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !rl3Var.H3.c() && z5 && rl3Var.w3 == 0.0f) {
                                                        rl3Var.a5(ql3Var, rl3Var.U - (rl3Var.F0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, dj2Var, md9Var);
                                                vj3 vj3Var2 = ql3Var.n;
                                                if (vj3Var2 != null) {
                                                    vj3Var2.a = n02;
                                                }
                                                int K02 = ql3Var.c.K0();
                                                View m4 = K02 == 0 ? ql3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < ol.M(4.0f)) {
                                                    rl3Var.f3 = 0L;
                                                    rl3Var.h3 = false;
                                                    boolean z9 = ql3Var.w != 2;
                                                    ql3Var.w = (byte) 2;
                                                    if (z9 && ol.B1()) {
                                                        ol.h2(pf6.M0(2131754920, null));
                                                    }
                                                    vj3 vj3Var3 = ql3Var.n;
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
                                                        ql3Var.n.f(0.0f);
                                                        ql3Var.n.I = ql3Var.a;
                                                    }
                                                } else {
                                                    if (rl3Var.f3 == 0) {
                                                        rl3Var.f3 = System.currentTimeMillis();
                                                    }
                                                    if (ql3Var.w == 2 && (vj3Var = ql3Var.n) != null) {
                                                        vj3Var.g();
                                                    }
                                                    if (z5 && !rl3Var.H3.c() && !rl3Var.S) {
                                                        M += ol.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - rl3Var.f3 > 220;
                                                    if (rl3Var.h3 != z10) {
                                                        rl3Var.h3 = z10;
                                                        if (ql3Var.w == 2) {
                                                            try {
                                                                ql3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            vj3 vj3Var4 = ql3Var.n;
                                                            if (vj3Var4 != null) {
                                                                vj3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (ql3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        ql3Var.a.setViewsOffset(cq1.v(i, 0.2f, f - (ql3Var.a.getViewOffset() / ol.M(72.0f)), ql3Var.a.getViewOffset()));
                                                    }
                                                    vj3 vj3Var5 = ql3Var.n;
                                                    if (vj3Var5 != null) {
                                                        vj3Var5.f(top2);
                                                        ql3Var.n.I = ql3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (ql3Var.w == 1 && n02 == 0 && i < 0 && z6 && !rl3Var.H3.c() && z5 && rl3Var.w3 == 0.0f) {
                                                    rl3Var.a5(ql3Var, rl3Var.U - (ol.S1(0.2f, 0.5f, rl3Var.F0.o0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (ql3Var.s == 0) {
                                    }
                                    if (ql3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, dj2Var, md9Var);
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
                            ql3Var.a.setOverScrollMode(0);
                            int K03 = ql3Var.c.K0();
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
                ql3Var.a.setOverScrollMode(0);
                int K032 = ql3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = ql3Var.a.getPaddingTop();
            if (z) {
            }
            if (rl3Var.S) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            ql3Var.a.setOverScrollMode(0);
            int K0322 = ql3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, md9Var, i);
            return;
        }
        x86 x86Var = new x86(recyclerView.getContext(), 0);
        x86Var.a = i;
        v0(x86Var);
    }
}
