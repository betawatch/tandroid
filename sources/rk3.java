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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class rk3 extends wra {
    public final Paint m0;
    public int n0;
    public int o0;
    public int p0;
    public VelocityTracker q0;
    public final Rect r0;
    public boolean s0;
    public final fk2 t0;
    public final /* synthetic */ yk3 u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk3(yk3 yk3Var, Context context) {
        super(context, null);
        this.u0 = yk3Var;
        this.m0 = new Paint(1);
        this.r0 = new Rect();
        this.t0 = new fk2(new l25(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r13.b() == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        r13 = or7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        r13 = or7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (etb.I.o() == false) goto L17;
     */
    @Override // wra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        int i;
        atb atbVar;
        atb atbVar2;
        int i2;
        atb atbVar3;
        if (Build.VERSION.SDK_INT >= 29 && wja.f()) {
            yk3 yk3Var = this.u0;
            if (yk3Var.r4 != null) {
                i = ((e) yk3Var).currentAccount;
                atbVar = ((e) yk3Var).resourceProvider;
                if (izd.d(i, atbVar)) {
                    atbVar2 = ((e) yk3Var).resourceProvider;
                    if (atbVar2 != null) {
                        atbVar3 = ((e) yk3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    yk3Var.r4.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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

    @Override // wra
    public final void J(Canvas canvas, ArrayList arrayList) {
        fk3 fk3Var;
        ub9 m;
        yk3 yk3Var = this.u0;
        if (yk3Var.s3 && (fk3Var = yk3Var.D0) != null && fk3Var.getVisibility() == 0) {
            fk3 fk3Var2 = yk3Var.D0;
            View[] viewArr = fk3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (m = boc.m(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < m.getChildCount(); i2++) {
                        View childAt = m.getChildAt(i2);
                        if (childAt.getY() < gl.M(100.0f) + gl.M(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + m.getY() + viewArr[i].getY() + fk3Var2.getY());
                            childAt.draw(canvas);
                            canvas.restoreToCount(save);
                        }
                    }
                }
            }
        }
    }

    @Override // wra
    public final void K() {
        j15 j15Var;
        super.K();
        j15Var = ((e) this.u0).glassEngine;
        j15Var.g();
    }

    @Override // wra
    public final boolean N() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X() {
        AnimatorSet animatorSet;
        yk3 yk3Var = this.u0;
        if (!yk3Var.j3) {
            return false;
        }
        boolean z = yk3Var.m3;
        xk3[] xk3VarArr = yk3Var.f0;
        if (!z) {
            if (Math.abs(xk3VarArr[1].getTranslationX()) < 1.0f) {
                yk3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (yk3Var.k3 ? -1 : 1));
                yk3Var.f0[1].setTranslationX(0.0f);
                yk3Var.j5(true);
                animatorSet = yk3Var.i3;
                if (animatorSet != null) {
                }
                yk3Var.j3 = false;
            }
            return yk3Var.j3;
        }
        if (Math.abs(xk3VarArr[0].getTranslationX()) < 1.0f) {
            yk3Var.f0[0].setTranslationX(0.0f);
            yk3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (yk3Var.k3 ? 1 : -1));
            yk3Var.j5(true);
            animatorSet = yk3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                yk3Var.i3 = null;
            }
            yk3Var.j3 = false;
        }
        return yk3Var.j3;
    }

    public final int Y() {
        a aVar;
        yk3 yk3Var = this.u0;
        aVar = ((e) yk3Var).actionBar;
        float height = aVar.getHeight();
        qj3 qj3Var = yk3Var.H3;
        float f = (qj3Var == null || !qj3Var.c()) ? 0.0f : yk3Var.H3.e;
        if (yk3Var.L) {
            height = nf4.A(1.0f, yk3Var.w3, (1.0f - f) * (1.0f - yk3Var.z1) * gl.M(81.0f), height);
        }
        return (int) nf4.A(1.0f, f, (1.0f - yk3Var.z1) * (1.0f - yk3Var.w3) * gl.M(48.0f), height + yk3Var.U);
    }

    public final int Z() {
        yk3 yk3Var = this.u0;
        float f = yk3Var.O;
        qj3 qj3Var = yk3Var.H3;
        return (int) nf4.A(1.0f, yk3Var.z1, nf4.z(1.0f, (qj3Var == null || !qj3Var.c()) ? 0.0f : yk3Var.H3.e, 1.0f - yk3Var.w3, f), -getY());
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        a aVar;
        yk3 yk3Var = this.u0;
        mk3 mk3Var = yk3Var.A0;
        int i = mk3Var.l0.get(mk3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        yk3Var.p3 = false;
        yk3Var.o3 = true;
        this.o0 = (int) (motionEvent.getX() + yk3Var.l3);
        aVar = ((e) yk3Var).actionBar;
        aVar.setEnabled(false);
        yk3Var.A0.setEnabled(false);
        xk3 xk3Var = yk3Var.f0[1];
        xk3Var.h = i;
        xk3Var.setVisibility(0);
        yk3Var.k3 = z;
        yk3Var.j5(false);
        yk3Var.n5(true);
        xk3[] xk3VarArr = yk3Var.f0;
        if (z) {
            xk3VarArr[1].setTranslationX(xk3VarArr[0].getMeasuredWidth());
            return true;
        }
        xk3VarArr[1].setTranslationX(-xk3VarArr[0].getMeasuredWidth());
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
    @Override // wra, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        j15 j15Var;
        boolean z;
        float f;
        boolean z2;
        Canvas canvas2;
        qj3 qj3Var;
        lk3 lk3Var;
        float f2;
        sb sbVar;
        float alpha;
        float f3;
        lk3 lk3Var2;
        float f4;
        a aVar;
        qj3 qj3Var2;
        yk3 yk3Var = this.u0;
        Paint paint = yk3Var.h1;
        j15Var = ((e) yk3Var).glassEngine;
        j15Var.g();
        if (yk3Var.R && (((qj3Var2 = yk3Var.H3) == null || !qj3Var2.c()) && yk3Var.w3 == 0.0f)) {
            yk3Var.R = false;
            int i = (yk3Var.y3() && yk3Var.f0[0].s == 0) ? 1 : 0;
            uk3 uk3Var = yk3Var.f0[0].a;
            boolean z3 = yk3Var.S;
            if (z3) {
                if (!yk3Var.d1) {
                    if (i == 0) {
                        yk3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        zc9 M = uk3Var.M(0, false);
                        if (M == null) {
                            yk3Var.S = false;
                        } else {
                            View view = M.a;
                            if (view.getBottom() <= uk3Var.getPaddingTop() - gl.M(81.0f)) {
                                yk3Var.S = false;
                            } else if (view.getTop() >= uk3Var.getPaddingTop()) {
                                yk3Var.S = false;
                            }
                        }
                        if (yk3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            zc9 M2 = uk3Var.M(i, false);
            if (M2 != null) {
                float paddingTop = uk3Var.getPaddingTop() - M2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f5 = -paddingTop;
                    float f6 = -yk3Var.q3();
                    if (f5 < f6) {
                        f5 = f6;
                    } else if (f5 > 0.0f) {
                        f5 = 0.0f;
                    }
                    yk3Var.W4(f5);
                } else {
                    yk3Var.W4(0.0f);
                }
            } else {
                yk3Var.W4(-yk3Var.q3());
            }
        }
        int Y = Y();
        z = ((e) yk3Var).inPreviewMode;
        int Z = z ? gl.m : Z();
        int i2 = Z + Y;
        yk3Var.H3.setCurrentTop(i2);
        boolean z4 = yk3Var.u3;
        Rect rect = this.r0;
        Paint paint2 = this.m0;
        if (z4) {
            float f7 = yk3Var.z1;
            if (f7 == 1.0f) {
                paint2.setColor(yk3Var.getThemedColor(etb.d6));
            } else if (f7 == 0.0f && (lk3Var2 = yk3Var.Y) != null) {
                lk3Var2.setTranslationY(yk3Var.u3() + yk3Var.O);
            }
            rect.set(0, Z, getMeasuredWidth(), i2 - gl.M(yk3Var.z1 * 2.0f));
            float f8 = yk3Var.z1;
            if (f8 < 0.0f) {
                if (f8 == 1.0f) {
                    paint = paint2;
                }
                f4 = 2.0f;
                f = 1.0f;
                H(canvas, 0.0f, this.r0, paint, true);
            } else {
                f4 = 2.0f;
                f = 1.0f;
            }
            float f9 = yk3Var.z1;
            if (f9 > 0.0f && f9 < f) {
                paint2.setColor(yk3Var.getThemedColor(etb.d6));
                if (!yk3Var.s3 && yk3Var.t3) {
                    rect.set(0, Z, getMeasuredWidth(), i2 - gl.M(yk3Var.z1 * f4));
                    H(canvas, 0.0f, this.r0, paint2, true);
                }
                lk3 lk3Var3 = yk3Var.Y;
                if (lk3Var3 != null) {
                    aVar = ((e) yk3Var).actionBar;
                    int height = aVar.getHeight();
                    lk3Var3.setTranslationY(yk3Var.u3() + (i2 - (height + (yk3Var.A0 != null ? r3.getMeasuredHeight() : 0))));
                }
            }
        } else {
            f = 1.0f;
            z2 = ((e) yk3Var).inPreviewMode;
            if (!z2) {
                if (yk3Var.w3 > 0.0f) {
                    paint2.setColor(yk3Var.getThemedColor(etb.d6));
                    rect.set(0, Math.max(0, Z), getMeasuredWidth(), i2 - gl.M(yk3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    H(canvas2, 0.0f, this.r0, paint2, true);
                } else {
                    rect.set(0, Math.max(0, Z), getMeasuredWidth(), i2 - gl.M(yk3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    H(canvas2, 0.0f, this.r0, paint, true);
                }
                yk3Var.z3 = 0.0f;
                yk3Var.y3 = 0.0f;
                float min = 0.0f - Math.min((gl.M(48.0f) + gl.M(!yk3Var.L ? 81.0f : 0.0f)) + yk3Var.O, yk3Var.w3 * (gl.M(48.0f) + gl.M(!yk3Var.L ? 81.0f : 0.0f)));
                yk3Var.z3 = min;
                yk3Var.y3 = min;
                qj3Var = yk3Var.H3;
                if (qj3Var == null && qj3Var.c()) {
                    float f10 = yk3Var.H3.e;
                    float q3 = yk3Var.z3 - ((yk3Var.q3() + yk3Var.O) * f10);
                    yk3Var.z3 = q3;
                    yk3Var.y3 = q3;
                    float i3 = yk3Var.H0 ? f - Utilities.i(f10 / 0.5f, f, 0.0f) : f;
                    mk3 mk3Var = yk3Var.A0;
                    if (mk3Var != null && mk3Var.getVisibility() == 0) {
                        yk3Var.z3 -= (f - yk3Var.r.e) * yk3Var.A0.getMeasuredHeight();
                    }
                    lk3 lk3Var4 = yk3Var.Y;
                    if (lk3Var4 != null) {
                        lk3Var4.setTranslationY(yk3Var.u3() + gl.S1(yk3Var.O + yk3Var.z3, -gl.M(yk3Var.L ? 81.0f : 0.0f), f10));
                    }
                    if (yk3Var.E) {
                        float f11 = yk3Var.F ? 0.0f : yk3Var.O;
                        f3 = -gl.S1(-f11, f11, yk3Var.H3.e);
                    } else {
                        f3 = 0.0f;
                    }
                    yk3Var.f0[0].setTranslationY(f3 - (((yk3Var.L ? gl.M(81.0f) + 0.0f : 0.0f) + gl.M(48.0f)) * yk3Var.H3.e));
                    f2 = i3;
                } else {
                    lk3Var = yk3Var.Y;
                    if (lk3Var != null) {
                        lk3Var.setTranslationY(gl.S1(((yk3Var.O + yk3Var.z3) + yk3Var.U) - gl.M(4.0f), -gl.M((yk3Var.L ? 81 : 0) + 48), yk3Var.z1));
                    }
                    f2 = f;
                }
                yk3Var.o5();
                yk3Var.D5(f2);
                super.dispatchDraw(canvas);
                yk3Var.l3(canvas2, i2);
                sbVar = yk3Var.L0;
                if (sbVar != null && sbVar.getVisibility() == 0) {
                    alpha = yk3Var.L0.getAlpha();
                    sb sbVar2 = yk3Var.L0;
                    if (alpha != f) {
                        sbVar2.draw(canvas2);
                    } else if (sbVar2.getAlpha() != 0.0f) {
                        Canvas canvas3 = canvas2;
                        canvas3.saveLayerAlpha(yk3Var.L0.getLeft(), yk3Var.L0.getTop(), yk3Var.L0.getRight(), yk3Var.L0.getBottom(), (int) (yk3Var.L0.getAlpha() * 255.0f), 31);
                        canvas2 = canvas3;
                        canvas2.translate(yk3Var.L0.getLeft(), yk3Var.L0.getTop());
                        yk3Var.L0.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!yk3Var.X && yk3Var.a3 == 0) {
                    gl.P(canvas2, this, yk3Var.getThemedColor(etb.d6), yk3Var.m4, f);
                }
                yk3Var.W = true;
            }
        }
        canvas2 = canvas;
        yk3Var.z3 = 0.0f;
        yk3Var.y3 = 0.0f;
        float min2 = 0.0f - Math.min((gl.M(48.0f) + gl.M(!yk3Var.L ? 81.0f : 0.0f)) + yk3Var.O, yk3Var.w3 * (gl.M(48.0f) + gl.M(!yk3Var.L ? 81.0f : 0.0f)));
        yk3Var.z3 = min2;
        yk3Var.y3 = min2;
        qj3Var = yk3Var.H3;
        if (qj3Var == null) {
        }
        lk3Var = yk3Var.Y;
        if (lk3Var != null) {
        }
        f2 = f;
        yk3Var.o5();
        yk3Var.D5(f2);
        super.dispatchDraw(canvas);
        yk3Var.l3(canvas2, i2);
        sbVar = yk3Var.L0;
        if (sbVar != null) {
            alpha = yk3Var.L0.getAlpha();
            sb sbVar22 = yk3Var.L0;
            if (alpha != f) {
            }
        }
        if (!yk3Var.X) {
            gl.P(canvas2, this, yk3Var.getThemedColor(etb.d6), yk3Var.m4, f);
        }
        yk3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.t0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        yk3 yk3Var = this.u0;
        if (view == yk3Var.L0) {
            return true;
        }
        if (wra.l0) {
            return super.drawChild(canvas, view, j);
        }
        xk3[] xk3VarArr = yk3Var.f0;
        if (view == xk3VarArr[0] || ((xk3VarArr.length > 1 && view == xk3VarArr[1]) || view == yk3Var.L1 || view == yk3Var.A0)) {
            canvas.save();
            if (view != yk3Var.L1 && view != yk3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + Z() + Y(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = yk3Var.d4;
            if (f != 1.0f) {
                if (yk3Var.e4) {
                    canvas.translate((1.0f - yk3Var.d4) * gl.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = rw6.B(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - yk3Var.d4) * (-gl.M(4.0f)), 0.0f);
                    canvas.scale(B, B, 0.0f, (-getY()) + yk3Var.O + Y());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) yk3Var).actionBar;
        if (view != aVar || yk3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (yk3Var.e4) {
            canvas.translate((1.0f - yk3Var.d4) * gl.M(40.0f) * (-1), 0.0f);
        } else {
            float B2 = rw6.B(1.0f, yk3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - yk3Var.d4) * (-gl.M(4.0f)), 0.0f);
            aVar2 = ((e) yk3Var).actionBar;
            canvas.scale(B2, B2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? gl.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tl tlVar = this.u0.F3;
        if (tlVar != null) {
            tlVar.a();
        }
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tl tlVar = this.u0.F3;
        if (tlVar != null) {
            tlVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        mk3 mk3Var;
        int actionMasked = motionEvent.getActionMasked();
        yk3 yk3Var = this.u0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) yk3Var).actionBar;
            if (aVar.C()) {
                yk3Var.a1 = true;
            }
        }
        return X() || ((mk3Var = yk3Var.A0) != null && mk3Var.Q) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // wra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yk3 yk3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        nj3 nj3Var;
        nj3 nj3Var2;
        a aVar2;
        a aVar3;
        rk3 rk3Var = this;
        int childCount = rk3Var.getChildCount();
        int Q = rk3Var.Q();
        int i11 = 0;
        rk3Var.setBottomClip(0);
        int measuredWidth = rk3Var.getMeasuredWidth();
        int measuredHeight = rk3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            yk3Var = rk3Var.u0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = rk3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & or7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + rk3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != yk3Var.Y || childAt == yk3Var.a0 || childAt == (nj3Var2 = yk3Var.F0)) {
                            aVar = ((e) yk3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != yk3Var.Y && childAt != yk3Var.F0 && childAt != yk3Var.a0) {
                                i10 += gl.M(48.0f);
                            }
                            if (yk3Var.L && childAt == yk3Var.Y) {
                                i10 = gl.M(81.0f) + i10;
                            }
                            nj3Var = yk3Var.F0;
                            if (childAt == nj3Var && nj3Var.getPremiumHint() != null) {
                                yk3Var.F0.getPremiumHint().layout(i7, m00.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, yk3Var.F0.getPremiumHint().getMeasuredHeight() + m00.A(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == yk3Var.Y) {
                                i10 += gl.M(2.0f);
                            }
                        } else if (childAt == yk3Var.D0) {
                            i10 = -gl.M(yk3Var.a);
                        } else if (childAt instanceof ja3) {
                            aVar3 = ((e) yk3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof xk3) {
                            i10 = i11;
                        } else if (childAt == yk3Var.L1 || childAt == yk3Var.M1 || childAt == yk3Var.A0) {
                            aVar2 = ((e) yk3Var).actionBar;
                            i10 = gl.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (nj3Var2 != null && nj3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != yk3Var.Y) {
                    }
                    aVar = ((e) yk3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != yk3Var.Y) {
                        i10 += gl.M(48.0f);
                    }
                    if (yk3Var.L) {
                        i10 = gl.M(81.0f) + i10;
                    }
                    nj3Var = yk3Var.F0;
                    if (childAt == nj3Var) {
                        yk3Var.F0.getPremiumHint().layout(i7, m00.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, yk3Var.F0.getPremiumHint().getMeasuredHeight() + m00.A(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == yk3Var.Y) {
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
                if (childAt != yk3Var.Y) {
                }
                aVar = ((e) yk3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != yk3Var.Y) {
                }
                if (yk3Var.L) {
                }
                nj3Var = yk3Var.F0;
                if (childAt == nj3Var) {
                }
                if (childAt == yk3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            rk3Var = this;
        }
        fk3 fk3Var = yk3Var.D0;
        if (fk3Var != null) {
            fk3Var.setKeyboardHeight(Q);
        }
        R();
        yk3Var.u5();
        yk3Var.o5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        yk3 yk3Var = this.u0;
        byte b = yk3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        r7 r7Var = yk3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) yk3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? gl.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) yk3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int Q = Q();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) yk3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof ja3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = gl.M(10.0f);
                        int M2 = gl.M(2.0f) + size3;
                        aVar4 = ((e) yk3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof xk3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = gl.M(2.0f) + size2;
                        if (yk3Var.H3.c()) {
                            if (yk3Var.x) {
                                M3 = gl.M(50.0f) + M3;
                            }
                            if (yk3Var.L) {
                                M3 = gl.M(81.0f) + M3;
                            }
                            M3 = gl.M(48.0f) + M3;
                        }
                        int i4 = M3 + yk3Var.Q;
                        if (yk3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = yk3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        fk3 fk3Var = yk3Var.D0;
                        if (childAt == fk3Var) {
                            fk3Var.setTranslationY(yk3Var.J0);
                            yk3Var.D0.s0.setKeyboardHeight(Q);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(gl.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            yk3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = gl.Q;
                            aVar3 = ((e) yk3Var).actionBar;
                            rect.set(0, (gl.M(b) + aVar3.getMeasuredHeight()) - gl.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            gj3 gj3Var = yk3Var.D1;
                            if (gj3Var == null || !gj3Var.V0(childAt)) {
                                if (childAt == yk3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = yk3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    yk3Var.H3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!gl.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (gl.P1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(320.0f), getPaddingTop() + (size2 - gl.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - gl.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.s0) {
            post(new qk3(this, (byte) 1));
            this.s0 = z;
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
        wn5 wn5Var;
        mk3 mk3Var;
        wn5 wn5Var2;
        wn5 wn5Var3;
        wn5 wn5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        bb2 bb2Var;
        yk3 yk3Var = this.u0;
        wn5Var = ((e) yk3Var).parentLayout;
        Object[] objArr = 0;
        if (wn5Var != null && (mk3Var = yk3Var.A0) != null && !mk3Var.n && !yk3Var.l2 && !yk3Var.H3.c()) {
            wn5Var2 = ((e) yk3Var).parentLayout;
            if (!((ActionBarLayout) wn5Var2).h()) {
                wn5Var3 = ((e) yk3Var).parentLayout;
                if (!((ActionBarLayout) wn5Var3).w()) {
                    wn5Var4 = ((e) yk3Var).parentLayout;
                    if (!((ActionBarLayout) wn5Var4).n && (motionEvent == null || yk3Var.o3 || (motionEvent.getY() > Y() + Z() && ((bb2Var = yk3Var.A1) == null || bb2Var.getVisibility() != 0 || motionEvent.getY() < yk3Var.A1.getY())))) {
                        if (yk3Var.T0 != 3) {
                            i = ((e) yk3Var).currentAccount;
                            if (wja.m(i) != 5) {
                                i2 = ((e) yk3Var).currentAccount;
                                if (wja.m(i2) == 2) {
                                    xk3 xk3Var = yk3Var.f0[0];
                                    if (xk3Var != null) {
                                        int i3 = xk3Var.d.h;
                                        if (i3 != 7) {
                                        }
                                    }
                                }
                            }
                        }
                        if (motionEvent != null) {
                            VelocityTracker velocityTracker = this.q0;
                            if (velocityTracker == null) {
                                velocityTracker = VelocityTracker.obtain();
                                this.q0 = velocityTracker;
                            }
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && X()) {
                            yk3Var.o3 = true;
                            this.n0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.o0 = x;
                            boolean z2 = yk3Var.k3;
                            xk3[] xk3VarArr = yk3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = yk3Var.f0[0].getTranslationX() + xk3VarArr[0].getMeasuredWidth();
                                xk3[] xk3VarArr2 = yk3Var.f0;
                                if (f3 < translationX) {
                                    yk3Var.l3 = xk3VarArr2[0].getTranslationX();
                                } else {
                                    xk3 xk3Var2 = xk3VarArr2[0];
                                    xk3 xk3Var3 = xk3VarArr2[1];
                                    xk3VarArr2[0] = xk3Var3;
                                    xk3VarArr2[1] = xk3Var2;
                                    yk3Var.k3 = false;
                                    yk3Var.l3 = xk3Var3.getTranslationX();
                                    yk3Var.A0.j(1.0f, yk3Var.f0[0].h);
                                    yk3Var.A0.j(yk3Var.l3 / r10[0].getMeasuredWidth(), yk3Var.f0[1].h);
                                    yk3Var.n5(true);
                                    yk3Var.f0[0].d.getClass();
                                    yk3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = yk3Var.f0[1].getTranslationX() + xk3VarArr[1].getMeasuredWidth();
                                xk3[] xk3VarArr3 = yk3Var.f0;
                                if (f3 < translationX2) {
                                    xk3 xk3Var4 = xk3VarArr3[0];
                                    xk3 xk3Var5 = xk3VarArr3[1];
                                    xk3VarArr3[0] = xk3Var5;
                                    xk3VarArr3[1] = xk3Var4;
                                    yk3Var.k3 = true;
                                    yk3Var.l3 = xk3Var5.getTranslationX();
                                    yk3Var.A0.j(1.0f, yk3Var.f0[0].h);
                                    yk3Var.A0.j((-yk3Var.l3) / r10[0].getMeasuredWidth(), yk3Var.f0[1].h);
                                    yk3Var.n5(true);
                                    yk3Var.f0[0].d.getClass();
                                    yk3Var.f0[1].d.getClass();
                                } else {
                                    yk3Var.l3 = xk3VarArr3[0].getTranslationX();
                                }
                            }
                            yk3Var.i3.removeAllListeners();
                            yk3Var.i3.cancel();
                            yk3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            yk3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !yk3Var.o3 && !yk3Var.p3 && yk3Var.A0.getVisibility() == 0) {
                            this.n0 = motionEvent.getPointerId(0);
                            yk3Var.p3 = true;
                            this.o0 = (int) motionEvent.getX();
                            this.p0 = (int) motionEvent.getY();
                            this.q0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.n0) {
                            int x2 = (int) ((motionEvent.getX() - this.o0) + yk3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.p0);
                            if (yk3Var.o3 && (!yk3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!a0(motionEvent, x2 < 0)) {
                                    yk3Var.p3 = true;
                                    yk3Var.o3 = false;
                                    yk3Var.f0[0].setTranslationX(0.0f);
                                    yk3Var.f0[1].setTranslationX(yk3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    yk3Var.A0.j(0.0f, yk3Var.f0[1].h);
                                }
                            }
                            if (yk3Var.p3 && !yk3Var.o3) {
                                float a1 = gl.a1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.o0);
                                if (Math.abs(x3) >= a1 && Math.abs(x3) > abs) {
                                    a0(motionEvent, x2 < 0);
                                }
                            } else if (yk3Var.o3) {
                                yk3Var.f0[0].setTranslationX(x2);
                                boolean z3 = yk3Var.k3;
                                xk3[] xk3VarArr4 = yk3Var.f0;
                                if (z3) {
                                    xk3VarArr4[1].setTranslationX(xk3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    xk3VarArr4[1].setTranslationX(x2 - xk3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / yk3Var.f0[0].getMeasuredWidth();
                                xk3 xk3Var6 = yk3Var.f0[1];
                                if (xk3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    yk3Var.A0.n(yk3Var.f0[1].h);
                                    gl.e3(new qk3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                yk3Var.A0.j(abs2, xk3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.n0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.q0.computeCurrentVelocity(1000, yk3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.q0.getXVelocity();
                                f2 = this.q0.getYVelocity();
                                if (!yk3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    a0(motionEvent, f < 0.0f);
                                }
                            }
                            if (yk3Var.o3) {
                                float x4 = yk3Var.f0[0].getX();
                                yk3Var.i3 = new AnimatorSet();
                                if (yk3Var.f0[1].F) {
                                    yk3Var.m3 = true;
                                    z = true;
                                } else if (yk3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = yk3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        yk3Var.m3 = z;
                                    } else {
                                        xk3[] xk3VarArr5 = yk3Var.f0;
                                        if (z4) {
                                            z = xk3VarArr5[1].getX() > ((float) (yk3Var.f0[0].getMeasuredWidth() >> 1));
                                            yk3Var.m3 = z;
                                        } else {
                                            z = xk3VarArr5[0].getX() < ((float) (yk3Var.f0[0].getMeasuredWidth() >> 1));
                                            yk3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) yk3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    yk3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = yk3Var.k3;
                                    AnimatorSet animatorSet = yk3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(yk3Var.f0[0], (Property<xk3, Float>) property, 0.0f), ObjectAnimator.ofFloat(yk3Var.f0[1], (Property<xk3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(yk3Var.f0[0], (Property<xk3, Float>) property, 0.0f), ObjectAnimator.ofFloat(yk3Var.f0[1], (Property<xk3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = yk3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    yk3Var.F5(yk3Var.f0[1].h, true);
                                    boolean z6 = yk3Var.k3;
                                    AnimatorSet animatorSet2 = yk3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(yk3Var.f0[0], (Property<xk3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(yk3Var.f0[1], (Property<xk3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(yk3Var.f0[0], (Property<xk3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(yk3Var.f0[1], (Property<xk3, Float>) property, 0.0f));
                                    }
                                }
                                yk3Var.i3.setInterpolator(yk3.G4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                yk3Var.i3.setDuration(Math.max(or7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                yk3Var.i3.addListener(new rh2(this, (byte) 11));
                                yk3Var.i3.start();
                                yk3Var.j3 = true;
                                yk3Var.o3 = false;
                            } else {
                                yk3Var.p3 = false;
                                aVar = ((e) yk3Var).actionBar;
                                aVar.setEnabled(true);
                                yk3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.q0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.q0 = null;
                            }
                        }
                        return yk3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        yk3 yk3Var = this.u0;
        if (yk3Var.p3 && !yk3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
