// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gi3 extends e76 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ fk3 L;
    public final /* synthetic */ gk3 M;

    public gi3(gk3 gk3Var, fk3 fk3Var) {
        this.M = gk3Var;
        this.L = fk3Var;
    }

    @Override // e76
    public final int Q0() {
        fk3 fk3Var = this.L;
        return (fk3Var.s == 0 && this.M.x3() && fk3Var.w == 2) ? 1 : 0;
    }

    @Override // e76, fb9
    public final void a0(xh2 xh2Var, rb9 rb9Var) {
        boolean z = g11.a;
        try {
            super.a0(xh2Var, rb9Var);
        } catch (IndexOutOfBoundsException e) {
            ed4.g(e, true);
            hl.d3(new fi3(this.L, (byte) 0));
        }
    }

    @Override // e76
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // fb9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        fk3 fk3Var = this.L;
        if (fk3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new lk(this, fk3Var, (byte) 13));
            this.K.addListener(new mn2(this, (byte) 7));
            this.K.setDuration(200L);
            this.K.setInterpolator(v43.f);
            this.K.start();
        }
    }

    @Override // e76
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
    
        if (r11.y() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0185, code lost:
    
        if (r8.y() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x01d9, code lost:
    
        if (r8.y() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0259, code lost:
    
        if (r8 <= (-1)) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r11.y() == false) goto L37;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [fb9, gi3] */
    /* JADX WARN: Type inference failed for: r8v12, types: [fb9, gi3] */
    @Override // e76, fb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, xh2 xh2Var, rb9 rb9Var) {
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
        ji3 ji3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        gk3 gk3Var = this.M;
        UndoView[] undoViewArr = gk3Var.z0;
        fk3 fk3Var = this.L;
        ck3 ck3Var = fk3Var.a;
        int i6 = 0;
        if (!ck3Var.W1) {
            boolean z6 = ck3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && gk3Var.U != 0.0f) {
                aVar7 = ((e) gk3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) gk3Var).actionBar;
                }
                float f4 = gk3Var.U - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                gk3Var.Z4(fk3Var, f3);
                return super.n0(i6, xh2Var, rb9Var);
            }
            if (gk3Var.L && gk3Var.a3 == 0) {
                aVar5 = ((e) gk3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) gk3Var).actionBar;
                }
                z = true;
                int paddingTop = fk3Var.a.getPaddingTop();
                M = (z || gk3Var.H3.c() || gk3Var.S) ? paddingTop : paddingTop - hl.M(81.0f);
                if (gk3Var.S && fk3Var.s == 0 && !gk3Var.n2 && gk3Var.Y2 == 0) {
                    if (gk3Var.a3 == 0) {
                        ef7 messagesController = gk3Var.getMessagesController();
                        messagesController.getClass();
                        if (qia.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.R.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (fk3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !gk3Var.H3.c())) && i < 0) {
                                        fk3Var.a.setOverScrollMode(0);
                                        int K0 = fk3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = fk3Var.c.m(K0)) == null || m.getBottom() - M > hl.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !gk3Var.H3.c()) {
                                                    float f5 = gk3Var.O;
                                                    ck3 ck3Var2 = fk3Var.a;
                                                    if (f5 == 0.0f) {
                                                        ck3Var2.setOverScrollMode(0);
                                                    } else {
                                                        ck3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = fk3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                fk3Var.a.setOverScrollMode(2);
                                                i4 = (int) irb.B(top, 0.25f, 0.45f, i);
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
                                            if (fk3Var.s == 0) {
                                                viewOffset = ((int) fk3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                fk3Var.a.setViewsOffset(f2);
                                            }
                                            if (fk3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, xh2Var, rb9Var);
                                            if (n0 == 0) {
                                                gk3Var.Z4(fk3Var, gk3Var.U - (gk3Var.F0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = fk3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                ki3 ki3Var = fk3Var.d;
                                                if (((pk3) ki3Var.N.get(i2)).a == 0) {
                                                    if (!((pk3) ki3Var.N.get(i2)).f || ki3Var.K) {
                                                        M2 = hl.M(qia.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = hl.M(qia.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!gk3Var.H3.c()) {
                                                aVar3 = ((e) gk3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) gk3Var).actionBar;
                                                }
                                                i8 -= hl.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) fk3Var.b.c) != null || gk3Var.F0.g()) && !gk3Var.H3.c() && !gk3Var.S)) {
                                                i8 += hl.M(81.0f);
                                            }
                                            if ((((ValueAnimator) fk3Var.b.c) != null || gk3Var.F0.g()) && !gk3Var.H3.c() && !gk3Var.S) {
                                                aVar = ((e) gk3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) gk3Var).actionBar;
                                                }
                                                i8 += hl.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (fk3Var.s == 0 && fk3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) fk3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    fk3Var.a.setViewsOffset(f2);
                                                }
                                                if (fk3Var.s == 0 || fk3Var.w == 0 || !gk3Var.x3() || gk3Var.S) {
                                                    n0 = super.n0(i3, xh2Var, rb9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !gk3Var.H3.c() && z5 && gk3Var.w3 == 0.0f) {
                                                        gk3Var.Z4(fk3Var, gk3Var.U - (gk3Var.F0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, xh2Var, rb9Var);
                                                ji3 ji3Var2 = fk3Var.n;
                                                if (ji3Var2 != null) {
                                                    ji3Var2.a = n02;
                                                }
                                                int K02 = fk3Var.c.K0();
                                                View m4 = K02 == 0 ? fk3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < hl.M(4.0f)) {
                                                    gk3Var.f3 = 0L;
                                                    gk3Var.h3 = false;
                                                    boolean z9 = fk3Var.w != 2;
                                                    fk3Var.w = (byte) 2;
                                                    if (z9 && hl.B1()) {
                                                        hl.h2(xd6.M0(2131754920, null));
                                                    }
                                                    ji3 ji3Var3 = fk3Var.n;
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
                                                        fk3Var.n.f(0.0f);
                                                        fk3Var.n.I = fk3Var.a;
                                                    }
                                                } else {
                                                    if (gk3Var.f3 == 0) {
                                                        gk3Var.f3 = System.currentTimeMillis();
                                                    }
                                                    if (fk3Var.w == 2 && (ji3Var = fk3Var.n) != null) {
                                                        ji3Var.g();
                                                    }
                                                    if (z5 && !gk3Var.H3.c() && !gk3Var.S) {
                                                        M += hl.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - gk3Var.f3 > 220;
                                                    if (gk3Var.h3 != z10) {
                                                        gk3Var.h3 = z10;
                                                        if (fk3Var.w == 2) {
                                                            try {
                                                                fk3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            ji3 ji3Var4 = fk3Var.n;
                                                            if (ji3Var4 != null) {
                                                                ji3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (fk3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        fk3Var.a.setViewsOffset(dp1.v(i, 0.2f, f - (fk3Var.a.getViewOffset() / hl.M(72.0f)), fk3Var.a.getViewOffset()));
                                                    }
                                                    ji3 ji3Var5 = fk3Var.n;
                                                    if (ji3Var5 != null) {
                                                        ji3Var5.f(top2);
                                                        fk3Var.n.I = fk3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (fk3Var.w == 1 && n02 == 0 && i < 0 && z6 && !gk3Var.H3.c() && z5 && gk3Var.w3 == 0.0f) {
                                                    gk3Var.Z4(fk3Var, gk3Var.U - (hl.S1(0.2f, 0.5f, gk3Var.F0.o0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (fk3Var.s == 0) {
                                    }
                                    if (fk3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, xh2Var, rb9Var);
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
                            fk3Var.a.setOverScrollMode(0);
                            int K03 = fk3Var.c.K0();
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
                fk3Var.a.setOverScrollMode(0);
                int K032 = fk3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = fk3Var.a.getPaddingTop();
            if (z) {
            }
            if (gk3Var.S) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            fk3Var.a.setOverScrollMode(0);
            int K0322 = fk3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // fb9
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        if (this.M.x3() && i == 1) {
            super.u0(recyclerView, rb9Var, i);
            return;
        }
        g76 g76Var = new g76(recyclerView.getContext(), 0);
        g76Var.a = i;
        v0(g76Var);
    }
}
