// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dl3 extends xb6 {
    public boolean I;
    public boolean J;
    public ValueAnimator K;
    public final /* synthetic */ zm3 L;
    public final /* synthetic */ an3 M;

    public dl3(an3 an3Var, zm3 zm3Var) {
        this.M = an3Var;
        this.L = zm3Var;
    }

    @Override // xb6
    public final int Q0() {
        zm3 zm3Var = this.L;
        return (zm3Var.s == 0 && this.M.F3() && zm3Var.w == 2) ? 1 : 0;
    }

    @Override // xb6, nh9
    public final void a0(jj2 jj2Var, zh9 zh9Var) {
        boolean z = z21.a;
        try {
            super.a0(jj2Var, zh9Var);
        } catch (IndexOutOfBoundsException e) {
            ug4.g(e, true);
            nm.h3(new cl3(this.L, (byte) 0));
        }
    }

    @Override // xb6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // nh9
    public final void e0() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        zm3 zm3Var = this.L;
        if (zm3Var.a.getScrollState() != 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M.X, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new rl(this, zm3Var, (byte) 14));
            this.K.addListener(new dh2(this, (byte) 11));
            this.K.setDuration(200L);
            this.K.setInterpolator(i63.f);
            this.K.start();
        }
    }

    @Override // xb6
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
    /* JADX WARN: Type inference failed for: r5v4, types: [dl3, nh9] */
    /* JADX WARN: Type inference failed for: r8v12, types: [dl3, nh9] */
    @Override // xb6, nh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, jj2 jj2Var, zh9 zh9Var) {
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
        gl3 gl3Var;
        float viewOffset;
        float f2;
        a aVar5;
        a aVar6;
        a aVar7;
        a aVar8;
        an3 an3Var = this.M;
        UndoView[] undoViewArr = an3Var.C0;
        zm3 zm3Var = this.L;
        wm3 wm3Var = zm3Var.a;
        int i6 = 0;
        if (!wm3Var.Z1) {
            boolean z6 = wm3Var.getScrollState() == 1;
            if (z6 != this.J) {
                this.J = z6;
                if (!z6) {
                }
            }
            float f3 = 0.0f;
            if (i > 0 && an3Var.X != 0.0f) {
                aVar7 = ((e) an3Var).actionBar;
                if (aVar7 != null) {
                    aVar8 = ((e) an3Var).actionBar;
                }
                float f4 = an3Var.X - i;
                if (f4 < 0.0f) {
                    i6 = (int) (-f4);
                } else {
                    f3 = f4;
                }
                an3Var.i5(zm3Var, f3);
                return super.n0(i6, jj2Var, zh9Var);
            }
            if (an3Var.O && an3Var.d3 == 0) {
                aVar5 = ((e) an3Var).actionBar;
                if (aVar5 != null) {
                    aVar6 = ((e) an3Var).actionBar;
                }
                z = true;
                int paddingTop = zm3Var.a.getPaddingTop();
                M = (z || an3Var.K3.c() || an3Var.V) ? paddingTop : paddingTop - nm.M(81.0f);
                if (an3Var.V && zm3Var.s == 0 && !an3Var.q2 && an3Var.b3 == 0) {
                    if (an3Var.d3 == 0) {
                        mk7 messagesController = an3Var.getMessagesController();
                        messagesController.getClass();
                        if (apa.m1) {
                            ?? r202 = 1;
                            boolean z7 = z;
                            z2 = z7;
                            z3 = r202;
                            if (messagesController.W.f(2305843009213693953L) != null) {
                                z2 = z7;
                                z3 = r202;
                                if (zm3Var.w == 2) {
                                    i2 = 1;
                                    z5 = z7;
                                    z4 = r202;
                                    if ((i2 == 0 || (z5 && !an3Var.K3.c())) && i < 0) {
                                        zm3Var.a.setOverScrollMode(0);
                                        int K0 = zm3Var.c.K0();
                                        f = 1.0f;
                                        ?? r11 = (K0 == 0 || (m = zm3Var.c.m(K0)) == null || m.getBottom() - M > nm.M(1.0f)) ? K0 : z4;
                                        if (!z6) {
                                            if (r11 != 0 || i2 == 0) {
                                                i3 = -1;
                                                if (((r11 == z4 && i2 != 0) || r11 == 0) && z5 && z6 && !an3Var.K3.c()) {
                                                    float f5 = an3Var.R;
                                                    wm3 wm3Var2 = zm3Var.a;
                                                    if (f5 == 0.0f) {
                                                        wm3Var2.setOverScrollMode(0);
                                                    } else {
                                                        wm3Var2.setOverScrollMode(2);
                                                    }
                                                    i4 = (int) (i * 0.3f);
                                                }
                                            } else {
                                                View m2 = zm3Var.c.m(r11);
                                                float top = ((m2.getTop() - paddingTop) / m2.getMeasuredHeight()) + 1.0f;
                                                if (top > 1.0f) {
                                                    top = 1.0f;
                                                }
                                                zm3Var.a.setOverScrollMode(2);
                                                i4 = (int) mob.B(top, 0.25f, 0.45f, i);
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
                                            if (zm3Var.s == 0) {
                                                viewOffset = ((int) zm3Var.a.getViewOffset()) - i;
                                                if (viewOffset >= 0.0f) {
                                                }
                                                zm3Var.a.setViewsOffset(f2);
                                            }
                                            if (zm3Var.s == 0) {
                                            }
                                            n0 = super.n0(i3, jj2Var, zh9Var);
                                            if (n0 == 0) {
                                                an3Var.i5(zm3Var, an3Var.X - (an3Var.I0.getOverScrollCoef() * i));
                                            }
                                            return n0;
                                        }
                                        View m3 = zm3Var.c.m(r11);
                                        if (m3 != null && r11 < 10) {
                                            int i7 = 0;
                                            while (i2 < r11) {
                                                hl3 hl3Var = zm3Var.d;
                                                if (((jn3) hl3Var.Q.get(i2)).a == 0) {
                                                    if (!((jn3) hl3Var.Q.get(i2)).f || hl3Var.N) {
                                                        M2 = nm.M(apa.l1 ? 76.0f : 70.0f);
                                                    } else {
                                                        M2 = nm.M(apa.l1 ? 86.0f : 91.0f);
                                                    }
                                                    i5 = M2 + 1;
                                                } else {
                                                    i5 = 0;
                                                }
                                                i7 += i5;
                                                i2++;
                                            }
                                            int i8 = (-(m3.getTop() - M)) + i7;
                                            if (!an3Var.K3.c()) {
                                                aVar3 = ((e) an3Var).actionBar;
                                                if (aVar3 != null) {
                                                    aVar4 = ((e) an3Var).actionBar;
                                                }
                                                i8 -= nm.M(48.0f);
                                            }
                                            if (z5 && ((((ValueAnimator) zm3Var.b.c) != null || an3Var.I0.g()) && !an3Var.K3.c() && !an3Var.V)) {
                                                i8 += nm.M(81.0f);
                                            }
                                            if ((((ValueAnimator) zm3Var.b.c) != null || an3Var.I0.g()) && !an3Var.K3.c() && !an3Var.V) {
                                                aVar = ((e) an3Var).actionBar;
                                                if (aVar != null) {
                                                    aVar2 = ((e) an3Var).actionBar;
                                                }
                                                i8 += nm.M(48.0f);
                                            }
                                            if (i8 < Math.abs(i)) {
                                                i3 = -i8;
                                                if (zm3Var.s == 0 && zm3Var.a.getViewOffset() != 0.0f && i > 0 && z6) {
                                                    viewOffset = ((int) zm3Var.a.getViewOffset()) - i;
                                                    if (viewOffset >= 0.0f) {
                                                        i3 = (int) viewOffset;
                                                        f2 = 0.0f;
                                                    } else {
                                                        f2 = viewOffset;
                                                        i3 = 0;
                                                    }
                                                    zm3Var.a.setViewsOffset(f2);
                                                }
                                                if (zm3Var.s == 0 || zm3Var.w == 0 || !an3Var.F3() || an3Var.V) {
                                                    n0 = super.n0(i3, jj2Var, zh9Var);
                                                    if (n0 == 0 && i < 0 && z6 && !an3Var.K3.c() && z5 && an3Var.z3 == 0.0f) {
                                                        an3Var.i5(zm3Var, an3Var.X - (an3Var.I0.getOverScrollCoef() * i));
                                                    }
                                                    return n0;
                                                }
                                                int n02 = super.n0(i3, jj2Var, zh9Var);
                                                gl3 gl3Var2 = zm3Var.n;
                                                if (gl3Var2 != null) {
                                                    gl3Var2.a = n02;
                                                }
                                                int K02 = zm3Var.c.K0();
                                                View m4 = K02 == 0 ? zm3Var.c.m(K02) : null;
                                                if (K02 != 0 || m4 == null || m4.getBottom() - M < nm.M(4.0f)) {
                                                    an3Var.i3 = 0L;
                                                    an3Var.k3 = false;
                                                    boolean z9 = zm3Var.w != 2;
                                                    zm3Var.w = (byte) 2;
                                                    if (z9 && nm.E1()) {
                                                        nm.k2(fj6.M0(2131754920, null));
                                                    }
                                                    gl3 gl3Var3 = zm3Var.n;
                                                    if (gl3Var3 != null) {
                                                        ValueAnimator valueAnimator = gl3Var3.z;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.cancel();
                                                        }
                                                        yi3 yi3Var = gl3Var3.H;
                                                        if (yi3Var != null) {
                                                            yi3Var.removeCallbacks(gl3Var3.d0);
                                                        }
                                                        gl3Var3.x = 0.0f;
                                                        gl3Var3.y = false;
                                                        gl3Var3.e0 = false;
                                                        zm3Var.n.f(0.0f);
                                                        zm3Var.n.I = zm3Var.a;
                                                    }
                                                } else {
                                                    if (an3Var.i3 == 0) {
                                                        an3Var.i3 = System.currentTimeMillis();
                                                    }
                                                    if (zm3Var.w == 2 && (gl3Var = zm3Var.n) != null) {
                                                        gl3Var.g();
                                                    }
                                                    if (z5 && !an3Var.K3.c() && !an3Var.V) {
                                                        M += nm.M(81.0f);
                                                    }
                                                    float top2 = ((m4.getTop() - M) / m4.getMeasuredHeight()) + f;
                                                    if (top2 > f) {
                                                        top2 = f;
                                                    }
                                                    boolean z10 = top2 > 0.85f && System.currentTimeMillis() - an3Var.i3 > 220;
                                                    if (an3Var.k3 != z10) {
                                                        an3Var.k3 = z10;
                                                        if (zm3Var.w == 2) {
                                                            try {
                                                                zm3Var.a.performHapticFeedback(3, 2);
                                                            } catch (Exception unused) {
                                                            }
                                                            gl3 gl3Var4 = zm3Var.n;
                                                            if (gl3Var4 != null) {
                                                                gl3Var4.a(z10);
                                                            }
                                                        }
                                                    }
                                                    if (zm3Var.w == 2 && i3 - n02 != 0 && i < 0 && z6) {
                                                        zm3Var.a.setViewsOffset(oq1.f(i, 0.2f, f - (zm3Var.a.getViewOffset() / nm.M(72.0f)), zm3Var.a.getViewOffset()));
                                                    }
                                                    gl3 gl3Var5 = zm3Var.n;
                                                    if (gl3Var5 != null) {
                                                        gl3Var5.f(top2);
                                                        zm3Var.n.I = zm3Var.a;
                                                    }
                                                }
                                                if (m4 != null) {
                                                    m4.invalidate();
                                                }
                                                if (zm3Var.w == 1 && n02 == 0 && i < 0 && z6 && !an3Var.K3.c() && z5 && an3Var.z3 == 0.0f) {
                                                    an3Var.i5(zm3Var, an3Var.X - (nm.V1(0.2f, 0.5f, an3Var.I0.r0) * i));
                                                }
                                                return n02;
                                            }
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    i3 = i;
                                    if (zm3Var.s == 0) {
                                    }
                                    if (zm3Var.s == 0) {
                                    }
                                    n0 = super.n0(i3, jj2Var, zh9Var);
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
                            zm3Var.a.setOverScrollMode(0);
                            int K03 = zm3Var.c.K0();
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
                zm3Var.a.setOverScrollMode(0);
                int K032 = zm3Var.c.K0();
                f = 1.0f;
                if (K032 == 0) {
                }
                if (!z6) {
                }
            }
            z = false;
            int paddingTop2 = zm3Var.a.getPaddingTop();
            if (z) {
            }
            if (an3Var.V) {
            }
            r20 = 1;
            z2 = z;
            z3 = r20;
            i2 = 0;
            z5 = z2;
            z4 = z3;
            if (i2 == 0) {
            }
            zm3Var.a.setOverScrollMode(0);
            int K0322 = zm3Var.c.K0();
            f = 1.0f;
            if (K0322 == 0) {
            }
            if (!z6) {
            }
        }
        return 0;
    }

    @Override // nh9
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        if (this.M.F3() && i == 1) {
            super.u0(recyclerView, zh9Var, i);
            return;
        }
        zb6 zb6Var = new zb6(recyclerView.getContext(), 0);
        zb6Var.a = i;
        v0(zb6Var);
    }
}
