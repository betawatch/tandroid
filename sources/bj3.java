// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bj3 extends v66 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ al3 L;
    public final /* synthetic */ bl3 M;

    public bj3(bl3 bl3Var, al3 al3Var) {
        this.M = bl3Var;
        this.L = al3Var;
    }

    @Override // v66
    public final int Q0() {
        al3 al3Var = this.L;
        return (al3Var.s == 0 && this.M.y3() && al3Var.w == 2) ? 1 : 0;
    }

    @Override // v66, ia9
    public final void a0(vi2 vi2Var, ua9 ua9Var) {
        boolean z = f21.a;
        try {
            super.a0(vi2Var, ua9Var);
        } catch (IndexOutOfBoundsException e) {
            fd4.g(e, true);
            hm.c3(new aj3(this.L, (byte) 0));
        }
    }

    @Override // v66
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // ia9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        al3 al3Var = this.L;
        if (al3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new ll(this, al3Var, (byte) 13));
            this.K.addListener(new wh2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(r53.f);
            this.K.start();
        }
    }

    @Override // v66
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
    /* JADX WARN: Type inference failed for: r5v4, types: [bj3, ia9] */
    /* JADX WARN: Type inference failed for: r8v12, types: [bj3, ia9] */
    @Override // v66, ia9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        boolean z;
        int L;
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
        int L2;
        View m;
        int n0;
        ej3 ej3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        bl3 bl3Var = this.M;
        UndoView[] undoViewArr = bl3Var.z0;
        al3 al3Var = this.L;
        xk3 xk3Var = al3Var.a;
        int i6 = 0;
        if (!xk3Var.W1) {
            boolean z6 = xk3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && bl3Var.U != 0.0f) {
                aVar7 = ((e) bl3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) bl3Var).actionBar;
                }
                float f4 = bl3Var.U - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                bl3Var.a5(al3Var, f3);
                return super.n0(i6, vi2Var, ua9Var);
            }
            if (bl3Var.L && bl3Var.a3 == 0) {
                aVar5 = ((e) bl3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) bl3Var).actionBar;
                }
                z = true;
                int paddingTop = al3Var.a.getPaddingTop();
                L = (z || bl3Var.H3.c() || bl3Var.S) ? paddingTop : paddingTop - hm.L(81.0f);
                if (bl3Var.S && al3Var.s == 0 && !bl3Var.n2 && bl3Var.Y2 == 0) {
                    if (bl3Var.a3 == 0) {
                        ye7 messagesController = bl3Var.getMessagesController();
                        messagesController.getClass();
                        if (rha.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.R.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (al3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !bl3Var.H3.c())) && i < 0) {
                                        al3Var.a.setOverScrollMode(0);
                                        int K0 = al3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = al3Var.c.m(K0)) == null || m.getBottom() - L > hm.L(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !bl3Var.H3.c()) {
                                                    float f5 = bl3Var.O;
                                                    xk3 xk3Var2 = al3Var.a;
                                                    if (f5 == 0.0f) {
                                                        xk3Var2.setOverScrollMode(0);
                                                    } else {
                                                        xk3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = al3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                al3Var.a.setOverScrollMode(2);
                                                i4 = (int) yqb.B(top, 0.25f, 0.45f, i);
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
                                            if (al3Var.s == 0) {
                                                viewOffset = ((int) al3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                al3Var.a.setViewsOffset(f2);
                                            }
                                            if (al3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, vi2Var, ua9Var);
                                            if (n0 == 0) {
                                                bl3Var.a5(al3Var, bl3Var.U - (bl3Var.F0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = al3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                fj3 fj3Var = al3Var.d;
                                                if (((kl3) fj3Var.N.get(i2)).a == 0) {
                                                    if (!((kl3) fj3Var.N.get(i2)).f || fj3Var.K) {
                                                        L2 = hm.L(rha.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        L2 = hm.L(rha.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = L2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - L)) + i7;
                                            if (!bl3Var.H3.c()) {
                                                aVar3 = ((e) bl3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) bl3Var).actionBar;
                                                }
                                                i8 -= hm.L(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) al3Var.b.c) != null || bl3Var.F0.g()) && !bl3Var.H3.c() && !bl3Var.S)) {
                                                i8 += hm.L(81.0f);
                                            }
                                            if ((((ValueAnimator) al3Var.b.c) != null || bl3Var.F0.g()) && !bl3Var.H3.c() && !bl3Var.S) {
                                                aVar = ((e) bl3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) bl3Var).actionBar;
                                                }
                                                i8 += hm.L(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (al3Var.s == 0 && al3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) al3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    al3Var.a.setViewsOffset(f2);
                                                }
                                                if (al3Var.s == 0 || al3Var.w == 0 || !bl3Var.y3() || bl3Var.S) {
                                                    n0 = super.n0(i3, vi2Var, ua9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !bl3Var.H3.c() && z5 && bl3Var.w3 == 0.0f) {
                                                        bl3Var.a5(al3Var, bl3Var.U - (bl3Var.F0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, vi2Var, ua9Var);
                                                ej3 ej3Var2 = al3Var.n;
                                                if (ej3Var2 != null) {
                                                    ej3Var2.a = n02;
                                                }
                                                int K02 = al3Var.c.K0();
                                                View m4 = K02 == 0 ? al3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - L < hm.L(4.0f)) {
                                                    bl3Var.f3 = 0L;
                                                    bl3Var.h3 = false;
                                                    boolean z9 = al3Var.w != 2;
                                                    al3Var.w = (byte) 2;
                                                    if (z9 && hm.A1()) {
                                                        hm.g2(nd6.M0(2131754920, null));
                                                    }
                                                    ej3 ej3Var3 = al3Var.n;
                                                    if (ej3Var3 != null) {
                                                        ValueAnimator valueAnimator = ej3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        xg3 xg3Var = ej3Var3.H;
                                                        if (xg3Var != null) {
                                                            xg3Var.removeCallbacks(ej3Var3.d0);
                                                        }
                                                        ej3Var3.x = 0.0f;
                                                        ej3Var3.y = false;
                                                        ej3Var3.e0 = false;
                                                        al3Var.n.f(0.0f);
                                                        al3Var.n.I = al3Var.a;
                                                    }
                                                } else {
                                                    if (bl3Var.f3 == 0) {
                                                        bl3Var.f3 = System.currentTimeMillis();
                                                    }
                                                    if (al3Var.w == 2 && (ej3Var = al3Var.n) != null) {
                                                        ej3Var.g();
                                                    }
                                                    if (z5 && !bl3Var.H3.c() && !bl3Var.S) {
                                                        L += hm.L(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - L) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - bl3Var.f3 > 220;
                                                    if (bl3Var.h3 != z10) {
                                                        bl3Var.h3 = z10;
                                                        if (al3Var.w == 2) {
                                                            try {
                                                                al3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            ej3 ej3Var4 = al3Var.n;
                                                            if (ej3Var4 != null) {
                                                                ej3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (al3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        al3Var.a.setViewsOffset(bq1.v(i, 0.2f, f - (al3Var.a.getViewOffset() / hm.L(72.0f)), al3Var.a.getViewOffset()));
                                                    }
                                                    ej3 ej3Var5 = al3Var.n;
                                                    if (ej3Var5 != null) {
                                                        ej3Var5.f(top2);
                                                        al3Var.n.I = al3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (al3Var.w == 1 && n02 == 0 && i < 0 && z6 && !bl3Var.H3.c() && z5 && bl3Var.w3 == 0.0f) {
                                                    bl3Var.a5(al3Var, bl3Var.U - (hm.R1(0.2f, 0.5f, bl3Var.F0.o0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (al3Var.s == 0) {
                                    }
                                    if (al3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, vi2Var, ua9Var);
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
                            al3Var.a.setOverScrollMode(0);
                            int K03 = al3Var.c.K0();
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
                al3Var.a.setOverScrollMode(0);
                int K032 = al3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = al3Var.a.getPaddingTop();
            if (z) {
            }
            if (bl3Var.S) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            al3Var.a.setOverScrollMode(0);
            int K0322 = al3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // ia9
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, ua9Var, i);
            return;
        }
        x66 x66Var = new x66(recyclerView.getContext(), 0);
        x66Var.a = i;
        v0(x66Var);
    }
}
