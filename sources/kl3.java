// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kl3 extends psa {
    public final Paint q0;
    public int r0;
    public int s0;
    public int t0;
    public VelocityTracker u0;
    public final Rect v0;
    public boolean w0;
    public final sk2 x0;
    public final /* synthetic */ rl3 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl3(rl3 rl3Var, Context context) {
        super(context, null);
        this.y0 = rl3Var;
        this.q0 = new Paint(1);
        this.v0 = new Rect();
        this.x0 = new sk2(new uu2(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r13.b() == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        r13 = es7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        r13 = es7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (xtb.I.o() == false) goto L17;
     */
    @Override // psa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        int i;
        stb stbVar;
        stb stbVar2;
        int i2;
        stb stbVar3;
        if (Build.VERSION.SDK_INT >= 29 && mka.f()) {
            rl3 rl3Var = this.y0;
            if (rl3Var.r4 != null) {
                i = ((e) rl3Var).currentAccount;
                stbVar = ((e) rl3Var).resourceProvider;
                if (i0e.d(i, stbVar)) {
                    stbVar2 = ((e) rl3Var).resourceProvider;
                    if (stbVar2 != null) {
                        stbVar3 = ((e) rl3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    rl3Var.r4.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                    canvas.restore();
                    int alpha = paint.getAlpha();
                    paint.setAlpha(i2);
                    canvas.drawRect(rect, paint);
                    paint.setAlpha(alpha);
                    return;
                }
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // psa
    public final void K(Canvas canvas, ArrayList arrayList) {
        yk3 yk3Var;
        mc9 m;
        rl3 rl3Var = this.y0;
        if (rl3Var.s3 && (yk3Var = rl3Var.D0) != null && yk3Var.getVisibility() == 0) {
            yk3 yk3Var2 = rl3Var.D0;
            View[] viewArr = yk3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (m = woc.m(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < m.getChildCount(); i2++) {
                        View childAt = m.getChildAt(i2);
                        if (childAt.getY() < ol.M(100.0f) + ol.M(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + m.getY() + viewArr[i].getY() + yk3Var2.getY());
                            childAt.draw(canvas);
                            canvas.restoreToCount(save);
                        }
                    }
                }
            }
        }
    }

    @Override // psa
    public final void L() {
        e25 e25Var;
        super.L();
        e25Var = ((e) this.y0).glassEngine;
        e25Var.g();
    }

    @Override // psa
    public final boolean O() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z() {
        AnimatorSet animatorSet;
        rl3 rl3Var = this.y0;
        if (!rl3Var.j3) {
            return false;
        }
        boolean z = rl3Var.m3;
        ql3[] ql3VarArr = rl3Var.f0;
        if (!z) {
            if (Math.abs(ql3VarArr[1].getTranslationX()) < 1.0f) {
                rl3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (rl3Var.k3 ? -1 : 1));
                rl3Var.f0[1].setTranslationX(0.0f);
                rl3Var.j5(true);
                animatorSet = rl3Var.i3;
                if (animatorSet != null) {
                }
                rl3Var.j3 = false;
            }
            return rl3Var.j3;
        }
        if (Math.abs(ql3VarArr[0].getTranslationX()) < 1.0f) {
            rl3Var.f0[0].setTranslationX(0.0f);
            rl3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (rl3Var.k3 ? 1 : -1));
            rl3Var.j5(true);
            animatorSet = rl3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                rl3Var.i3 = null;
            }
            rl3Var.j3 = false;
        }
        return rl3Var.j3;
    }

    public final int a0() {
        a aVar;
        rl3 rl3Var = this.y0;
        aVar = ((e) rl3Var).actionBar;
        float height = aVar.getHeight();
        jk3 jk3Var = rl3Var.H3;
        float f = (jk3Var == null || !jk3Var.c()) ? 0.0f : rl3Var.H3.e;
        if (rl3Var.L) {
            height = jg4.A(1.0f, rl3Var.w3, (1.0f - f) * (1.0f - rl3Var.z1) * ol.M(81.0f), height);
        }
        return (int) jg4.A(1.0f, f, (1.0f - rl3Var.z1) * (1.0f - rl3Var.w3) * ol.M(48.0f), height + rl3Var.U);
    }

    public final int b0() {
        rl3 rl3Var = this.y0;
        float f = rl3Var.O;
        jk3 jk3Var = rl3Var.H3;
        return (int) jg4.A(1.0f, rl3Var.z1, jg4.z(1.0f, (jk3Var == null || !jk3Var.c()) ? 0.0f : rl3Var.H3.e, 1.0f - rl3Var.w3, f), -getY());
    }

    public final boolean c0(MotionEvent motionEvent, boolean z) {
        a aVar;
        rl3 rl3Var = this.y0;
        fl3 fl3Var = rl3Var.A0;
        int i = fl3Var.l0.get(fl3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        rl3Var.p3 = false;
        rl3Var.o3 = true;
        this.s0 = (int) (motionEvent.getX() + rl3Var.l3);
        aVar = ((e) rl3Var).actionBar;
        aVar.setEnabled(false);
        rl3Var.A0.setEnabled(false);
        ql3 ql3Var = rl3Var.f0[1];
        ql3Var.h = i;
        ql3Var.setVisibility(0);
        rl3Var.k3 = z;
        rl3Var.j5(false);
        rl3Var.n5(true);
        ql3[] ql3VarArr = rl3Var.f0;
        if (z) {
            ql3VarArr[1].setTranslationX(ql3VarArr[0].getMeasuredWidth());
            return true;
        }
        ql3VarArr[1].setTranslationX(-ql3VarArr[0].getMeasuredWidth());
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r1 == 1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0200  */
    @Override // psa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        e25 e25Var;
        boolean z;
        float f;
        boolean z2;
        Canvas canvas2;
        jk3 jk3Var;
        el3 el3Var;
        float f2;
        tb tbVar;
        float alpha;
        float f3;
        el3 el3Var2;
        float f4;
        a aVar;
        jk3 jk3Var2;
        rl3 rl3Var = this.y0;
        Paint paint = rl3Var.h1;
        e25Var = ((e) rl3Var).glassEngine;
        e25Var.g();
        if (rl3Var.R && (((jk3Var2 = rl3Var.H3) == null || !jk3Var2.c()) && rl3Var.w3 == 0.0f)) {
            rl3Var.R = false;
            int i = (rl3Var.y3() && rl3Var.f0[0].s == 0) ? 1 : 0;
            nl3 nl3Var = rl3Var.f0[0].a;
            boolean z3 = rl3Var.S;
            if (z3) {
                if (!rl3Var.d1) {
                    if (i == 0) {
                        rl3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        pd9 M = nl3Var.M(0, false);
                        if (M == null) {
                            rl3Var.S = false;
                        } else {
                            View view = M.a;
                            if (view.getBottom() <= nl3Var.getPaddingTop() - ol.M(81.0f)) {
                                rl3Var.S = false;
                            } else if (view.getTop() >= nl3Var.getPaddingTop()) {
                                rl3Var.S = false;
                            }
                        }
                        if (rl3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            pd9 M2 = nl3Var.M(i, false);
            if (M2 != null) {
                float paddingTop = nl3Var.getPaddingTop() - M2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f5 = -paddingTop;
                    float f6 = -rl3Var.q3();
                    if (f5 < f6) {
                        f5 = f6;
                    } else if (f5 > 0.0f) {
                        f5 = 0.0f;
                    }
                    rl3Var.W4(f5);
                } else {
                    rl3Var.W4(0.0f);
                }
            } else {
                rl3Var.W4(-rl3Var.q3());
            }
        }
        int a0 = a0();
        z = ((e) rl3Var).inPreviewMode;
        int b0 = z ? ol.m : b0();
        int i2 = b0 + a0;
        rl3Var.H3.setCurrentTop(i2);
        boolean z4 = rl3Var.u3;
        Rect rect = this.v0;
        Paint paint2 = this.q0;
        if (z4) {
            float f7 = rl3Var.z1;
            if (f7 == 1.0f) {
                paint2.setColor(rl3Var.getThemedColor(xtb.d6));
            } else if (f7 == 0.0f && (el3Var2 = rl3Var.Y) != null) {
                el3Var2.setTranslationY(rl3Var.u3() + rl3Var.O);
            }
            rect.set(0, b0, getMeasuredWidth(), i2 - ol.M(rl3Var.z1 * 2.0f));
            float f8 = rl3Var.z1;
            if (f8 < 0.0f) {
                if (f8 == 1.0f) {
                    paint = paint2;
                }
                f4 = 2.0f;
                f = 1.0f;
                I(canvas, 0.0f, this.v0, paint, true);
            } else {
                f4 = 2.0f;
                f = 1.0f;
            }
            float f9 = rl3Var.z1;
            if (f9 > 0.0f && f9 < f) {
                paint2.setColor(rl3Var.getThemedColor(xtb.d6));
                if (!rl3Var.s3 && rl3Var.t3) {
                    rect.set(0, b0, getMeasuredWidth(), i2 - ol.M(rl3Var.z1 * f4));
                    I(canvas, 0.0f, this.v0, paint2, true);
                }
                el3 el3Var3 = rl3Var.Y;
                if (el3Var3 != null) {
                    aVar = ((e) rl3Var).actionBar;
                    int height = aVar.getHeight();
                    el3Var3.setTranslationY(rl3Var.u3() + (i2 - (height + (rl3Var.A0 != null ? r3.getMeasuredHeight() : 0))));
                }
            }
        } else {
            f = 1.0f;
            z2 = ((e) rl3Var).inPreviewMode;
            if (!z2) {
                if (rl3Var.w3 > 0.0f) {
                    paint2.setColor(rl3Var.getThemedColor(xtb.d6));
                    rect.set(0, Math.max(0, b0), getMeasuredWidth(), i2 - ol.M(rl3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    I(canvas2, 0.0f, this.v0, paint2, true);
                } else {
                    rect.set(0, Math.max(0, b0), getMeasuredWidth(), i2 - ol.M(rl3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    I(canvas2, 0.0f, this.v0, paint, true);
                }
                rl3Var.z3 = 0.0f;
                rl3Var.y3 = 0.0f;
                float min = 0.0f - Math.min((ol.M(48.0f) + ol.M(!rl3Var.L ? 81.0f : 0.0f)) + rl3Var.O, rl3Var.w3 * (ol.M(48.0f) + ol.M(!rl3Var.L ? 81.0f : 0.0f)));
                rl3Var.z3 = min;
                rl3Var.y3 = min;
                jk3Var = rl3Var.H3;
                if (jk3Var == null && jk3Var.c()) {
                    float f10 = rl3Var.H3.e;
                    float q3 = rl3Var.z3 - ((rl3Var.q3() + rl3Var.O) * f10);
                    rl3Var.z3 = q3;
                    rl3Var.y3 = q3;
                    float i3 = rl3Var.H0 ? f - Utilities.i(f10 / 0.5f, f, 0.0f) : f;
                    fl3 fl3Var = rl3Var.A0;
                    if (fl3Var != null && fl3Var.getVisibility() == 0) {
                        rl3Var.z3 -= (f - rl3Var.r.e) * rl3Var.A0.getMeasuredHeight();
                    }
                    el3 el3Var4 = rl3Var.Y;
                    if (el3Var4 != null) {
                        el3Var4.setTranslationY(rl3Var.u3() + ol.S1(rl3Var.O + rl3Var.z3, -ol.M(rl3Var.L ? 81.0f : 0.0f), f10));
                    }
                    if (rl3Var.E) {
                        float f11 = rl3Var.F ? 0.0f : rl3Var.O;
                        f3 = -ol.S1(-f11, f11, rl3Var.H3.e);
                    } else {
                        f3 = 0.0f;
                    }
                    rl3Var.f0[0].setTranslationY(f3 - (((rl3Var.L ? ol.M(81.0f) + 0.0f : 0.0f) + ol.M(48.0f)) * rl3Var.H3.e));
                    f2 = i3;
                } else {
                    el3Var = rl3Var.Y;
                    if (el3Var != null) {
                        el3Var.setTranslationY(ol.S1(((rl3Var.O + rl3Var.z3) + rl3Var.U) - ol.M(4.0f), -ol.M((rl3Var.L ? 81 : 0) + 48), rl3Var.z1));
                    }
                    f2 = f;
                }
                rl3Var.o5();
                rl3Var.D5(f2);
                super.dispatchDraw(canvas);
                rl3Var.l3(canvas2, i2);
                tbVar = rl3Var.L0;
                if (tbVar != null && tbVar.getVisibility() == 0) {
                    alpha = rl3Var.L0.getAlpha();
                    tb tbVar2 = rl3Var.L0;
                    if (alpha != f) {
                        tbVar2.draw(canvas2);
                    } else if (tbVar2.getAlpha() != 0.0f) {
                        Canvas canvas3 = canvas2;
                        canvas3.saveLayerAlpha(rl3Var.L0.getLeft(), rl3Var.L0.getTop(), rl3Var.L0.getRight(), rl3Var.L0.getBottom(), (int) (rl3Var.L0.getAlpha() * 255.0f), 31);
                        canvas2 = canvas3;
                        canvas2.translate(rl3Var.L0.getLeft(), rl3Var.L0.getTop());
                        rl3Var.L0.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!rl3Var.X && rl3Var.a3 == 0) {
                    ol.P(canvas2, this, rl3Var.getThemedColor(xtb.d6), rl3Var.m4, f);
                }
                rl3Var.W = true;
            }
        }
        canvas2 = canvas;
        rl3Var.z3 = 0.0f;
        rl3Var.y3 = 0.0f;
        float min2 = 0.0f - Math.min((ol.M(48.0f) + ol.M(!rl3Var.L ? 81.0f : 0.0f)) + rl3Var.O, rl3Var.w3 * (ol.M(48.0f) + ol.M(!rl3Var.L ? 81.0f : 0.0f)));
        rl3Var.z3 = min2;
        rl3Var.y3 = min2;
        jk3Var = rl3Var.H3;
        if (jk3Var == null) {
        }
        el3Var = rl3Var.Y;
        if (el3Var != null) {
        }
        f2 = f;
        rl3Var.o5();
        rl3Var.D5(f2);
        super.dispatchDraw(canvas);
        rl3Var.l3(canvas2, i2);
        tbVar = rl3Var.L0;
        if (tbVar != null) {
            alpha = rl3Var.L0.getAlpha();
            tb tbVar22 = rl3Var.L0;
            if (alpha != f) {
            }
        }
        if (!rl3Var.X) {
            ol.P(canvas2, this, rl3Var.getThemedColor(xtb.d6), rl3Var.m4, f);
        }
        rl3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.x0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        rl3 rl3Var = this.y0;
        if (view == rl3Var.L0) {
            return true;
        }
        if (psa.p0) {
            return super.drawChild(canvas, view, j);
        }
        ql3[] ql3VarArr = rl3Var.f0;
        if (view == ql3VarArr[0] || ((ql3VarArr.length > 1 && view == ql3VarArr[1]) || view == rl3Var.L1 || view == rl3Var.A0)) {
            canvas.save();
            if (view != rl3Var.L1 && view != rl3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + b0() + a0(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = rl3Var.d4;
            if (f != 1.0f) {
                if (rl3Var.e4) {
                    canvas.translate((1.0f - rl3Var.d4) * ol.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = ny6.B(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - rl3Var.d4) * (-ol.M(4.0f)), 0.0f);
                    canvas.scale(B, B, 0.0f, (-getY()) + rl3Var.O + a0());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) rl3Var).actionBar;
        if (view != aVar || rl3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (rl3Var.e4) {
            canvas.translate((1.0f - rl3Var.d4) * ol.M(40.0f) * (-1), 0.0f);
        } else {
            float B2 = ny6.B(1.0f, rl3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - rl3Var.d4) * (-ol.M(4.0f)), 0.0f);
            aVar2 = ((e) rl3Var).actionBar;
            canvas.scale(B2, B2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? ol.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm bmVar = this.y0.F3;
        if (bmVar != null) {
            bmVar.a();
        }
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm bmVar = this.y0.F3;
        if (bmVar != null) {
            bmVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        fl3 fl3Var;
        int actionMasked = motionEvent.getActionMasked();
        rl3 rl3Var = this.y0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) rl3Var).actionBar;
            if (aVar.B()) {
                rl3Var.a1 = true;
            }
        }
        return Z() || ((fl3Var = rl3Var.A0) != null && fl3Var.Q) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        rl3 rl3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        gk3 gk3Var;
        gk3 gk3Var2;
        a aVar2;
        a aVar3;
        kl3 kl3Var = this;
        int childCount = kl3Var.getChildCount();
        int R = kl3Var.R();
        int i11 = 0;
        kl3Var.setBottomClip(0);
        int measuredWidth = kl3Var.getMeasuredWidth();
        int measuredHeight = kl3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            rl3Var = kl3Var.y0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = kl3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & es7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + kl3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != rl3Var.Y || childAt == rl3Var.a0 || childAt == (gk3Var2 = rl3Var.F0)) {
                            aVar = ((e) rl3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != rl3Var.Y && childAt != rl3Var.F0 && childAt != rl3Var.a0) {
                                i10 += ol.M(48.0f);
                            }
                            if (rl3Var.L && childAt == rl3Var.Y) {
                                i10 = ol.M(81.0f) + i10;
                            }
                            gk3Var = rl3Var.F0;
                            if (childAt == gk3Var && gk3Var.getPremiumHint() != null) {
                                rl3Var.F0.getPremiumHint().layout(i7, z00.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, rl3Var.F0.getPremiumHint().getMeasuredHeight() + z00.A(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == rl3Var.Y) {
                                i10 += ol.M(2.0f);
                            }
                        } else if (childAt == rl3Var.D0) {
                            i10 = -ol.M(rl3Var.a);
                        } else if (childAt instanceof cb3) {
                            aVar3 = ((e) rl3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof ql3) {
                            i10 = i11;
                        } else if (childAt == rl3Var.L1 || childAt == rl3Var.M1 || childAt == rl3Var.A0) {
                            aVar2 = ((e) rl3Var).actionBar;
                            i10 = ol.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (gk3Var2 != null && gk3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != rl3Var.Y) {
                    }
                    aVar = ((e) rl3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != rl3Var.Y) {
                        i10 += ol.M(48.0f);
                    }
                    if (rl3Var.L) {
                        i10 = ol.M(81.0f) + i10;
                    }
                    gk3Var = rl3Var.F0;
                    if (childAt == gk3Var) {
                        rl3Var.F0.getPremiumHint().layout(i7, z00.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, rl3Var.F0.getPremiumHint().getMeasuredHeight() + z00.A(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == rl3Var.Y) {
                    }
                    childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                } else {
                    i5 = measuredWidth - measuredWidth2;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i14 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != rl3Var.Y) {
                }
                aVar = ((e) rl3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != rl3Var.Y) {
                }
                if (rl3Var.L) {
                }
                gk3Var = rl3Var.F0;
                if (childAt == gk3Var) {
                }
                if (childAt == rl3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            kl3Var = this;
        }
        yk3 yk3Var = rl3Var.D0;
        if (yk3Var != null) {
            yk3Var.setKeyboardHeight(R);
        }
        S();
        rl3Var.u5();
        rl3Var.o5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        rl3 rl3Var = this.y0;
        byte b = rl3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        r7 r7Var = rl3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) rl3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? ol.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) rl3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int R = R();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) rl3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof cb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = ol.M(10.0f);
                        int M2 = ol.M(2.0f) + size3;
                        aVar4 = ((e) rl3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof ql3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = ol.M(2.0f) + size2;
                        if (rl3Var.H3.c()) {
                            if (rl3Var.x) {
                                M3 = ol.M(50.0f) + M3;
                            }
                            if (rl3Var.L) {
                                M3 = ol.M(81.0f) + M3;
                            }
                            M3 = ol.M(48.0f) + M3;
                        }
                        int i4 = M3 + rl3Var.Q;
                        if (rl3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = rl3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(ol.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        yk3 yk3Var = rl3Var.D0;
                        if (childAt == yk3Var) {
                            yk3Var.setTranslationY(rl3Var.J0);
                            rl3Var.D0.s0.setKeyboardHeight(R);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(ol.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            rl3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = ol.Q;
                            aVar3 = ((e) rl3Var).actionBar;
                            rect.set(0, (ol.M(b) + aVar3.getMeasuredHeight()) - ol.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            zj3 zj3Var = rl3Var.D1;
                            if (zj3Var == null || !zj3Var.V0(childAt)) {
                                if (childAt == rl3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = rl3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    rl3Var.H3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(ol.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!ol.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (ol.P1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(320.0f), getPaddingTop() + (size2 - ol.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - ol.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.w0) {
            post(new jl3(this, (byte) 1));
            this.w0 = z;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
    
        if (r3 == 8) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ro5 ro5Var;
        fl3 fl3Var;
        ro5 ro5Var2;
        ro5 ro5Var3;
        ro5 ro5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        ob2 ob2Var;
        rl3 rl3Var = this.y0;
        ro5Var = ((e) rl3Var).parentLayout;
        Object[] objArr = 0;
        if (ro5Var != null && (fl3Var = rl3Var.A0) != null && !fl3Var.n && !rl3Var.l2 && !rl3Var.H3.c()) {
            ro5Var2 = ((e) rl3Var).parentLayout;
            if (!((ActionBarLayout) ro5Var2).h()) {
                ro5Var3 = ((e) rl3Var).parentLayout;
                if (!((ActionBarLayout) ro5Var3).w()) {
                    ro5Var4 = ((e) rl3Var).parentLayout;
                    if (!((ActionBarLayout) ro5Var4).n && (motionEvent == null || rl3Var.o3 || (motionEvent.getY() > a0() + b0() && ((ob2Var = rl3Var.A1) == null || ob2Var.getVisibility() != 0 || motionEvent.getY() < rl3Var.A1.getY())))) {
                        if (rl3Var.T0 != 3) {
                            i = ((e) rl3Var).currentAccount;
                            if (mka.m(i) != 5) {
                                i2 = ((e) rl3Var).currentAccount;
                                if (mka.m(i2) == 2) {
                                    ql3 ql3Var = rl3Var.f0[0];
                                    if (ql3Var != null) {
                                        int i3 = ql3Var.d.h;
                                        if (i3 != 7) {
                                        }
                                    }
                                }
                            }
                        }
                        if (motionEvent != null) {
                            VelocityTracker velocityTracker = this.u0;
                            if (velocityTracker == null) {
                                velocityTracker = VelocityTracker.obtain();
                                this.u0 = velocityTracker;
                            }
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && Z()) {
                            rl3Var.o3 = true;
                            this.r0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.s0 = x;
                            boolean z2 = rl3Var.k3;
                            ql3[] ql3VarArr = rl3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = rl3Var.f0[0].getTranslationX() + ql3VarArr[0].getMeasuredWidth();
                                ql3[] ql3VarArr2 = rl3Var.f0;
                                if (f3 < translationX) {
                                    rl3Var.l3 = ql3VarArr2[0].getTranslationX();
                                } else {
                                    ql3 ql3Var2 = ql3VarArr2[0];
                                    ql3 ql3Var3 = ql3VarArr2[1];
                                    ql3VarArr2[0] = ql3Var3;
                                    ql3VarArr2[1] = ql3Var2;
                                    rl3Var.k3 = false;
                                    rl3Var.l3 = ql3Var3.getTranslationX();
                                    rl3Var.A0.j(1.0f, rl3Var.f0[0].h);
                                    rl3Var.A0.j(rl3Var.l3 / r10[0].getMeasuredWidth(), rl3Var.f0[1].h);
                                    rl3Var.n5(true);
                                    rl3Var.f0[0].d.getClass();
                                    rl3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = rl3Var.f0[1].getTranslationX() + ql3VarArr[1].getMeasuredWidth();
                                ql3[] ql3VarArr3 = rl3Var.f0;
                                if (f3 < translationX2) {
                                    ql3 ql3Var4 = ql3VarArr3[0];
                                    ql3 ql3Var5 = ql3VarArr3[1];
                                    ql3VarArr3[0] = ql3Var5;
                                    ql3VarArr3[1] = ql3Var4;
                                    rl3Var.k3 = true;
                                    rl3Var.l3 = ql3Var5.getTranslationX();
                                    rl3Var.A0.j(1.0f, rl3Var.f0[0].h);
                                    rl3Var.A0.j((-rl3Var.l3) / r10[0].getMeasuredWidth(), rl3Var.f0[1].h);
                                    rl3Var.n5(true);
                                    rl3Var.f0[0].d.getClass();
                                    rl3Var.f0[1].d.getClass();
                                } else {
                                    rl3Var.l3 = ql3VarArr3[0].getTranslationX();
                                }
                            }
                            rl3Var.i3.removeAllListeners();
                            rl3Var.i3.cancel();
                            rl3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            rl3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !rl3Var.o3 && !rl3Var.p3 && rl3Var.A0.getVisibility() == 0) {
                            this.r0 = motionEvent.getPointerId(0);
                            rl3Var.p3 = true;
                            this.s0 = (int) motionEvent.getX();
                            this.t0 = (int) motionEvent.getY();
                            this.u0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.r0) {
                            int x2 = (int) ((motionEvent.getX() - this.s0) + rl3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.t0);
                            if (rl3Var.o3 && (!rl3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!c0(motionEvent, x2 < 0)) {
                                    rl3Var.p3 = true;
                                    rl3Var.o3 = false;
                                    rl3Var.f0[0].setTranslationX(0.0f);
                                    rl3Var.f0[1].setTranslationX(rl3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    rl3Var.A0.j(0.0f, rl3Var.f0[1].h);
                                }
                            }
                            if (rl3Var.p3 && !rl3Var.o3) {
                                float a1 = ol.a1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.s0);
                                if (Math.abs(x3) >= a1 && Math.abs(x3) > abs) {
                                    c0(motionEvent, x2 < 0);
                                }
                            } else if (rl3Var.o3) {
                                rl3Var.f0[0].setTranslationX(x2);
                                boolean z3 = rl3Var.k3;
                                ql3[] ql3VarArr4 = rl3Var.f0;
                                if (z3) {
                                    ql3VarArr4[1].setTranslationX(ql3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    ql3VarArr4[1].setTranslationX(x2 - ql3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / rl3Var.f0[0].getMeasuredWidth();
                                ql3 ql3Var6 = rl3Var.f0[1];
                                if (ql3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    rl3Var.A0.n(rl3Var.f0[1].h);
                                    ol.e3(new jl3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                rl3Var.A0.j(abs2, ql3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.r0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.u0.computeCurrentVelocity(1000, rl3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.u0.getXVelocity();
                                f2 = this.u0.getYVelocity();
                                if (!rl3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    c0(motionEvent, f < 0.0f);
                                }
                            }
                            if (rl3Var.o3) {
                                float x4 = rl3Var.f0[0].getX();
                                rl3Var.i3 = new AnimatorSet();
                                if (rl3Var.f0[1].F) {
                                    rl3Var.m3 = true;
                                    z = true;
                                } else if (rl3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = rl3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        rl3Var.m3 = z;
                                    } else {
                                        ql3[] ql3VarArr5 = rl3Var.f0;
                                        if (z4) {
                                            z = ql3VarArr5[1].getX() > ((float) (rl3Var.f0[0].getMeasuredWidth() >> 1));
                                            rl3Var.m3 = z;
                                        } else {
                                            z = ql3VarArr5[0].getX() < ((float) (rl3Var.f0[0].getMeasuredWidth() >> 1));
                                            rl3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) rl3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    rl3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = rl3Var.k3;
                                    AnimatorSet animatorSet = rl3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(rl3Var.f0[0], (Property<ql3, Float>) property, 0.0f), ObjectAnimator.ofFloat(rl3Var.f0[1], (Property<ql3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(rl3Var.f0[0], (Property<ql3, Float>) property, 0.0f), ObjectAnimator.ofFloat(rl3Var.f0[1], (Property<ql3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = rl3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    rl3Var.F5(rl3Var.f0[1].h, true);
                                    boolean z6 = rl3Var.k3;
                                    AnimatorSet animatorSet2 = rl3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(rl3Var.f0[0], (Property<ql3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(rl3Var.f0[1], (Property<ql3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(rl3Var.f0[0], (Property<ql3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(rl3Var.f0[1], (Property<ql3, Float>) property, 0.0f));
                                    }
                                }
                                rl3Var.i3.setInterpolator(rl3.G4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (ol.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                rl3Var.i3.setDuration(Math.max(es7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                rl3Var.i3.addListener(new ei2(this, (byte) 11));
                                rl3Var.i3.start();
                                rl3Var.j3 = true;
                                rl3Var.o3 = false;
                            } else {
                                rl3Var.p3 = false;
                                aVar = ((e) rl3Var).actionBar;
                                aVar.setEnabled(true);
                                rl3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.u0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.u0 = null;
                            }
                        }
                        return rl3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        rl3 rl3Var = this.y0;
        if (rl3Var.p3 && !rl3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
