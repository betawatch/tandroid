// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ho3 extends di6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ fq3 L;
    public final /* synthetic */ gq3 M;

    public ho3(gq3 gq3Var, fq3 fq3Var) {
        this.M = gq3Var;
        this.L = fq3Var;
    }

    @Override // di6
    public final int Q0() {
        fq3 fq3Var = this.L;
        return (fq3Var.s == 0 && this.M.F3() && fq3Var.w == 2) ? 1 : 0;
    }

    @Override // di6, gp9
    public final void a0(em2 em2Var, sp9 sp9Var) {
        boolean z = g41.a;
        try {
            super.a0(em2Var, sp9Var);
        } catch (IndexOutOfBoundsException e) {
            tk4.g(e, true);
            cn.g3(new go3(this.L, (byte) 0));
        }
    }

    @Override // di6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // gp9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        fq3 fq3Var = this.L;
        if (fq3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new gm(this, fq3Var, (byte) 14));
            this.K.addListener(new zi2((Object) this, (byte) 12));
            this.K.setDuration(200L);
            this.K.setInterpolator(m93.f);
            this.K.start();
        }
    }

    @Override // di6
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
    /* JADX WARN: Type inference failed for: r5v4, types: [gp9, ho3] */
    /* JADX WARN: Type inference failed for: r8v12, types: [gp9, ho3] */
    @Override // di6, gp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, em2 em2Var, sp9 sp9Var) {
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
        ko3 ko3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        gq3 gq3Var = this.M;
        UndoView[] undoViewArr = gq3Var.C0;
        fq3 fq3Var = this.L;
        cq3 cq3Var = fq3Var.a;
        int i6 = 0;
        if (!cq3Var.Z1) {
            boolean z6 = cq3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && gq3Var.X != 0.0f) {
                aVar7 = ((e) gq3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) gq3Var).actionBar;
                }
                float f4 = gq3Var.X - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                gq3Var.i5(fq3Var, f3);
                return super.n0(i6, em2Var, sp9Var);
            }
            if (gq3Var.O && gq3Var.d3 == 0) {
                aVar5 = ((e) gq3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) gq3Var).actionBar;
                }
                z = true;
                int paddingTop = fq3Var.a.getPaddingTop();
                M = (z || gq3Var.K3.c() || gq3Var.V) ? paddingTop : paddingTop - cn.M(81.0f);
                if (gq3Var.V && fq3Var.s == 0 && !gq3Var.q2 && gq3Var.b3 == 0) {
                    if (gq3Var.d3 == 0) {
                        pq7 messagesController = gq3Var.getMessagesController();
                        messagesController.getClass();
                        if (yxa.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.W.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (fq3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !gq3Var.K3.c())) && i < 0) {
                                        fq3Var.a.setOverScrollMode(0);
                                        int K0 = fq3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = fq3Var.c.m(K0)) == null || m.getBottom() - M > cn.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !gq3Var.K3.c()) {
                                                    float f5 = gq3Var.R;
                                                    cq3 cq3Var2 = fq3Var.a;
                                                    if (f5 == 0.0f) {
                                                        cq3Var2.setOverScrollMode(0);
                                                    } else {
                                                        cq3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = fq3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                fq3Var.a.setOverScrollMode(2);
                                                i4 = (int) xyb.B(top, 0.25f, 0.45f, i);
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
                                            if (fq3Var.s == 0) {
                                                viewOffset = ((int) fq3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                fq3Var.a.setViewsOffset(f2);
                                            }
                                            if (fq3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, em2Var, sp9Var);
                                            if (n0 == 0) {
                                                gq3Var.i5(fq3Var, gq3Var.X - (gq3Var.I0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = fq3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                lo3 lo3Var = fq3Var.d;
                                                if (((pq3) lo3Var.Q.get(i2)).a == 0) {
                                                    if (!((pq3) lo3Var.Q.get(i2)).f || lo3Var.N) {
                                                        M2 = cn.M(yxa.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = cn.M(yxa.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!gq3Var.K3.c()) {
                                                aVar3 = ((e) gq3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) gq3Var).actionBar;
                                                }
                                                i8 -= cn.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) fq3Var.b.c) != null || gq3Var.I0.g()) && !gq3Var.K3.c() && !gq3Var.V)) {
                                                i8 += cn.M(81.0f);
                                            }
                                            if ((((ValueAnimator) fq3Var.b.c) != null || gq3Var.I0.g()) && !gq3Var.K3.c() && !gq3Var.V) {
                                                aVar = ((e) gq3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) gq3Var).actionBar;
                                                }
                                                i8 += cn.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (fq3Var.s == 0 && fq3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) fq3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    fq3Var.a.setViewsOffset(f2);
                                                }
                                                if (fq3Var.s == 0 || fq3Var.w == 0 || !gq3Var.F3() || gq3Var.V) {
                                                    n0 = super.n0(i3, em2Var, sp9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !gq3Var.K3.c() && z5 && gq3Var.z3 == 0.0f) {
                                                        gq3Var.i5(fq3Var, gq3Var.X - (gq3Var.I0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, em2Var, sp9Var);
                                                ko3 ko3Var2 = fq3Var.n;
                                                if (ko3Var2 != null) {
                                                    ko3Var2.a = n02;
                                                }
                                                int K02 = fq3Var.c.K0();
                                                View m4 = K02 == 0 ? fq3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < cn.M(4.0f)) {
                                                    gq3Var.i3 = 0L;
                                                    gq3Var.k3 = false;
                                                    boolean z9 = fq3Var.w != 2;
                                                    fq3Var.w = (byte) 2;
                                                    if (z9 && cn.E1()) {
                                                        cn.k2(xo6.M0(2131754920, null));
                                                    }
                                                    ko3 ko3Var3 = fq3Var.n;
                                                    if (ko3Var3 != null) {
                                                        ValueAnimator valueAnimator = ko3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        cm3 cm3Var = ko3Var3.H;
                                                        if (cm3Var != null) {
                                                            cm3Var.removeCallbacks(ko3Var3.d0);
                                                        }
                                                        ko3Var3.x = 0.0f;
                                                        ko3Var3.y = false;
                                                        ko3Var3.e0 = false;
                                                        fq3Var.n.f(0.0f);
                                                        fq3Var.n.I = fq3Var.a;
                                                    }
                                                } else {
                                                    if (gq3Var.i3 == 0) {
                                                        gq3Var.i3 = System.currentTimeMillis();
                                                    }
                                                    if (fq3Var.w == 2 && (ko3Var = fq3Var.n) != null) {
                                                        ko3Var.g();
                                                    }
                                                    if (z5 && !gq3Var.K3.c() && !gq3Var.V) {
                                                        M += cn.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - gq3Var.i3 > 220;
                                                    if (gq3Var.k3 != z10) {
                                                        gq3Var.k3 = z10;
                                                        if (fq3Var.w == 2) {
                                                            try {
                                                                fq3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            ko3 ko3Var4 = fq3Var.n;
                                                            if (ko3Var4 != null) {
                                                                ko3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (fq3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        fq3Var.a.setViewsOffset(ds1.f(i, 0.2f, f - (fq3Var.a.getViewOffset() / cn.M(72.0f)), fq3Var.a.getViewOffset()));
                                                    }
                                                    ko3 ko3Var5 = fq3Var.n;
                                                    if (ko3Var5 != null) {
                                                        ko3Var5.f(top2);
                                                        fq3Var.n.I = fq3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (fq3Var.w == 1 && n02 == 0 && i < 0 && z6 && !gq3Var.K3.c() && z5 && gq3Var.z3 == 0.0f) {
                                                    gq3Var.i5(fq3Var, gq3Var.X - (cn.V1(0.2f, 0.5f, gq3Var.I0.r0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (fq3Var.s == 0) {
                                    }
                                    if (fq3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, em2Var, sp9Var);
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
                            fq3Var.a.setOverScrollMode(0);
                            int K03 = fq3Var.c.K0();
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
                fq3Var.a.setOverScrollMode(0);
                int K032 = fq3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = fq3Var.a.getPaddingTop();
            if (z) {
            }
            if (gq3Var.V) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            fq3Var.a.setOverScrollMode(0);
            int K0322 = fq3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // gp9
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, sp9Var, i);
            return;
        }
        fi6 fi6Var = new fi6(recyclerView.getContext(), 0);
        fi6Var.a = i;
        v0(fi6Var);
    }
}
