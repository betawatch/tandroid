// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ji3 extends h66 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ ck3 L;
    public final /* synthetic */ dk3 M;

    public ji3(dk3 dk3Var, ck3 ck3Var) {
        this.M = dk3Var;
        this.L = ck3Var;
    }

    @Override // h66
    public final int Q0() {
        ck3 ck3Var = this.L;
        return (ck3Var.s == 0 && this.M.F3() && ck3Var.w == 2) ? 1 : 0;
    }

    @Override // h66, k89
    public final void a0(bh2 bh2Var, w89 w89Var) {
        boolean z = i21.a;
        try {
            super.a0(bh2Var, w89Var);
        } catch (IndexOutOfBoundsException e) {
            xc4.g(e, true);
            pm.h3(new ii3(this.L, (byte) 0));
        }
    }

    @Override // h66
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // k89
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        ck3 ck3Var = this.L;
        if (ck3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new tl(this, ck3Var, (byte) 14));
            this.K.addListener(new ve2(this, (byte) 11));
            this.K.setDuration(200L);
            this.K.setInterpolator(q33.f);
            this.K.start();
        }
    }

    @Override // h66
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
    /* JADX WARN: Type inference failed for: r5v4, types: [ji3, k89] */
    /* JADX WARN: Type inference failed for: r8v12, types: [ji3, k89] */
    @Override // h66, k89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, bh2 bh2Var, w89 w89Var) {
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
        mi3 mi3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        dk3 dk3Var = this.M;
        UndoView[] undoViewArr = dk3Var.C0;
        ck3 ck3Var = this.L;
        zj3 zj3Var = ck3Var.a;
        int i6 = 0;
        if (!zj3Var.Z1) {
            boolean z6 = zj3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && dk3Var.X != 0.0f) {
                aVar7 = ((e) dk3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) dk3Var).actionBar;
                }
                float f4 = dk3Var.X - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                dk3Var.j5(ck3Var, f3);
                return super.n0(i6, bh2Var, w89Var);
            }
            if (dk3Var.O && dk3Var.d3 == 0) {
                aVar5 = ((e) dk3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) dk3Var).actionBar;
                }
                z = true;
                int paddingTop = ck3Var.a.getPaddingTop();
                M = (z || dk3Var.K3.c() || dk3Var.V) ? paddingTop : paddingTop - pm.M(81.0f);
                if (dk3Var.V && ck3Var.s == 0 && !dk3Var.q2 && dk3Var.b3 == 0) {
                    if (dk3Var.d3 == 0) {
                        rd7 messagesController = dk3Var.getMessagesController();
                        messagesController.getClass();
                        if (yda.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.W.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (ck3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !dk3Var.K3.c())) && i < 0) {
                                        ck3Var.a.setOverScrollMode(0);
                                        int K0 = ck3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = ck3Var.c.m(K0)) == null || m.getBottom() - M > pm.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !dk3Var.K3.c()) {
                                                    float f5 = dk3Var.R;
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
                                                i4 = (int) dja.A(top, 0.25f, 0.45f, i);
                                                if (i4 > -1) {
                                                    i4 = -1;
                                                }
                                                UndoView undoView = undoViewArr[0];
                                                if (undoView != null && undoView.getVisibility() == 0) {
                                                    boolean z8 = z4;
                                                    undoViewArr[0].d(z8, z8 ? 1 : 0);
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
                                            n0 = super.n0(i3, bh2Var, w89Var);
                                            if (n0 == 0) {
                                                dk3Var.j5(ck3Var, dk3Var.X - (dk3Var.I0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = ck3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                ni3 ni3Var = ck3Var.d;
                                                if (((mk3) ni3Var.Q.get(i2)).a == 0) {
                                                    if (!((mk3) ni3Var.Q.get(i2)).f || ni3Var.N) {
                                                        M2 = pm.M(yda.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = pm.M(yda.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!dk3Var.K3.c()) {
                                                aVar3 = ((e) dk3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) dk3Var).actionBar;
                                                }
                                                i8 -= pm.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) ck3Var.b.c) != null || dk3Var.I0.g()) && !dk3Var.K3.c() && !dk3Var.V)) {
                                                i8 += pm.M(81.0f);
                                            }
                                            if ((((ValueAnimator) ck3Var.b.c) != null || dk3Var.I0.g()) && !dk3Var.K3.c() && !dk3Var.V) {
                                                aVar = ((e) dk3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) dk3Var).actionBar;
                                                }
                                                i8 += pm.M(48.0f);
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
                                                if (ck3Var.s == 0 || ck3Var.w == 0 || !dk3Var.F3() || dk3Var.V) {
                                                    n0 = super.n0(i3, bh2Var, w89Var);
                                                    if (n0 == 0 && i < 0 && z6 && !dk3Var.K3.c() && z5 && dk3Var.z3 == 0.0f) {
                                                        dk3Var.j5(ck3Var, dk3Var.X - (dk3Var.I0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, bh2Var, w89Var);
                                                mi3 mi3Var2 = ck3Var.n;
                                                if (mi3Var2 != null) {
                                                    mi3Var2.a = n02;
                                                }
                                                int K02 = ck3Var.c.K0();
                                                View m4 = K02 == 0 ? ck3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < pm.M(4.0f)) {
                                                    dk3Var.i3 = 0L;
                                                    dk3Var.k3 = false;
                                                    boolean z9 = ck3Var.w != 2;
                                                    ck3Var.w = (byte) 2;
                                                    if (z9 && pm.E1()) {
                                                        pm.k2(md6.M0(2131754920, null));
                                                    }
                                                    mi3 mi3Var3 = ck3Var.n;
                                                    if (mi3Var3 != null) {
                                                        ValueAnimator valueAnimator = mi3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        fg3 fg3Var = mi3Var3.H;
                                                        if (fg3Var != null) {
                                                            fg3Var.removeCallbacks(mi3Var3.d0);
                                                        }
                                                        mi3Var3.x = 0.0f;
                                                        mi3Var3.y = false;
                                                        mi3Var3.e0 = false;
                                                        ck3Var.n.f(0.0f);
                                                        ck3Var.n.I = ck3Var.a;
                                                    }
                                                } else {
                                                    if (dk3Var.i3 == 0) {
                                                        dk3Var.i3 = System.currentTimeMillis();
                                                    }
                                                    if (ck3Var.w == 2 && (mi3Var = ck3Var.n) != null) {
                                                        mi3Var.g();
                                                    }
                                                    if (z5 && !dk3Var.K3.c() && !dk3Var.V) {
                                                        M += pm.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - dk3Var.i3 > 220;
                                                    if (dk3Var.k3 != z10) {
                                                        dk3Var.k3 = z10;
                                                        if (ck3Var.w == 2) {
                                                            try {
                                                                ck3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            mi3 mi3Var4 = ck3Var.n;
                                                            if (mi3Var4 != null) {
                                                                mi3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (ck3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        ck3Var.a.setViewsOffset(op1.f(i, 0.2f, f - (ck3Var.a.getViewOffset() / pm.M(72.0f)), ck3Var.a.getViewOffset()));
                                                    }
                                                    mi3 mi3Var5 = ck3Var.n;
                                                    if (mi3Var5 != null) {
                                                        mi3Var5.f(top2);
                                                        ck3Var.n.I = ck3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (ck3Var.w == 1 && n02 == 0 && i < 0 && z6 && !dk3Var.K3.c() && z5 && dk3Var.z3 == 0.0f) {
                                                    dk3Var.j5(ck3Var, dk3Var.X - (pm.V1(0.2f, 0.5f, dk3Var.I0.r0) * i));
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
                                    n0 = super.n0(i3, bh2Var, w89Var);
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
            if (dk3Var.V) {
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

    @Override // k89
    public final void u0(RecyclerView recyclerView, w89 w89Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, w89Var, i);
            return;
        }
        j66 j66Var = new j66(recyclerView.getContext(), 0);
        j66Var.a = i;
        v0(j66Var);
    }
}
