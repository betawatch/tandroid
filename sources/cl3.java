// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cl3 extends cqa {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final kj2 h0;
    public final /* synthetic */ jl3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl3(jl3 jl3Var, Context context) {
        super(context, null);
        this.i0 = jl3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new kj2(new tm6(this, (byte) 28));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        jl3 jl3Var = this.i0;
        if (!jl3Var.m3) {
            return false;
        }
        boolean z = jl3Var.p3;
        il3[] il3VarArr = jl3Var.i0;
        if (!z) {
            if (Math.abs(il3VarArr[1].getTranslationX()) < 1.0f) {
                jl3Var.i0[0].setTranslationX(r0.getMeasuredWidth() * (jl3Var.n3 ? -1 : 1));
                jl3Var.i0[1].setTranslationX(0.0f);
                jl3Var.s5(true);
                animatorSet = jl3Var.l3;
                if (animatorSet != null) {
                }
                jl3Var.m3 = false;
            }
            return jl3Var.m3;
        }
        if (Math.abs(il3VarArr[0].getTranslationX()) < 1.0f) {
            jl3Var.i0[0].setTranslationX(0.0f);
            jl3Var.i0[1].setTranslationX(r0[0].getMeasuredWidth() * (jl3Var.n3 ? 1 : -1));
            jl3Var.s5(true);
            animatorSet = jl3Var.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
                jl3Var.l3 = null;
            }
            jl3Var.m3 = false;
        }
        return jl3Var.m3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = ws7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = ws7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (ave.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        wue wueVar;
        wue wueVar2;
        int i2;
        wue wueVar3;
        if (oia.f()) {
            jl3 jl3Var = this.i0;
            if (jl3Var.v4 != null) {
                i = ((e) jl3Var).currentAccount;
                wueVar = ((e) jl3Var).resourceProvider;
                if (u3h.d(i, wueVar)) {
                    wueVar2 = ((e) jl3Var).resourceProvider;
                    if (wueVar2 != null) {
                        wueVar3 = ((e) jl3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    jl3Var.v4.f(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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

    public final int T() {
        a aVar;
        jl3 jl3Var = this.i0;
        aVar = ((e) jl3Var).actionBar;
        float height = aVar.getHeight();
        ek3 ek3Var = jl3Var.K3;
        float f = (ek3Var == null || !ek3Var.c()) ? 0.0f : jl3Var.K3.e;
        if (jl3Var.O) {
            height = of4.A(1.0f, jl3Var.z3, (1.0f - f) * (1.0f - jl3Var.C1) * pm.M(81.0f), height);
        }
        return (int) of4.A(1.0f, f, (1.0f - jl3Var.C1) * (1.0f - jl3Var.z3) * pm.M(48.0f), height + jl3Var.X);
    }

    public final int U() {
        jl3 jl3Var = this.i0;
        float f = jl3Var.R;
        ek3 ek3Var = jl3Var.K3;
        return (int) of4.A(1.0f, jl3Var.C1, of4.g(1.0f, (ek3Var == null || !ek3Var.c()) ? 0.0f : jl3Var.K3.e, 1.0f - jl3Var.z3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        jl3 jl3Var = this.i0;
        yk3 yk3Var = jl3Var.D0;
        int i = yk3Var.o0.get(yk3Var.O + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        jl3Var.s3 = false;
        jl3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + jl3Var.o3);
        aVar = ((e) jl3Var).actionBar;
        aVar.setEnabled(false);
        jl3Var.D0.setEnabled(false);
        il3 il3Var = jl3Var.i0[1];
        il3Var.h = i;
        il3Var.setVisibility(0);
        jl3Var.n3 = z;
        jl3Var.s5(false);
        jl3Var.x5(true);
        il3[] il3VarArr = jl3Var.i0;
        if (z) {
            il3VarArr[1].setTranslationX(il3VarArr[0].getMeasuredWidth());
            return true;
        }
        il3VarArr[1].setTranslationX(-il3VarArr[0].getMeasuredWidth());
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
    
        if (r3 == 1) goto L35;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        j35 j35Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        xk3 xk3Var;
        a aVar;
        ek3 ek3Var;
        jl3 jl3Var = this.i0;
        Paint paint = jl3Var.k1;
        j35Var = ((e) jl3Var).glassEngine;
        j35Var.g();
        if (jl3Var.U && (((ek3Var = jl3Var.K3) == null || !ek3Var.c()) && jl3Var.z3 == 0.0f)) {
            jl3Var.U = false;
            int i = (jl3Var.F3() && jl3Var.i0[0].s == 0) ? 1 : 0;
            fl3 fl3Var = jl3Var.i0[0].a;
            boolean z3 = jl3Var.V;
            if (z3) {
                if (!jl3Var.g1) {
                    if (i == 0) {
                        jl3Var.V = false;
                        z3 = false;
                    }
                    if (z3) {
                        rc9 O = fl3Var.O(0, false);
                        if (O == null) {
                            jl3Var.V = false;
                        } else {
                            View view = O.a;
                            if (view.getBottom() <= fl3Var.getPaddingTop() - pm.M(81.0f)) {
                                jl3Var.V = false;
                            } else if (view.getTop() >= fl3Var.getPaddingTop()) {
                                jl3Var.V = false;
                            }
                        }
                        if (jl3Var.V) {
                        }
                    }
                }
                i = 0;
            }
            rc9 O2 = fl3Var.O(i, false);
            if (O2 != null) {
                float paddingTop = fl3Var.getPaddingTop() - O2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -jl3Var.x3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    jl3Var.f5(f3);
                } else {
                    jl3Var.f5(0.0f);
                }
            } else {
                jl3Var.f5(-jl3Var.x3());
            }
        }
        int T = T();
        z = ((e) jl3Var).inPreviewMode;
        int U = z ? pm.m : U();
        int i2 = T + U;
        jl3Var.K3.setCurrentTop(i2);
        boolean z4 = jl3Var.x3;
        Paint paint2 = this.a0;
        Rect rect = this.f0;
        if (z4) {
            float f5 = jl3Var.C1;
            if (f5 == 1.0f) {
                paint2.setColor(jl3Var.getThemedColor(ave.X5));
            } else if (f5 == 0.0f && (xk3Var = jl3Var.b0) != null) {
                xk3Var.setTranslationY(jl3Var.B3() + jl3Var.R);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - pm.M(jl3Var.C1 * 2.0f));
            float f6 = jl3Var.C1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = jl3Var.C1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(jl3Var.getThemedColor(ave.X5));
                if (!jl3Var.v3 && jl3Var.w3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - pm.M(jl3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                xk3 xk3Var2 = jl3Var.b0;
                if (xk3Var2 != null) {
                    aVar = ((e) jl3Var).actionBar;
                    int height = aVar.getHeight();
                    xk3Var2.setTranslationY(jl3Var.B3() + (i2 - (height + (jl3Var.D0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) jl3Var).inPreviewMode;
            if (!z2) {
                if (jl3Var.z3 > 0.0f) {
                    paint2.setColor(jl3Var.getThemedColor(ave.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - pm.M(jl3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - pm.M(jl3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        jl3Var.C3 = 0.0f;
        jl3Var.B3 = 0.0f;
        float min = 0.0f - Math.min((pm.M(48.0f) + pm.M(jl3Var.O ? 81.0f : 0.0f)) + jl3Var.R, jl3Var.z3 * (pm.M(48.0f) + pm.M(jl3Var.O ? 81.0f : 0.0f)));
        jl3Var.C3 = min;
        jl3Var.B3 = min;
        ek3 ek3Var2 = jl3Var.K3;
        if (ek3Var2 == null || !ek3Var2.c()) {
            xk3 xk3Var3 = jl3Var.b0;
            if (xk3Var3 != null) {
                xk3Var3.setTranslationY(pm.V1(((jl3Var.R + jl3Var.C3) + jl3Var.X) - pm.M(4.0f), -pm.M((jl3Var.O ? 81 : 0) + 48), jl3Var.C1));
            }
            f = 1.0f;
        } else {
            float f8 = jl3Var.K3.e;
            float x3 = jl3Var.C3 - ((jl3Var.x3() + jl3Var.R) * f8);
            jl3Var.C3 = x3;
            jl3Var.B3 = x3;
            f = jl3Var.K0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            yk3 yk3Var = jl3Var.D0;
            if (yk3Var != null && yk3Var.getVisibility() == 0) {
                jl3Var.C3 -= (1.0f - jl3Var.r.e) * jl3Var.D0.getMeasuredHeight();
            }
            xk3 xk3Var4 = jl3Var.b0;
            if (xk3Var4 != null) {
                xk3Var4.setTranslationY(jl3Var.B3() + pm.V1(jl3Var.R + jl3Var.C3, -pm.M(jl3Var.O ? 81.0f : 0.0f), f8));
            }
            if (jl3Var.H) {
                float f9 = jl3Var.I ? 0.0f : jl3Var.R;
                f2 = -pm.V1(-f9, f9, jl3Var.K3.e);
            } else {
                f2 = 0.0f;
            }
            jl3Var.i0[0].setTranslationY(f2 - (((jl3Var.O ? pm.M(81.0f) + 0.0f : 0.0f) + pm.M(48.0f)) * jl3Var.K3.e));
        }
        jl3Var.y5();
        jl3Var.N5(f);
        super.dispatchDraw(canvas);
        jl3Var.s3(canvas, i2);
        wb wbVar = jl3Var.O0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            float alpha = jl3Var.O0.getAlpha();
            wb wbVar2 = jl3Var.O0;
            if (alpha == 1.0f) {
                wbVar2.draw(canvas);
            } else if (wbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(jl3Var.O0.getLeft(), jl3Var.O0.getTop(), jl3Var.O0.getRight(), jl3Var.O0.getBottom(), (int) (jl3Var.O0.getAlpha() * 255.0f), 31);
                canvas.translate(jl3Var.O0.getLeft(), jl3Var.O0.getTop());
                jl3Var.O0.draw(canvas);
                canvas.restore();
            }
        }
        if (!jl3Var.a0 && jl3Var.d3 == 0) {
            pm.P(canvas, this, jl3Var.getThemedColor(ave.X5), jl3Var.p4, 1.0f);
        }
        jl3Var.Z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.h0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        jl3 jl3Var = this.i0;
        if (view == jl3Var.O0) {
            return true;
        }
        il3[] il3VarArr = jl3Var.i0;
        if (view == il3VarArr[0] || ((il3VarArr.length > 1 && view == il3VarArr[1]) || view == jl3Var.O1 || view == jl3Var.D0)) {
            canvas.save();
            if (view != jl3Var.O1 && view != jl3Var.D0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = jl3Var.g4;
            if (f != 1.0f) {
                if (jl3Var.h4) {
                    canvas.translate((1.0f - jl3Var.g4) * pm.M(40.0f) * (-1), 0.0f);
                } else {
                    float u = dd8.u(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - jl3Var.g4) * (-pm.M(4.0f)), 0.0f);
                    canvas.scale(u, u, 0.0f, (-getY()) + jl3Var.R + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) jl3Var).actionBar;
        if (view != aVar || jl3Var.g4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (jl3Var.h4) {
            canvas.translate((1.0f - jl3Var.g4) * pm.M(40.0f) * (-1), 0.0f);
        } else {
            float u2 = dd8.u(1.0f, jl3Var.g4, 0.05f, 1.0f);
            canvas.translate((1.0f - jl3Var.g4) * (-pm.M(4.0f)), 0.0f);
            aVar2 = ((e) jl3Var).actionBar;
            canvas.scale(u2, u2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? pm.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn cnVar = this.i0.I3;
        if (cnVar != null) {
            cnVar.a();
        }
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn cnVar = this.i0.I3;
        if (cnVar != null) {
            cnVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        yk3 yk3Var;
        int actionMasked = motionEvent.getActionMasked();
        jl3 jl3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) jl3Var).actionBar;
            if (aVar.D()) {
                jl3Var.d1 = true;
            }
        }
        return R() || ((yk3Var = jl3Var.D0) != null && yk3Var.T) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jl3 jl3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        bk3 bk3Var;
        bk3 bk3Var2;
        a aVar2;
        a aVar3;
        cl3 cl3Var = this;
        int childCount = cl3Var.getChildCount();
        int J = cl3Var.J();
        int i11 = 0;
        cl3Var.setBottomClip(0);
        int measuredWidth = cl3Var.getMeasuredWidth();
        int measuredHeight = cl3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            jl3Var = cl3Var.i0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = cl3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & ws7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + cl3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != jl3Var.b0 || childAt == jl3Var.d0 || childAt == (bk3Var2 = jl3Var.I0)) {
                            aVar = ((e) jl3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != jl3Var.b0 && childAt != jl3Var.I0 && childAt != jl3Var.d0) {
                                i10 += pm.M(48.0f);
                            }
                            if (jl3Var.O && childAt == jl3Var.b0) {
                                i10 = pm.M(81.0f) + i10;
                            }
                            bk3Var = jl3Var.I0;
                            if (childAt == bk3Var && bk3Var.getPremiumHint() != null) {
                                jl3Var.I0.getPremiumHint().layout(i7, vp1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, jl3Var.I0.getPremiumHint().getMeasuredHeight() + vp1.h(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == jl3Var.b0) {
                                i10 += pm.M(2.0f);
                            }
                        } else if (childAt == jl3Var.G0) {
                            i10 = -pm.M(jl3Var.a);
                        } else if (childAt instanceof q93) {
                            aVar3 = ((e) jl3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof il3) {
                            i10 = i11;
                        } else if (childAt == jl3Var.O1 || childAt == jl3Var.P1 || childAt == jl3Var.D0) {
                            aVar2 = ((e) jl3Var).actionBar;
                            i10 = pm.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (bk3Var2 != null && bk3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != jl3Var.b0) {
                    }
                    aVar = ((e) jl3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != jl3Var.b0) {
                        i10 += pm.M(48.0f);
                    }
                    if (jl3Var.O) {
                        i10 = pm.M(81.0f) + i10;
                    }
                    bk3Var = jl3Var.I0;
                    if (childAt == bk3Var) {
                        jl3Var.I0.getPremiumHint().layout(i7, vp1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, jl3Var.I0.getPremiumHint().getMeasuredHeight() + vp1.h(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == jl3Var.b0) {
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
                if (childAt != jl3Var.b0) {
                }
                aVar = ((e) jl3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != jl3Var.b0) {
                }
                if (jl3Var.O) {
                }
                bk3Var = jl3Var.I0;
                if (childAt == bk3Var) {
                }
                if (childAt == jl3Var.b0) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            cl3Var = this;
        }
        sk3 sk3Var = jl3Var.G0;
        if (sk3Var != null) {
            sk3Var.setKeyboardHeight(J);
        }
        K();
        jl3Var.E5();
        jl3Var.y5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        jl3 jl3Var = this.i0;
        byte b = jl3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = jl3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) jl3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? pm.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) jl3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) jl3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof q93) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = pm.M(10.0f);
                        int M2 = pm.M(2.0f) + size3;
                        aVar4 = ((e) jl3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof il3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = pm.M(2.0f) + size2;
                        if (jl3Var.K3.c()) {
                            if (jl3Var.x) {
                                M3 = pm.M(50.0f) + M3;
                            }
                            if (jl3Var.O) {
                                M3 = pm.M(81.0f) + M3;
                            }
                            M3 = pm.M(48.0f) + M3;
                        }
                        int i4 = M3 + jl3Var.T;
                        if (jl3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = jl3Var.i4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        sk3 sk3Var = jl3Var.G0;
                        if (childAt == sk3Var) {
                            sk3Var.setTranslationY(jl3Var.M0);
                            jl3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(pm.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            jl3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = pm.Q;
                            aVar3 = ((e) jl3Var).actionBar;
                            rect.set(0, (pm.M(b) + aVar3.getMeasuredHeight()) - pm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            uj3 uj3Var = jl3Var.G1;
                            if (uj3Var == null || !uj3Var.b1(childAt)) {
                                if (childAt == jl3Var.K3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = jl3Var.i4 ? (int) (size4 * 0.05f) : 0;
                                    jl3Var.K3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!pm.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (pm.S1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(320.0f), getPaddingTop() + (size2 - pm.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - pm.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new bl3(this, (byte) 1));
            this.g0 = z;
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
        fo5 fo5Var;
        yk3 yk3Var;
        fo5 fo5Var2;
        fo5 fo5Var3;
        fo5 fo5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        ma2 ma2Var;
        jl3 jl3Var = this.i0;
        fo5Var = ((e) jl3Var).parentLayout;
        Object[] objArr = 0;
        if (fo5Var != null && (yk3Var = jl3Var.D0) != null && !yk3Var.n && !jl3Var.o2 && !jl3Var.K3.c()) {
            fo5Var2 = ((e) jl3Var).parentLayout;
            if (!((ActionBarLayout) fo5Var2).i()) {
                fo5Var3 = ((e) jl3Var).parentLayout;
                if (!((ActionBarLayout) fo5Var3).w()) {
                    fo5Var4 = ((e) jl3Var).parentLayout;
                    if (!((ActionBarLayout) fo5Var4).n && (motionEvent == null || jl3Var.r3 || (motionEvent.getY() > T() + U() && ((ma2Var = jl3Var.D1) == null || ma2Var.getVisibility() != 0 || motionEvent.getY() < jl3Var.D1.getY())))) {
                        if (jl3Var.W0 != 3) {
                            i = ((e) jl3Var).currentAccount;
                            if (oia.m(i) != 5) {
                                i2 = ((e) jl3Var).currentAccount;
                                if (oia.m(i2) == 2) {
                                    il3 il3Var = jl3Var.i0[0];
                                    if (il3Var != null) {
                                        int i3 = il3Var.d.h;
                                        if (i3 != 7) {
                                        }
                                    }
                                }
                            }
                        }
                        if (motionEvent != null) {
                            VelocityTracker velocityTracker = this.e0;
                            if (velocityTracker == null) {
                                velocityTracker = VelocityTracker.obtain();
                                this.e0 = velocityTracker;
                            }
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && R()) {
                            jl3Var.r3 = true;
                            this.b0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.c0 = x;
                            boolean z2 = jl3Var.n3;
                            il3[] il3VarArr = jl3Var.i0;
                            float f3 = x;
                            if (z2) {
                                float translationX = jl3Var.i0[0].getTranslationX() + il3VarArr[0].getMeasuredWidth();
                                il3[] il3VarArr2 = jl3Var.i0;
                                if (f3 < translationX) {
                                    jl3Var.o3 = il3VarArr2[0].getTranslationX();
                                } else {
                                    il3 il3Var2 = il3VarArr2[0];
                                    il3 il3Var3 = il3VarArr2[1];
                                    il3VarArr2[0] = il3Var3;
                                    il3VarArr2[1] = il3Var2;
                                    jl3Var.n3 = false;
                                    jl3Var.o3 = il3Var3.getTranslationX();
                                    jl3Var.D0.j(1.0f, jl3Var.i0[0].h);
                                    jl3Var.D0.j(jl3Var.o3 / r10[0].getMeasuredWidth(), jl3Var.i0[1].h);
                                    jl3Var.x5(true);
                                    jl3Var.i0[0].d.getClass();
                                    jl3Var.i0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = jl3Var.i0[1].getTranslationX() + il3VarArr[1].getMeasuredWidth();
                                il3[] il3VarArr3 = jl3Var.i0;
                                if (f3 < translationX2) {
                                    il3 il3Var4 = il3VarArr3[0];
                                    il3 il3Var5 = il3VarArr3[1];
                                    il3VarArr3[0] = il3Var5;
                                    il3VarArr3[1] = il3Var4;
                                    jl3Var.n3 = true;
                                    jl3Var.o3 = il3Var5.getTranslationX();
                                    jl3Var.D0.j(1.0f, jl3Var.i0[0].h);
                                    jl3Var.D0.j((-jl3Var.o3) / r10[0].getMeasuredWidth(), jl3Var.i0[1].h);
                                    jl3Var.x5(true);
                                    jl3Var.i0[0].d.getClass();
                                    jl3Var.i0[1].d.getClass();
                                } else {
                                    jl3Var.o3 = il3VarArr3[0].getTranslationX();
                                }
                            }
                            jl3Var.l3.removeAllListeners();
                            jl3Var.l3.cancel();
                            jl3Var.m3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            jl3Var.o3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !jl3Var.r3 && !jl3Var.s3 && jl3Var.D0.getVisibility() == 0) {
                            this.b0 = motionEvent.getPointerId(0);
                            jl3Var.s3 = true;
                            this.c0 = (int) motionEvent.getX();
                            this.d0 = (int) motionEvent.getY();
                            this.e0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b0) {
                            int x2 = (int) ((motionEvent.getX() - this.c0) + jl3Var.o3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.d0);
                            if (jl3Var.r3 && (!jl3Var.n3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    jl3Var.s3 = true;
                                    jl3Var.r3 = false;
                                    jl3Var.i0[0].setTranslationX(0.0f);
                                    jl3Var.i0[1].setTranslationX(jl3Var.n3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    jl3Var.D0.j(0.0f, jl3Var.i0[1].h);
                                }
                            }
                            if (jl3Var.s3 && !jl3Var.r3) {
                                float d1 = pm.d1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.c0);
                                if (Math.abs(x3) >= d1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (jl3Var.r3) {
                                jl3Var.i0[0].setTranslationX(x2);
                                boolean z3 = jl3Var.n3;
                                il3[] il3VarArr4 = jl3Var.i0;
                                if (z3) {
                                    il3VarArr4[1].setTranslationX(il3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    il3VarArr4[1].setTranslationX(x2 - il3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / jl3Var.i0[0].getMeasuredWidth();
                                il3 il3Var6 = jl3Var.i0[1];
                                if (il3Var6.I && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    jl3Var.D0.n(jl3Var.i0[1].h);
                                    pm.i3(new bl3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                jl3Var.D0.j(abs2, il3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.b0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.e0.computeCurrentVelocity(1000, jl3Var.q3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.e0.getXVelocity();
                                f2 = this.e0.getYVelocity();
                                if (!jl3Var.r3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (jl3Var.r3) {
                                float x4 = jl3Var.i0[0].getX();
                                jl3Var.l3 = new AnimatorSet();
                                if (jl3Var.i0[1].I) {
                                    jl3Var.p3 = true;
                                    z = true;
                                } else if (jl3Var.o3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = jl3Var.n3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        jl3Var.p3 = z;
                                    } else {
                                        il3[] il3VarArr5 = jl3Var.i0;
                                        if (z4) {
                                            z = il3VarArr5[1].getX() > ((float) (jl3Var.i0[0].getMeasuredWidth() >> 1));
                                            jl3Var.p3 = z;
                                        } else {
                                            z = il3VarArr5[0].getX() < ((float) (jl3Var.i0[0].getMeasuredWidth() >> 1));
                                            jl3Var.p3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) jl3Var.i0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    jl3Var.p3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = jl3Var.n3;
                                    AnimatorSet animatorSet = jl3Var.l3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(jl3Var.i0[0], (Property<il3, Float>) property, 0.0f), ObjectAnimator.ofFloat(jl3Var.i0[1], (Property<il3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(jl3Var.i0[0], (Property<il3, Float>) property, 0.0f), ObjectAnimator.ofFloat(jl3Var.i0[1], (Property<il3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = jl3Var.i0[0].getMeasuredWidth() - Math.abs(x4);
                                    jl3Var.P5(jl3Var.i0[1].h, true);
                                    boolean z6 = jl3Var.n3;
                                    AnimatorSet animatorSet2 = jl3Var.l3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jl3Var.i0[0], (Property<il3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(jl3Var.i0[1], (Property<il3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jl3Var.i0[0], (Property<il3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(jl3Var.i0[1], (Property<il3, Float>) property, 0.0f));
                                    }
                                }
                                jl3Var.l3.setInterpolator(jl3.K4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (pm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                jl3Var.l3.setDuration(Math.max(ws7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                jl3Var.l3.addListener(new qf2((Object) this, (byte) 13));
                                jl3Var.l3.start();
                                jl3Var.m3 = true;
                                jl3Var.r3 = false;
                            } else {
                                jl3Var.s3 = false;
                                aVar = ((e) jl3Var).actionBar;
                                aVar.setEnabled(true);
                                jl3Var.D0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.e0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.e0 = null;
                            }
                        }
                        return jl3Var.r3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        jl3 jl3Var = this.i0;
        if (jl3Var.s3 && !jl3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
