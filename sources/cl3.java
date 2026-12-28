// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cl3 extends tb6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ ym3 L;
    public final /* synthetic */ zm3 M;

    public cl3(zm3 zm3Var, ym3 ym3Var) {
        this.M = zm3Var;
        this.L = ym3Var;
    }

    @Override // tb6
    public final int Q0() {
        ym3 ym3Var = this.L;
        return (ym3Var.s == 0 && this.M.F3() && ym3Var.w == 2) ? 1 : 0;
    }

    @Override // tb6, vf9
    public final void a0(ij2 ij2Var, hg9 hg9Var) {
        boolean z = y21.a;
        try {
            super.a0(ij2Var, hg9Var);
        } catch (IndexOutOfBoundsException e) {
            tg4.g(e, true);
            nm.h3(new bl3(this.L, (byte) 0));
        }
    }

    @Override // tb6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // vf9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        ym3 ym3Var = this.L;
        if (ym3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new rl(this, ym3Var, (byte) 14));
            this.K.addListener(new ch2(this, (byte) 11));
            this.K.setDuration(200L);
            this.K.setInterpolator(h63.f);
            this.K.start();
        }
    }

    @Override // tb6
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
    /* JADX WARN: Type inference failed for: r5v4, types: [cl3, vf9] */
    /* JADX WARN: Type inference failed for: r8v12, types: [cl3, vf9] */
    @Override // tb6, vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, ij2 ij2Var, hg9 hg9Var) {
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
        fl3 fl3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        zm3 zm3Var = this.M;
        UndoView[] undoViewArr = zm3Var.C0;
        ym3 ym3Var = this.L;
        vm3 vm3Var = ym3Var.a;
        int i6 = 0;
        if (!vm3Var.Z1) {
            boolean z6 = vm3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && zm3Var.X != 0.0f) {
                aVar7 = ((e) zm3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) zm3Var).actionBar;
                }
                float f4 = zm3Var.X - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                zm3Var.i5(ym3Var, f3);
                return super.n0(i6, ij2Var, hg9Var);
            }
            if (zm3Var.O && zm3Var.d3 == 0) {
                aVar5 = ((e) zm3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) zm3Var).actionBar;
                }
                z = true;
                int paddingTop = ym3Var.a.getPaddingTop();
                M = (z || zm3Var.K3.c() || zm3Var.V) ? paddingTop : paddingTop - nm.M(81.0f);
                if (zm3Var.V && ym3Var.s == 0 && !zm3Var.q2 && zm3Var.b3 == 0) {
                    if (zm3Var.d3 == 0) {
                        gj7 messagesController = zm3Var.getMessagesController();
                        messagesController.getClass();
                        if (fna.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.W.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (ym3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !zm3Var.K3.c())) && i < 0) {
                                        ym3Var.a.setOverScrollMode(0);
                                        int K0 = ym3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = ym3Var.c.m(K0)) == null || m.getBottom() - M > nm.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !zm3Var.K3.c()) {
                                                    float f5 = zm3Var.R;
                                                    vm3 vm3Var2 = ym3Var.a;
                                                    if (f5 == 0.0f) {
                                                        vm3Var2.setOverScrollMode(0);
                                                    } else {
                                                        vm3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = ym3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                ym3Var.a.setOverScrollMode(2);
                                                i4 = (int) emb.B(top, 0.25f, 0.45f, i);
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
                                            if (ym3Var.s == 0) {
                                                viewOffset = ((int) ym3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                ym3Var.a.setViewsOffset(f2);
                                            }
                                            if (ym3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, ij2Var, hg9Var);
                                            if (n0 == 0) {
                                                zm3Var.i5(ym3Var, zm3Var.X - (zm3Var.I0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = ym3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                gl3 gl3Var = ym3Var.d;
                                                if (((in3) gl3Var.Q.get(i2)).a == 0) {
                                                    if (!((in3) gl3Var.Q.get(i2)).f || gl3Var.N) {
                                                        M2 = nm.M(fna.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = nm.M(fna.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!zm3Var.K3.c()) {
                                                aVar3 = ((e) zm3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) zm3Var).actionBar;
                                                }
                                                i8 -= nm.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) ym3Var.b.c) != null || zm3Var.I0.g()) && !zm3Var.K3.c() && !zm3Var.V)) {
                                                i8 += nm.M(81.0f);
                                            }
                                            if ((((ValueAnimator) ym3Var.b.c) != null || zm3Var.I0.g()) && !zm3Var.K3.c() && !zm3Var.V) {
                                                aVar = ((e) zm3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) zm3Var).actionBar;
                                                }
                                                i8 += nm.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (ym3Var.s == 0 && ym3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) ym3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    ym3Var.a.setViewsOffset(f2);
                                                }
                                                if (ym3Var.s == 0 || ym3Var.w == 0 || !zm3Var.F3() || zm3Var.V) {
                                                    n0 = super.n0(i3, ij2Var, hg9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !zm3Var.K3.c() && z5 && zm3Var.z3 == 0.0f) {
                                                        zm3Var.i5(ym3Var, zm3Var.X - (zm3Var.I0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, ij2Var, hg9Var);
                                                fl3 fl3Var2 = ym3Var.n;
                                                if (fl3Var2 != null) {
                                                    fl3Var2.a = n02;
                                                }
                                                int K02 = ym3Var.c.K0();
                                                View m4 = K02 == 0 ? ym3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < nm.M(4.0f)) {
                                                    zm3Var.i3 = 0L;
                                                    zm3Var.k3 = false;
                                                    boolean z9 = ym3Var.w != 2;
                                                    ym3Var.w = (byte) 2;
                                                    if (z9 && nm.E1()) {
                                                        nm.k2(ki6.M0(2131754920, null));
                                                    }
                                                    fl3 fl3Var3 = ym3Var.n;
                                                    if (fl3Var3 != null) {
                                                        ValueAnimator valueAnimator = fl3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        xi3 xi3Var = fl3Var3.H;
                                                        if (xi3Var != null) {
                                                            xi3Var.removeCallbacks(fl3Var3.d0);
                                                        }
                                                        fl3Var3.x = 0.0f;
                                                        fl3Var3.y = false;
                                                        fl3Var3.e0 = false;
                                                        ym3Var.n.f(0.0f);
                                                        ym3Var.n.I = ym3Var.a;
                                                    }
                                                } else {
                                                    if (zm3Var.i3 == 0) {
                                                        zm3Var.i3 = System.currentTimeMillis();
                                                    }
                                                    if (ym3Var.w == 2 && (fl3Var = ym3Var.n) != null) {
                                                        fl3Var.g();
                                                    }
                                                    if (z5 && !zm3Var.K3.c() && !zm3Var.V) {
                                                        M += nm.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - zm3Var.i3 > 220;
                                                    if (zm3Var.k3 != z10) {
                                                        zm3Var.k3 = z10;
                                                        if (ym3Var.w == 2) {
                                                            try {
                                                                ym3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            fl3 fl3Var4 = ym3Var.n;
                                                            if (fl3Var4 != null) {
                                                                fl3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (ym3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        ym3Var.a.setViewsOffset(mq1.f(i, 0.2f, f - (ym3Var.a.getViewOffset() / nm.M(72.0f)), ym3Var.a.getViewOffset()));
                                                    }
                                                    fl3 fl3Var5 = ym3Var.n;
                                                    if (fl3Var5 != null) {
                                                        fl3Var5.f(top2);
                                                        ym3Var.n.I = ym3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (ym3Var.w == 1 && n02 == 0 && i < 0 && z6 && !zm3Var.K3.c() && z5 && zm3Var.z3 == 0.0f) {
                                                    zm3Var.i5(ym3Var, zm3Var.X - (nm.V1(0.2f, 0.5f, zm3Var.I0.r0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (ym3Var.s == 0) {
                                    }
                                    if (ym3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, ij2Var, hg9Var);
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
                            ym3Var.a.setOverScrollMode(0);
                            int K03 = ym3Var.c.K0();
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
                ym3Var.a.setOverScrollMode(0);
                int K032 = ym3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = ym3Var.a.getPaddingTop();
            if (z) {
            }
            if (zm3Var.V) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            ym3Var.a.setOverScrollMode(0);
            int K0322 = ym3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // vf9
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, hg9Var, i);
            return;
        }
        vb6 vb6Var = new vb6(recyclerView.getContext(), 0);
        vb6Var.a = i;
        v0(vb6Var);
    }
}
