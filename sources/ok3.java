// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ok3 extends lb6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ mm3 L;
    public final /* synthetic */ nm3 M;

    public ok3(nm3 nm3Var, mm3 mm3Var) {
        this.M = nm3Var;
        this.L = mm3Var;
    }

    @Override // lb6
    public final int Q0() {
        mm3 mm3Var = this.L;
        return (mm3Var.s == 0 && this.M.y3() && mm3Var.w == 2) ? 1 : 0;
    }

    @Override // lb6, mg9
    public final void a0(yj2 yj2Var, yg9 yg9Var) {
        boolean z = o21.a;
        try {
            super.a0(yj2Var, yg9Var);
        } catch (IndexOutOfBoundsException e) {
            zf4.g(e, true);
            bm.f3(new nk3(this.L, (byte) 0));
        }
    }

    @Override // lb6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // mg9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        mm3 mm3Var = this.L;
        if (mm3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.U, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new fl(this, mm3Var, (byte) 14));
            this.K.addListener(new zi2(this, (byte) 9));
            this.K.setDuration(200L);
            this.K.setInterpolator(f73.f);
            this.K.start();
        }
    }

    @Override // lb6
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
    /* JADX WARN: Type inference failed for: r5v4, types: [mg9, ok3] */
    /* JADX WARN: Type inference failed for: r8v12, types: [mg9, ok3] */
    @Override // lb6, mg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, yj2 yj2Var, yg9 yg9Var) {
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
        rk3 rk3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        nm3 nm3Var = this.M;
        UndoView[] undoViewArr = nm3Var.z0;
        mm3 mm3Var = this.L;
        jm3 jm3Var = mm3Var.a;
        int i6 = 0;
        if (!jm3Var.W1) {
            boolean z6 = jm3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && nm3Var.U != 0.0f) {
                aVar7 = ((e) nm3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) nm3Var).actionBar;
                }
                float f4 = nm3Var.U - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                nm3Var.b5(mm3Var, f3);
                return super.n0(i6, yj2Var, yg9Var);
            }
            if (nm3Var.L && nm3Var.a3 == 0) {
                aVar5 = ((e) nm3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) nm3Var).actionBar;
                }
                z = true;
                int paddingTop = mm3Var.a.getPaddingTop();
                M = (z || nm3Var.H3.c() || nm3Var.S) ? paddingTop : paddingTop - bm.M(81.0f);
                if (nm3Var.S && mm3Var.s == 0 && !nm3Var.n2 && nm3Var.Y2 == 0) {
                    if (nm3Var.a3 == 0) {
                        ij7 messagesController = nm3Var.getMessagesController();
                        messagesController.getClass();
                        if (doa.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.T.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (mm3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !nm3Var.H3.c())) && i < 0) {
                                        mm3Var.a.setOverScrollMode(0);
                                        int K0 = mm3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = mm3Var.c.m(K0)) == null || m.getBottom() - M > bm.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !nm3Var.H3.c()) {
                                                    float f5 = nm3Var.O;
                                                    jm3 jm3Var2 = mm3Var.a;
                                                    if (f5 == 0.0f) {
                                                        jm3Var2.setOverScrollMode(0);
                                                    } else {
                                                        jm3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = mm3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                mm3Var.a.setOverScrollMode(2);
                                                i4 = (int) c4c.z(top, 0.25f, 0.45f, i);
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
                                            if (mm3Var.s == 0) {
                                                viewOffset = ((int) mm3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                mm3Var.a.setViewsOffset(f2);
                                            }
                                            if (mm3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, yj2Var, yg9Var);
                                            if (n0 == 0) {
                                                nm3Var.b5(mm3Var, nm3Var.U - (nm3Var.F0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = mm3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                sk3 sk3Var = mm3Var.d;
                                                if (((wm3) sk3Var.N.get(i2)).a == 0) {
                                                    if (!((wm3) sk3Var.N.get(i2)).f || sk3Var.K) {
                                                        M2 = bm.M(doa.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = bm.M(doa.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!nm3Var.H3.c()) {
                                                aVar3 = ((e) nm3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) nm3Var).actionBar;
                                                }
                                                i8 -= bm.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) mm3Var.b.c) != null || nm3Var.F0.g()) && !nm3Var.H3.c() && !nm3Var.S)) {
                                                i8 += bm.M(81.0f);
                                            }
                                            if ((((ValueAnimator) mm3Var.b.c) != null || nm3Var.F0.g()) && !nm3Var.H3.c() && !nm3Var.S) {
                                                aVar = ((e) nm3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) nm3Var).actionBar;
                                                }
                                                i8 += bm.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (mm3Var.s == 0 && mm3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) mm3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    mm3Var.a.setViewsOffset(f2);
                                                }
                                                if (mm3Var.s == 0 || mm3Var.w == 0 || !nm3Var.y3() || nm3Var.S) {
                                                    n0 = super.n0(i3, yj2Var, yg9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !nm3Var.H3.c() && z5 && nm3Var.w3 == 0.0f) {
                                                        nm3Var.b5(mm3Var, nm3Var.U - (nm3Var.F0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, yj2Var, yg9Var);
                                                rk3 rk3Var2 = mm3Var.n;
                                                if (rk3Var2 != null) {
                                                    rk3Var2.a = n02;
                                                }
                                                int K02 = mm3Var.c.K0();
                                                View m4 = K02 == 0 ? mm3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < bm.M(4.0f)) {
                                                    nm3Var.f3 = 0L;
                                                    nm3Var.h3 = false;
                                                    boolean z9 = mm3Var.w != 2;
                                                    mm3Var.w = (byte) 2;
                                                    if (z9 && bm.D1()) {
                                                        bm.j2(fi6.M0(2131754920, null));
                                                    }
                                                    rk3 rk3Var3 = mm3Var.n;
                                                    if (rk3Var3 != null) {
                                                        ValueAnimator valueAnimator = rk3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        ji3 ji3Var = rk3Var3.H;
                                                        if (ji3Var != null) {
                                                            ji3Var.removeCallbacks(rk3Var3.d0);
                                                        }
                                                        rk3Var3.x = 0.0f;
                                                        rk3Var3.y = false;
                                                        rk3Var3.e0 = false;
                                                        mm3Var.n.f(0.0f);
                                                        mm3Var.n.I = mm3Var.a;
                                                    }
                                                } else {
                                                    if (nm3Var.f3 == 0) {
                                                        nm3Var.f3 = System.currentTimeMillis();
                                                    }
                                                    if (mm3Var.w == 2 && (rk3Var = mm3Var.n) != null) {
                                                        rk3Var.g();
                                                    }
                                                    if (z5 && !nm3Var.H3.c() && !nm3Var.S) {
                                                        M += bm.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - nm3Var.f3 > 220;
                                                    if (nm3Var.h3 != z10) {
                                                        nm3Var.h3 = z10;
                                                        if (mm3Var.w == 2) {
                                                            try {
                                                                mm3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            rk3 rk3Var4 = mm3Var.n;
                                                            if (rk3Var4 != null) {
                                                                rk3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (mm3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        mm3Var.a.setViewsOffset(ds1.i(i, 0.2f, f - (mm3Var.a.getViewOffset() / bm.M(72.0f)), mm3Var.a.getViewOffset()));
                                                    }
                                                    rk3 rk3Var5 = mm3Var.n;
                                                    if (rk3Var5 != null) {
                                                        rk3Var5.f(top2);
                                                        mm3Var.n.I = mm3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (mm3Var.w == 1 && n02 == 0 && i < 0 && z6 && !nm3Var.H3.c() && z5 && nm3Var.w3 == 0.0f) {
                                                    nm3Var.b5(mm3Var, nm3Var.U - (bm.U1(0.2f, 0.5f, nm3Var.F0.o0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (mm3Var.s == 0) {
                                    }
                                    if (mm3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, yj2Var, yg9Var);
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
                            mm3Var.a.setOverScrollMode(0);
                            int K03 = mm3Var.c.K0();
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
                mm3Var.a.setOverScrollMode(0);
                int K032 = mm3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = mm3Var.a.getPaddingTop();
            if (z) {
            }
            if (nm3Var.S) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            mm3Var.a.setOverScrollMode(0);
            int K0322 = mm3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // mg9
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        if (this.M.y3() && i == 1) {
            super.u0(recyclerView, yg9Var, i);
            return;
        }
        nb6 nb6Var = new nb6(recyclerView.getContext(), 0);
        nb6Var.a = i;
        v0(nb6Var);
    }
}
