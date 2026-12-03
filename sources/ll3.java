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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ll3 extends psa {
    public final Paint q0;
    public int r0;
    public int s0;
    public int t0;
    public VelocityTracker u0;
    public final Rect v0;
    public boolean w0;
    public final tk2 x0;
    public final /* synthetic */ sl3 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll3(sl3 sl3Var, Context context) {
        super(context, null);
        this.y0 = sl3Var;
        this.q0 = new Paint(1);
        this.v0 = new Rect();
        this.x0 = new tk2(new vu2(this));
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
    
        if (wtb.I.o() == false) goto L17;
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
            sl3 sl3Var = this.y0;
            if (sl3Var.s4 != null) {
                i = ((e) sl3Var).currentAccount;
                stbVar = ((e) sl3Var).resourceProvider;
                if (h0e.d(i, stbVar)) {
                    stbVar2 = ((e) sl3Var).resourceProvider;
                    if (stbVar2 != null) {
                        stbVar3 = ((e) sl3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    sl3Var.s4.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        zk3 zk3Var;
        mc9 m;
        sl3 sl3Var = this.y0;
        if (sl3Var.s3 && (zk3Var = sl3Var.D0) != null && zk3Var.getVisibility() == 0) {
            zk3 zk3Var2 = sl3Var.D0;
            View[] viewArr = zk3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (m = woc.m(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < m.getChildCount(); i2++) {
                        View childAt = m.getChildAt(i2);
                        if (childAt.getY() < pl.M(100.0f) + pl.M(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + m.getY() + viewArr[i].getY() + zk3Var2.getY());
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
        f25 f25Var;
        super.L();
        f25Var = ((e) this.y0).glassEngine;
        f25Var.g();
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
        sl3 sl3Var = this.y0;
        if (!sl3Var.j3) {
            return false;
        }
        boolean z = sl3Var.m3;
        rl3[] rl3VarArr = sl3Var.f0;
        if (!z) {
            if (Math.abs(rl3VarArr[1].getTranslationX()) < 1.0f) {
                sl3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (sl3Var.k3 ? -1 : 1));
                sl3Var.f0[1].setTranslationX(0.0f);
                sl3Var.j5(true);
                animatorSet = sl3Var.i3;
                if (animatorSet != null) {
                }
                sl3Var.j3 = false;
            }
            return sl3Var.j3;
        }
        if (Math.abs(rl3VarArr[0].getTranslationX()) < 1.0f) {
            sl3Var.f0[0].setTranslationX(0.0f);
            sl3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (sl3Var.k3 ? 1 : -1));
            sl3Var.j5(true);
            animatorSet = sl3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                sl3Var.i3 = null;
            }
            sl3Var.j3 = false;
        }
        return sl3Var.j3;
    }

    public final int a0() {
        a aVar;
        sl3 sl3Var = this.y0;
        aVar = ((e) sl3Var).actionBar;
        float height = aVar.getHeight();
        kk3 kk3Var = sl3Var.H3;
        float f = (kk3Var == null || !kk3Var.c()) ? 0.0f : sl3Var.H3.e;
        if (sl3Var.L) {
            height = en4.z(1.0f, sl3Var.w3, (1.0f - f) * (1.0f - sl3Var.z1) * pl.M(81.0f), height);
        }
        return (int) en4.z(1.0f, f, (1.0f - sl3Var.z1) * (1.0f - sl3Var.w3) * pl.M(48.0f), height + sl3Var.U);
    }

    public final int b0() {
        sl3 sl3Var = this.y0;
        float f = sl3Var.O;
        kk3 kk3Var = sl3Var.H3;
        return (int) en4.z(1.0f, sl3Var.z1, en4.y(1.0f, (kk3Var == null || !kk3Var.c()) ? 0.0f : sl3Var.H3.e, 1.0f - sl3Var.w3, f), -getY());
    }

    public final boolean c0(MotionEvent motionEvent, boolean z) {
        a aVar;
        sl3 sl3Var = this.y0;
        gl3 gl3Var = sl3Var.A0;
        int i = gl3Var.l0.get(gl3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        sl3Var.p3 = false;
        sl3Var.o3 = true;
        this.s0 = (int) (motionEvent.getX() + sl3Var.l3);
        aVar = ((e) sl3Var).actionBar;
        aVar.setEnabled(false);
        sl3Var.A0.setEnabled(false);
        rl3 rl3Var = sl3Var.f0[1];
        rl3Var.h = i;
        rl3Var.setVisibility(0);
        sl3Var.k3 = z;
        sl3Var.j5(false);
        sl3Var.n5(true);
        rl3[] rl3VarArr = sl3Var.f0;
        if (z) {
            rl3VarArr[1].setTranslationX(rl3VarArr[0].getMeasuredWidth());
            return true;
        }
        rl3VarArr[1].setTranslationX(-rl3VarArr[0].getMeasuredWidth());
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
        f25 f25Var;
        boolean z;
        float f;
        boolean z2;
        Canvas canvas2;
        kk3 kk3Var;
        fl3 fl3Var;
        float f2;
        tb tbVar;
        float alpha;
        float f3;
        fl3 fl3Var2;
        float f4;
        a aVar;
        kk3 kk3Var2;
        sl3 sl3Var = this.y0;
        Paint paint = sl3Var.h1;
        f25Var = ((e) sl3Var).glassEngine;
        f25Var.g();
        if (sl3Var.R && (((kk3Var2 = sl3Var.H3) == null || !kk3Var2.c()) && sl3Var.w3 == 0.0f)) {
            sl3Var.R = false;
            int i = (sl3Var.y3() && sl3Var.f0[0].s == 0) ? 1 : 0;
            ol3 ol3Var = sl3Var.f0[0].a;
            boolean z3 = sl3Var.S;
            if (z3) {
                if (!sl3Var.d1) {
                    if (i == 0) {
                        sl3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        pd9 M = ol3Var.M(0, false);
                        if (M == null) {
                            sl3Var.S = false;
                        } else {
                            View view = M.a;
                            if (view.getBottom() <= ol3Var.getPaddingTop() - pl.M(81.0f)) {
                                sl3Var.S = false;
                            } else if (view.getTop() >= ol3Var.getPaddingTop()) {
                                sl3Var.S = false;
                            }
                        }
                        if (sl3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            pd9 M2 = ol3Var.M(i, false);
            if (M2 != null) {
                float paddingTop = ol3Var.getPaddingTop() - M2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f5 = -paddingTop;
                    float f6 = -sl3Var.q3();
                    if (f5 < f6) {
                        f5 = f6;
                    } else if (f5 > 0.0f) {
                        f5 = 0.0f;
                    }
                    sl3Var.W4(f5);
                } else {
                    sl3Var.W4(0.0f);
                }
            } else {
                sl3Var.W4(-sl3Var.q3());
            }
        }
        int a0 = a0();
        z = ((e) sl3Var).inPreviewMode;
        int b0 = z ? pl.m : b0();
        int i2 = b0 + a0;
        sl3Var.H3.setCurrentTop(i2);
        boolean z4 = sl3Var.u3;
        Rect rect = this.v0;
        Paint paint2 = this.q0;
        if (z4) {
            float f7 = sl3Var.z1;
            if (f7 == 1.0f) {
                paint2.setColor(sl3Var.getThemedColor(wtb.d6));
            } else if (f7 == 0.0f && (fl3Var2 = sl3Var.Y) != null) {
                fl3Var2.setTranslationY(sl3Var.u3() + sl3Var.O);
            }
            rect.set(0, b0, getMeasuredWidth(), i2 - pl.M(sl3Var.z1 * 2.0f));
            float f8 = sl3Var.z1;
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
            float f9 = sl3Var.z1;
            if (f9 > 0.0f && f9 < f) {
                paint2.setColor(sl3Var.getThemedColor(wtb.d6));
                if (!sl3Var.s3 && sl3Var.t3) {
                    rect.set(0, b0, getMeasuredWidth(), i2 - pl.M(sl3Var.z1 * f4));
                    I(canvas, 0.0f, this.v0, paint2, true);
                }
                fl3 fl3Var3 = sl3Var.Y;
                if (fl3Var3 != null) {
                    aVar = ((e) sl3Var).actionBar;
                    int height = aVar.getHeight();
                    fl3Var3.setTranslationY(sl3Var.u3() + (i2 - (height + (sl3Var.A0 != null ? r3.getMeasuredHeight() : 0))));
                }
            }
        } else {
            f = 1.0f;
            z2 = ((e) sl3Var).inPreviewMode;
            if (!z2) {
                if (sl3Var.w3 > 0.0f) {
                    paint2.setColor(sl3Var.getThemedColor(wtb.d6));
                    rect.set(0, Math.max(0, b0), getMeasuredWidth(), i2 - pl.M(sl3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    I(canvas2, 0.0f, this.v0, paint2, true);
                } else {
                    rect.set(0, Math.max(0, b0), getMeasuredWidth(), i2 - pl.M(sl3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    I(canvas2, 0.0f, this.v0, paint, true);
                }
                sl3Var.z3 = 0.0f;
                sl3Var.y3 = 0.0f;
                float min = 0.0f - Math.min((pl.M(48.0f) + pl.M(!sl3Var.L ? 81.0f : 0.0f)) + sl3Var.O, sl3Var.w3 * (pl.M(48.0f) + pl.M(!sl3Var.L ? 81.0f : 0.0f)));
                sl3Var.z3 = min;
                sl3Var.y3 = min;
                kk3Var = sl3Var.H3;
                if (kk3Var == null && kk3Var.c()) {
                    float f10 = sl3Var.H3.e;
                    float q3 = sl3Var.z3 - ((sl3Var.q3() + sl3Var.O) * f10);
                    sl3Var.z3 = q3;
                    sl3Var.y3 = q3;
                    float i3 = sl3Var.H0 ? f - Utilities.i(f10 / 0.5f, f, 0.0f) : f;
                    gl3 gl3Var = sl3Var.A0;
                    if (gl3Var != null && gl3Var.getVisibility() == 0) {
                        sl3Var.z3 -= (f - sl3Var.r.e) * sl3Var.A0.getMeasuredHeight();
                    }
                    fl3 fl3Var4 = sl3Var.Y;
                    if (fl3Var4 != null) {
                        fl3Var4.setTranslationY(sl3Var.u3() + pl.T1(sl3Var.O + sl3Var.z3, -pl.M(sl3Var.L ? 81.0f : 0.0f), f10));
                    }
                    if (sl3Var.E) {
                        float f11 = sl3Var.F ? 0.0f : sl3Var.O;
                        f3 = -pl.T1(-f11, f11, sl3Var.H3.e);
                    } else {
                        f3 = 0.0f;
                    }
                    sl3Var.f0[0].setTranslationY(f3 - (((sl3Var.L ? pl.M(81.0f) + 0.0f : 0.0f) + pl.M(48.0f)) * sl3Var.H3.e));
                    f2 = i3;
                } else {
                    fl3Var = sl3Var.Y;
                    if (fl3Var != null) {
                        fl3Var.setTranslationY(pl.T1(((sl3Var.O + sl3Var.z3) + sl3Var.U) - pl.M(4.0f), -pl.M((sl3Var.L ? 81 : 0) + 48), sl3Var.z1));
                    }
                    f2 = f;
                }
                sl3Var.o5();
                sl3Var.D5(f2);
                super.dispatchDraw(canvas);
                sl3Var.l3(canvas2, i2);
                tbVar = sl3Var.L0;
                if (tbVar != null && tbVar.getVisibility() == 0) {
                    alpha = sl3Var.L0.getAlpha();
                    tb tbVar2 = sl3Var.L0;
                    if (alpha != f) {
                        tbVar2.draw(canvas2);
                    } else if (tbVar2.getAlpha() != 0.0f) {
                        Canvas canvas3 = canvas2;
                        canvas3.saveLayerAlpha(sl3Var.L0.getLeft(), sl3Var.L0.getTop(), sl3Var.L0.getRight(), sl3Var.L0.getBottom(), (int) (sl3Var.L0.getAlpha() * 255.0f), 31);
                        canvas2 = canvas3;
                        canvas2.translate(sl3Var.L0.getLeft(), sl3Var.L0.getTop());
                        sl3Var.L0.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!sl3Var.X && sl3Var.a3 == 0) {
                    pl.P(canvas2, this, sl3Var.getThemedColor(wtb.d6), sl3Var.m4, f);
                }
                sl3Var.W = true;
            }
        }
        canvas2 = canvas;
        sl3Var.z3 = 0.0f;
        sl3Var.y3 = 0.0f;
        float min2 = 0.0f - Math.min((pl.M(48.0f) + pl.M(!sl3Var.L ? 81.0f : 0.0f)) + sl3Var.O, sl3Var.w3 * (pl.M(48.0f) + pl.M(!sl3Var.L ? 81.0f : 0.0f)));
        sl3Var.z3 = min2;
        sl3Var.y3 = min2;
        kk3Var = sl3Var.H3;
        if (kk3Var == null) {
        }
        fl3Var = sl3Var.Y;
        if (fl3Var != null) {
        }
        f2 = f;
        sl3Var.o5();
        sl3Var.D5(f2);
        super.dispatchDraw(canvas);
        sl3Var.l3(canvas2, i2);
        tbVar = sl3Var.L0;
        if (tbVar != null) {
            alpha = sl3Var.L0.getAlpha();
            tb tbVar22 = sl3Var.L0;
            if (alpha != f) {
            }
        }
        if (!sl3Var.X) {
            pl.P(canvas2, this, sl3Var.getThemedColor(wtb.d6), sl3Var.m4, f);
        }
        sl3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.x0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        sl3 sl3Var = this.y0;
        if (view == sl3Var.L0) {
            return true;
        }
        if (psa.p0) {
            return super.drawChild(canvas, view, j);
        }
        rl3[] rl3VarArr = sl3Var.f0;
        if (view == rl3VarArr[0] || ((rl3VarArr.length > 1 && view == rl3VarArr[1]) || view == sl3Var.L1 || view == sl3Var.A0)) {
            canvas.save();
            if (view != sl3Var.L1 && view != sl3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + b0() + a0(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = sl3Var.d4;
            if (f != 1.0f) {
                if (sl3Var.e4) {
                    canvas.translate((1.0f - sl3Var.d4) * pl.M(40.0f) * (-1), 0.0f);
                } else {
                    float z = x07.z(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - sl3Var.d4) * (-pl.M(4.0f)), 0.0f);
                    canvas.scale(z, z, 0.0f, (-getY()) + sl3Var.O + a0());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) sl3Var).actionBar;
        if (view != aVar || sl3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (sl3Var.e4) {
            canvas.translate((1.0f - sl3Var.d4) * pl.M(40.0f) * (-1), 0.0f);
        } else {
            float z2 = x07.z(1.0f, sl3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - sl3Var.d4) * (-pl.M(4.0f)), 0.0f);
            aVar2 = ((e) sl3Var).actionBar;
            canvas.scale(z2, z2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? pl.m : 0));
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
        cm cmVar = this.y0.F3;
        if (cmVar != null) {
            cmVar.a();
        }
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cm cmVar = this.y0.F3;
        if (cmVar != null) {
            cmVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        gl3 gl3Var;
        int actionMasked = motionEvent.getActionMasked();
        sl3 sl3Var = this.y0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) sl3Var).actionBar;
            if (aVar.B()) {
                sl3Var.a1 = true;
            }
        }
        return Z() || ((gl3Var = sl3Var.A0) != null && gl3Var.Q) || onTouchEvent(motionEvent);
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
        sl3 sl3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        hk3 hk3Var;
        hk3 hk3Var2;
        a aVar2;
        a aVar3;
        ll3 ll3Var = this;
        int childCount = ll3Var.getChildCount();
        int R = ll3Var.R();
        int i11 = 0;
        ll3Var.setBottomClip(0);
        int measuredWidth = ll3Var.getMeasuredWidth();
        int measuredHeight = ll3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            sl3Var = ll3Var.y0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = ll3Var.getChildAt(i12);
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
                            i10 = layoutParams.topMargin + ll3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != sl3Var.Y || childAt == sl3Var.a0 || childAt == (hk3Var2 = sl3Var.F0)) {
                            aVar = ((e) sl3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != sl3Var.Y && childAt != sl3Var.F0 && childAt != sl3Var.a0) {
                                i10 += pl.M(48.0f);
                            }
                            if (sl3Var.L && childAt == sl3Var.Y) {
                                i10 = pl.M(81.0f) + i10;
                            }
                            hk3Var = sl3Var.F0;
                            if (childAt == hk3Var && hk3Var.getPremiumHint() != null) {
                                sl3Var.F0.getPremiumHint().layout(i7, a10.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, sl3Var.F0.getPremiumHint().getMeasuredHeight() + a10.A(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == sl3Var.Y) {
                                i10 += pl.M(2.0f);
                            }
                        } else if (childAt == sl3Var.D0) {
                            i10 = -pl.M(sl3Var.a);
                        } else if (childAt instanceof db3) {
                            aVar3 = ((e) sl3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof rl3) {
                            i10 = i11;
                        } else if (childAt == sl3Var.L1 || childAt == sl3Var.M1 || childAt == sl3Var.A0) {
                            aVar2 = ((e) sl3Var).actionBar;
                            i10 = pl.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (hk3Var2 != null && hk3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != sl3Var.Y) {
                    }
                    aVar = ((e) sl3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != sl3Var.Y) {
                        i10 += pl.M(48.0f);
                    }
                    if (sl3Var.L) {
                        i10 = pl.M(81.0f) + i10;
                    }
                    hk3Var = sl3Var.F0;
                    if (childAt == hk3Var) {
                        sl3Var.F0.getPremiumHint().layout(i7, a10.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, sl3Var.F0.getPremiumHint().getMeasuredHeight() + a10.A(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == sl3Var.Y) {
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
                if (childAt != sl3Var.Y) {
                }
                aVar = ((e) sl3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != sl3Var.Y) {
                }
                if (sl3Var.L) {
                }
                hk3Var = sl3Var.F0;
                if (childAt == hk3Var) {
                }
                if (childAt == sl3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            ll3Var = this;
        }
        zk3 zk3Var = sl3Var.D0;
        if (zk3Var != null) {
            zk3Var.setKeyboardHeight(R);
        }
        S();
        sl3Var.u5();
        sl3Var.o5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        sl3 sl3Var = this.y0;
        byte b = sl3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        r7 r7Var = sl3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) sl3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? pl.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) sl3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int R = R();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) sl3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof db3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = pl.M(10.0f);
                        int M2 = pl.M(2.0f) + size3;
                        aVar4 = ((e) sl3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof rl3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = pl.M(2.0f) + size2;
                        if (sl3Var.H3.c()) {
                            if (sl3Var.x) {
                                M3 = pl.M(50.0f) + M3;
                            }
                            if (sl3Var.L) {
                                M3 = pl.M(81.0f) + M3;
                            }
                            M3 = pl.M(48.0f) + M3;
                        }
                        int i4 = M3 + sl3Var.Q;
                        if (sl3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = sl3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(pl.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        zk3 zk3Var = sl3Var.D0;
                        if (childAt == zk3Var) {
                            zk3Var.setTranslationY(sl3Var.J0);
                            sl3Var.D0.s0.setKeyboardHeight(R);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(pl.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            sl3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = pl.Q;
                            aVar3 = ((e) sl3Var).actionBar;
                            rect.set(0, (pl.M(b) + aVar3.getMeasuredHeight()) - pl.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ak3 ak3Var = sl3Var.D1;
                            if (ak3Var == null || !ak3Var.U0(childAt)) {
                                if (childAt == sl3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = sl3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    sl3Var.H3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(pl.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!pl.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (pl.Q1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(320.0f), getPaddingTop() + (size2 - pl.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - pl.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.w0) {
            post(new kl3(this, (byte) 1));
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
        so5 so5Var;
        gl3 gl3Var;
        so5 so5Var2;
        so5 so5Var3;
        so5 so5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        pb2 pb2Var;
        sl3 sl3Var = this.y0;
        so5Var = ((e) sl3Var).parentLayout;
        Object[] objArr = 0;
        if (so5Var != null && (gl3Var = sl3Var.A0) != null && !gl3Var.n && !sl3Var.l2 && !sl3Var.H3.c()) {
            so5Var2 = ((e) sl3Var).parentLayout;
            if (!((ActionBarLayout) so5Var2).h()) {
                so5Var3 = ((e) sl3Var).parentLayout;
                if (!((ActionBarLayout) so5Var3).w()) {
                    so5Var4 = ((e) sl3Var).parentLayout;
                    if (!((ActionBarLayout) so5Var4).n && (motionEvent == null || sl3Var.o3 || (motionEvent.getY() > a0() + b0() && ((pb2Var = sl3Var.A1) == null || pb2Var.getVisibility() != 0 || motionEvent.getY() < sl3Var.A1.getY())))) {
                        if (sl3Var.T0 != 3) {
                            i = ((e) sl3Var).currentAccount;
                            if (mka.m(i) != 5) {
                                i2 = ((e) sl3Var).currentAccount;
                                if (mka.m(i2) == 2) {
                                    rl3 rl3Var = sl3Var.f0[0];
                                    if (rl3Var != null) {
                                        int i3 = rl3Var.d.h;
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
                            sl3Var.o3 = true;
                            this.r0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.s0 = x;
                            boolean z2 = sl3Var.k3;
                            rl3[] rl3VarArr = sl3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = sl3Var.f0[0].getTranslationX() + rl3VarArr[0].getMeasuredWidth();
                                rl3[] rl3VarArr2 = sl3Var.f0;
                                if (f3 < translationX) {
                                    sl3Var.l3 = rl3VarArr2[0].getTranslationX();
                                } else {
                                    rl3 rl3Var2 = rl3VarArr2[0];
                                    rl3 rl3Var3 = rl3VarArr2[1];
                                    rl3VarArr2[0] = rl3Var3;
                                    rl3VarArr2[1] = rl3Var2;
                                    sl3Var.k3 = false;
                                    sl3Var.l3 = rl3Var3.getTranslationX();
                                    sl3Var.A0.j(1.0f, sl3Var.f0[0].h);
                                    sl3Var.A0.j(sl3Var.l3 / r10[0].getMeasuredWidth(), sl3Var.f0[1].h);
                                    sl3Var.n5(true);
                                    sl3Var.f0[0].d.getClass();
                                    sl3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = sl3Var.f0[1].getTranslationX() + rl3VarArr[1].getMeasuredWidth();
                                rl3[] rl3VarArr3 = sl3Var.f0;
                                if (f3 < translationX2) {
                                    rl3 rl3Var4 = rl3VarArr3[0];
                                    rl3 rl3Var5 = rl3VarArr3[1];
                                    rl3VarArr3[0] = rl3Var5;
                                    rl3VarArr3[1] = rl3Var4;
                                    sl3Var.k3 = true;
                                    sl3Var.l3 = rl3Var5.getTranslationX();
                                    sl3Var.A0.j(1.0f, sl3Var.f0[0].h);
                                    sl3Var.A0.j((-sl3Var.l3) / r10[0].getMeasuredWidth(), sl3Var.f0[1].h);
                                    sl3Var.n5(true);
                                    sl3Var.f0[0].d.getClass();
                                    sl3Var.f0[1].d.getClass();
                                } else {
                                    sl3Var.l3 = rl3VarArr3[0].getTranslationX();
                                }
                            }
                            sl3Var.i3.removeAllListeners();
                            sl3Var.i3.cancel();
                            sl3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            sl3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !sl3Var.o3 && !sl3Var.p3 && sl3Var.A0.getVisibility() == 0) {
                            this.r0 = motionEvent.getPointerId(0);
                            sl3Var.p3 = true;
                            this.s0 = (int) motionEvent.getX();
                            this.t0 = (int) motionEvent.getY();
                            this.u0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.r0) {
                            int x2 = (int) ((motionEvent.getX() - this.s0) + sl3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.t0);
                            if (sl3Var.o3 && (!sl3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!c0(motionEvent, x2 < 0)) {
                                    sl3Var.p3 = true;
                                    sl3Var.o3 = false;
                                    sl3Var.f0[0].setTranslationX(0.0f);
                                    sl3Var.f0[1].setTranslationX(sl3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    sl3Var.A0.j(0.0f, sl3Var.f0[1].h);
                                }
                            }
                            if (sl3Var.p3 && !sl3Var.o3) {
                                float b1 = pl.b1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.s0);
                                if (Math.abs(x3) >= b1 && Math.abs(x3) > abs) {
                                    c0(motionEvent, x2 < 0);
                                }
                            } else if (sl3Var.o3) {
                                sl3Var.f0[0].setTranslationX(x2);
                                boolean z3 = sl3Var.k3;
                                rl3[] rl3VarArr4 = sl3Var.f0;
                                if (z3) {
                                    rl3VarArr4[1].setTranslationX(rl3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    rl3VarArr4[1].setTranslationX(x2 - rl3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / sl3Var.f0[0].getMeasuredWidth();
                                rl3 rl3Var6 = sl3Var.f0[1];
                                if (rl3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    sl3Var.A0.n(sl3Var.f0[1].h);
                                    pl.f3(new kl3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                sl3Var.A0.j(abs2, rl3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.r0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.u0.computeCurrentVelocity(1000, sl3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.u0.getXVelocity();
                                f2 = this.u0.getYVelocity();
                                if (!sl3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    c0(motionEvent, f < 0.0f);
                                }
                            }
                            if (sl3Var.o3) {
                                float x4 = sl3Var.f0[0].getX();
                                sl3Var.i3 = new AnimatorSet();
                                if (sl3Var.f0[1].F) {
                                    sl3Var.m3 = true;
                                    z = true;
                                } else if (sl3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = sl3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        sl3Var.m3 = z;
                                    } else {
                                        rl3[] rl3VarArr5 = sl3Var.f0;
                                        if (z4) {
                                            z = rl3VarArr5[1].getX() > ((float) (sl3Var.f0[0].getMeasuredWidth() >> 1));
                                            sl3Var.m3 = z;
                                        } else {
                                            z = rl3VarArr5[0].getX() < ((float) (sl3Var.f0[0].getMeasuredWidth() >> 1));
                                            sl3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) sl3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    sl3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = sl3Var.k3;
                                    AnimatorSet animatorSet = sl3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(sl3Var.f0[0], (Property<rl3, Float>) property, 0.0f), ObjectAnimator.ofFloat(sl3Var.f0[1], (Property<rl3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(sl3Var.f0[0], (Property<rl3, Float>) property, 0.0f), ObjectAnimator.ofFloat(sl3Var.f0[1], (Property<rl3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = sl3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    sl3Var.F5(sl3Var.f0[1].h, true);
                                    boolean z6 = sl3Var.k3;
                                    AnimatorSet animatorSet2 = sl3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(sl3Var.f0[0], (Property<rl3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(sl3Var.f0[1], (Property<rl3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(sl3Var.f0[0], (Property<rl3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(sl3Var.f0[1], (Property<rl3, Float>) property, 0.0f));
                                    }
                                }
                                sl3Var.i3.setInterpolator(sl3.H4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (pl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                sl3Var.i3.setDuration(Math.max(es7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                sl3Var.i3.addListener(new fi2(this, (byte) 11));
                                sl3Var.i3.start();
                                sl3Var.j3 = true;
                                sl3Var.o3 = false;
                            } else {
                                sl3Var.p3 = false;
                                aVar = ((e) sl3Var).actionBar;
                                aVar.setEnabled(true);
                                sl3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.u0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.u0 = null;
                            }
                        }
                        return sl3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        sl3 sl3Var = this.y0;
        if (sl3Var.p3 && !sl3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
