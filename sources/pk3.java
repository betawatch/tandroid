// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pk3 extends qb6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ nm3 L;
    public final /* synthetic */ om3 M;

    public pk3(om3 om3Var, nm3 nm3Var) {
        this.M = om3Var;
        this.L = nm3Var;
    }

    @Override // qb6
    public final int Q0() {
        nm3 nm3Var = this.L;
        return (nm3Var.s == 0 && this.M.y3() && nm3Var.w == 2) ? 1 : 0;
    }

    @Override // qb6, sg9
    public final void a0(yj2 yj2Var, eh9 eh9Var) {
        boolean z = o21.a;
        try {
            super.a0(yj2Var, eh9Var);
        } catch (IndexOutOfBoundsException e) {
            cg4.g(e, true);
            bm.f3(new ok3(this.L, (byte) 0));
        }
    }

    @Override // qb6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // sg9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        nm3 nm3Var = this.L;
        if (nm3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new fl(this, nm3Var, (byte) 14));
            this.K.addListener(new zi2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(f73.f);
            this.K.start();
        }
    }

    @Override // qb6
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
    /* JADX WARN: Type inference failed for: r5v4, types: [pk3, sg9] */
    /* JADX WARN: Type inference failed for: r8v12, types: [pk3, sg9] */
    @Override // qb6, sg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, yj2 yj2Var, eh9 eh9Var) {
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
        sk3 sk3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        om3 om3Var = this.M;
        UndoView[] undoViewArr = om3Var.z0;
        nm3 nm3Var = this.L;
        km3 km3Var = nm3Var.a;
        int i6 = 0;
        if (!km3Var.W1) {
            boolean z6 = km3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && om3Var.U != 0.0f) {
                aVar7 = ((e) om3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) om3Var).actionBar;
                }
                float f4 = om3Var.U - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                om3Var.b5(nm3Var, f3);
                return super.n0(i6, yj2Var, eh9Var);
            }
            if (om3Var.L && om3Var.a3 == 0) {
                aVar5 = ((e) om3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) om3Var).actionBar;
                }
                z = true;
                int paddingTop = nm3Var.a.getPaddingTop();
                M = (z || om3Var.H3.c() || om3Var.S) ? paddingTop : paddingTop - bm.M(81.0f);
                if (om3Var.S && nm3Var.s == 0 && !om3Var.n2 && om3Var.Y2 == 0) {
                    if (om3Var.a3 == 0) {
                        oj7 messagesController = om3Var.getMessagesController();
                        messagesController.getClass();
                        if (joa.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.T.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (nm3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !om3Var.H3.c())) && i < 0) {
                                        nm3Var.a.setOverScrollMode(0);
                                        int K0 = nm3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = nm3Var.c.m(K0)) == null || m.getBottom() - M > bm.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !om3Var.H3.c()) {
                                                    float f5 = om3Var.O;
                                                    km3 km3Var2 = nm3Var.a;
                                                    if (f5 == 0.0f) {
                                                        km3Var2.setOverScrollMode(0);
                                                    } else {
                                                        km3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = nm3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                nm3Var.a.setOverScrollMode(2);
                                                i4 = (int) n4c.z(top, 0.25f, 0.45f, i);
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
                                            if (nm3Var.s == 0) {
                                                viewOffset = ((int) nm3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                nm3Var.a.setViewsOffset(f2);
                                            }
                                            if (nm3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, yj2Var, eh9Var);
                                            if (n0 == 0) {
                                                om3Var.b5(nm3Var, om3Var.U - (om3Var.F0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = nm3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                tk3 tk3Var = nm3Var.d;
                                                if (((wm3) tk3Var.N.get(i2)).a == 0) {
                                                    if (!((wm3) tk3Var.N.get(i2)).f || tk3Var.K) {
                                                        M2 = bm.M(joa.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = bm.M(joa.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!om3Var.H3.c()) {
                                                aVar3 = ((e) om3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) om3Var).actionBar;
                                                }
                                                i8 -= bm.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) nm3Var.b.c) != null || om3Var.F0.g()) && !om3Var.H3.c() && !om3Var.S)) {
                                                i8 += bm.M(81.0f);
                                            }
                                            if ((((ValueAnimator) nm3Var.b.c) != null || om3Var.F0.g()) && !om3Var.H3.c() && !om3Var.S) {
                                                aVar = ((e) om3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) om3Var).actionBar;
                                                }
                                                i8 += bm.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (nm3Var.s == 0 && nm3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) nm3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    nm3Var.a.setViewsOffset(f2);
                                                }
                                                if (nm3Var.s == 0 || nm3Var.w == 0 || !om3Var.y3() || om3Var.S) {
                                                    n0 = super.n0(i3, yj2Var, eh9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !om3Var.H3.c() && z5 && om3Var.w3 == 0.0f) {
                                                        om3Var.b5(nm3Var, om3Var.U - (om3Var.F0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, yj2Var, eh9Var);
                                                sk3 sk3Var2 = nm3Var.n;
                                                if (sk3Var2 != null) {
                                                    sk3Var2.a = n02;
                                                }
                                                int K02 = nm3Var.c.K0();
                                                View m4 = K02 == 0 ? nm3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < bm.M(4.0f)) {
                                                    om3Var.f3 = 0L;
                                                    om3Var.h3 = false;
                                                    boolean z9 = nm3Var.w != 2;
                                                    nm3Var.w = (byte) 2;
                                                    if (z9 && bm.D1()) {
                                                        bm.j2(ki6.M0(2131754920, null));
                                                    }
                                                    sk3 sk3Var3 = nm3Var.n;
                                                    if (sk3Var3 != null) {
                                                        ValueAnimator valueAnimator = sk3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        ki3 ki3Var = sk3Var3.H;
                                                        if (ki3Var != null) {
                                                            ki3Var.removeCallbacks(sk3Var3.d0);
                                                        }
                                                        sk3Var3.x = 0.0f;
                                                        sk3Var3.y = false;
                                                        sk3Var3.e0 = false;
                                                        nm3Var.n.f(0.0f);
                                                        nm3Var.n.I = nm3Var.a;
                                                    }
                                                } else {
                                                    if (om3Var.f3 == 0) {
                                                        om3Var.f3 = System.currentTimeMillis();
                                                    }
                                                    if (nm3Var.w == 2 && (sk3Var = nm3Var.n) != null) {
                                                        sk3Var.g();
                                                    }
                                                    if (z5 && !om3Var.H3.c() && !om3Var.S) {
                                                        M += bm.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - om3Var.f3 > 220;
                                                    if (om3Var.h3 != z10) {
                                                        om3Var.h3 = z10;
                                                        if (nm3Var.w == 2) {
                                                            try {
                                                                nm3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            sk3 sk3Var4 = nm3Var.n;
                                                            if (sk3Var4 != null) {
                                                                sk3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (nm3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        nm3Var.a.setViewsOffset(ds1.i(i, 0.2f, f - (nm3Var.a.getViewOffset() / bm.M(72.0f)), nm3Var.a.getViewOffset()));
                                                    }
                                                    sk3 sk3Var5 = nm3Var.n;
                                                    if (sk3Var5 != null) {
                                                        sk3Var5.f(top2);
                                                        nm3Var.n.I = nm3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (nm3Var.w == 1 && n02 == 0 && i < 0 && z6 && !om3Var.H3.c() && z5 && om3Var.w3 == 0.0f) {
                                                    om3Var.b5(nm3Var, om3Var.U - (bm.U1(0.2f, 0.5f, om3Var.F0.o0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (nm3Var.s == 0) {
                                    }
                                    if (nm3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, yj2Var, eh9Var);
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
                            nm3Var.a.setOverScrollMode(0);
                            int K03 = nm3Var.c.K0();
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
                nm3Var.a.setOverScrollMode(0);
                int K032 = nm3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = nm3Var.a.getPaddingTop();
            if (z) {
            }
            if (om3Var.S) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            nm3Var.a.setOverScrollMode(0);
            int K0322 = nm3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // sg9
    public final void u0(RecyclerView recyclerView, eh9 eh9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, eh9Var, i);
            return;
        }
        sb6 sb6Var = new sb6(recyclerView.getContext(), 0);
        sb6Var.a = i;
        v0(sb6Var);
    }
}
