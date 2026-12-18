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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uo3 extends l4b {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final qm2 h0;
    public final /* synthetic */ bp3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo3(bp3 bp3Var, Context context) {
        super(context, null);
        this.i0 = bp3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new qm2(new uu6(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        bp3 bp3Var = this.i0;
        if (!bp3Var.m3) {
            return false;
        }
        boolean z = bp3Var.p3;
        ap3[] ap3VarArr = bp3Var.i0;
        if (!z) {
            if (Math.abs(ap3VarArr[1].getTranslationX()) < 1.0f) {
                bp3Var.i0[0].setTranslationX(r0.getMeasuredWidth() * (bp3Var.n3 ? -1 : 1));
                bp3Var.i0[1].setTranslationX(0.0f);
                bp3Var.r5(true);
                animatorSet = bp3Var.l3;
                if (animatorSet != null) {
                }
                bp3Var.m3 = false;
            }
            return bp3Var.m3;
        }
        if (Math.abs(ap3VarArr[0].getTranslationX()) < 1.0f) {
            bp3Var.i0[0].setTranslationX(0.0f);
            bp3Var.i0[1].setTranslationX(r0[0].getMeasuredWidth() * (bp3Var.n3 ? 1 : -1));
            bp3Var.r5(true);
            animatorSet = bp3Var.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
                bp3Var.l3 = null;
            }
            bp3Var.m3 = false;
        }
        return bp3Var.m3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = v18.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = v18.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (j6c.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        f6c f6cVar;
        f6c f6cVar2;
        int i2;
        f6c f6cVar3;
        if (hwa.f()) {
            bp3 bp3Var = this.i0;
            if (bp3Var.v4 != null) {
                i = ((e) bp3Var).currentAccount;
                f6cVar = ((e) bp3Var).resourceProvider;
                if (pfe.d(i, f6cVar)) {
                    f6cVar2 = ((e) bp3Var).resourceProvider;
                    if (f6cVar2 != null) {
                        f6cVar3 = ((e) bp3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    bp3Var.v4.t(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        bp3 bp3Var = this.i0;
        aVar = ((e) bp3Var).actionBar;
        float height = aVar.getHeight();
        tn3 tn3Var = bp3Var.K3;
        float f = (tn3Var == null || !tn3Var.c()) ? 0.0f : bp3Var.K3.e;
        if (bp3Var.O) {
            height = nk4.z(1.0f, bp3Var.z3, (1.0f - f) * (1.0f - bp3Var.C1) * cm.M(81.0f), height);
        }
        return (int) nk4.z(1.0f, f, (1.0f - bp3Var.C1) * (1.0f - bp3Var.z3) * cm.M(48.0f), height + bp3Var.X);
    }

    public final int U() {
        bp3 bp3Var = this.i0;
        float f = bp3Var.R;
        tn3 tn3Var = bp3Var.K3;
        return (int) nk4.z(1.0f, bp3Var.C1, nk4.h(1.0f, (tn3Var == null || !tn3Var.c()) ? 0.0f : bp3Var.K3.e, 1.0f - bp3Var.z3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        bp3 bp3Var = this.i0;
        po3 po3Var = bp3Var.D0;
        int i = po3Var.o0.get(po3Var.O + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        bp3Var.s3 = false;
        bp3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + bp3Var.o3);
        aVar = ((e) bp3Var).actionBar;
        aVar.setEnabled(false);
        bp3Var.D0.setEnabled(false);
        ap3 ap3Var = bp3Var.i0[1];
        ap3Var.h = i;
        ap3Var.setVisibility(0);
        bp3Var.n3 = z;
        bp3Var.r5(false);
        bp3Var.w5(true);
        ap3[] ap3VarArr = bp3Var.i0;
        if (z) {
            ap3VarArr[1].setTranslationX(ap3VarArr[0].getMeasuredWidth());
            return true;
        }
        ap3VarArr[1].setTranslationX(-ap3VarArr[0].getMeasuredWidth());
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
        b95 b95Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        oo3 oo3Var;
        a aVar;
        tn3 tn3Var;
        bp3 bp3Var = this.i0;
        Paint paint = bp3Var.k1;
        b95Var = ((e) bp3Var).glassEngine;
        b95Var.g();
        if (bp3Var.U && (((tn3Var = bp3Var.K3) == null || !tn3Var.c()) && bp3Var.z3 == 0.0f)) {
            bp3Var.U = false;
            int i = (bp3Var.F3() && bp3Var.i0[0].s == 0) ? 1 : 0;
            xo3 xo3Var = bp3Var.i0[0].a;
            boolean z3 = bp3Var.V;
            if (z3) {
                if (!bp3Var.g1) {
                    if (i == 0) {
                        bp3Var.V = false;
                        z3 = false;
                    }
                    if (z3) {
                        co9 O = xo3Var.O(0, false);
                        if (O == null) {
                            bp3Var.V = false;
                        } else {
                            View view = O.a;
                            if (view.getBottom() <= xo3Var.getPaddingTop() - cm.M(81.0f)) {
                                bp3Var.V = false;
                            } else if (view.getTop() >= xo3Var.getPaddingTop()) {
                                bp3Var.V = false;
                            }
                        }
                        if (bp3Var.V) {
                        }
                    }
                }
                i = 0;
            }
            co9 O2 = xo3Var.O(i, false);
            if (O2 != null) {
                float paddingTop = xo3Var.getPaddingTop() - O2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -bp3Var.x3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    bp3Var.e5(f3);
                } else {
                    bp3Var.e5(0.0f);
                }
            } else {
                bp3Var.e5(-bp3Var.x3());
            }
        }
        int T = T();
        z = ((e) bp3Var).inPreviewMode;
        int U = z ? cm.m : U();
        int i2 = T + U;
        bp3Var.K3.setCurrentTop(i2);
        boolean z4 = bp3Var.x3;
        Paint paint2 = this.a0;
        Rect rect = this.f0;
        if (z4) {
            float f5 = bp3Var.C1;
            if (f5 == 1.0f) {
                paint2.setColor(bp3Var.getThemedColor(j6c.X5));
            } else if (f5 == 0.0f && (oo3Var = bp3Var.b0) != null) {
                oo3Var.setTranslationY(bp3Var.B3() + bp3Var.R);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - cm.M(bp3Var.C1 * 2.0f));
            float f6 = bp3Var.C1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = bp3Var.C1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(bp3Var.getThemedColor(j6c.X5));
                if (!bp3Var.v3 && bp3Var.w3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - cm.M(bp3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                oo3 oo3Var2 = bp3Var.b0;
                if (oo3Var2 != null) {
                    aVar = ((e) bp3Var).actionBar;
                    int height = aVar.getHeight();
                    oo3Var2.setTranslationY(bp3Var.B3() + (i2 - (height + (bp3Var.D0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) bp3Var).inPreviewMode;
            if (!z2) {
                if (bp3Var.z3 > 0.0f) {
                    paint2.setColor(bp3Var.getThemedColor(j6c.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - cm.M(bp3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - cm.M(bp3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        bp3Var.C3 = 0.0f;
        bp3Var.B3 = 0.0f;
        float min = 0.0f - Math.min((cm.M(48.0f) + cm.M(bp3Var.O ? 81.0f : 0.0f)) + bp3Var.R, bp3Var.z3 * (cm.M(48.0f) + cm.M(bp3Var.O ? 81.0f : 0.0f)));
        bp3Var.C3 = min;
        bp3Var.B3 = min;
        tn3 tn3Var2 = bp3Var.K3;
        if (tn3Var2 == null || !tn3Var2.c()) {
            oo3 oo3Var3 = bp3Var.b0;
            if (oo3Var3 != null) {
                oo3Var3.setTranslationY(cm.U1(((bp3Var.R + bp3Var.C3) + bp3Var.X) - cm.M(4.0f), -cm.M((bp3Var.O ? 81 : 0) + 48), bp3Var.C1));
            }
            f = 1.0f;
        } else {
            float f8 = bp3Var.K3.e;
            float x3 = bp3Var.C3 - ((bp3Var.x3() + bp3Var.R) * f8);
            bp3Var.C3 = x3;
            bp3Var.B3 = x3;
            f = bp3Var.K0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            po3 po3Var = bp3Var.D0;
            if (po3Var != null && po3Var.getVisibility() == 0) {
                bp3Var.C3 -= (1.0f - bp3Var.r.e) * bp3Var.D0.getMeasuredHeight();
            }
            oo3 oo3Var4 = bp3Var.b0;
            if (oo3Var4 != null) {
                oo3Var4.setTranslationY(bp3Var.B3() + cm.U1(bp3Var.R + bp3Var.C3, -cm.M(bp3Var.O ? 81.0f : 0.0f), f8));
            }
            if (bp3Var.H) {
                float f9 = bp3Var.I ? 0.0f : bp3Var.R;
                f2 = -cm.U1(-f9, f9, bp3Var.K3.e);
            } else {
                f2 = 0.0f;
            }
            bp3Var.i0[0].setTranslationY(f2 - (((bp3Var.O ? cm.M(81.0f) + 0.0f : 0.0f) + cm.M(48.0f)) * bp3Var.K3.e));
        }
        bp3Var.x5();
        bp3Var.M5(f);
        super.dispatchDraw(canvas);
        bp3Var.s3(canvas, i2);
        wb wbVar = bp3Var.O0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            float alpha = bp3Var.O0.getAlpha();
            wb wbVar2 = bp3Var.O0;
            if (alpha == 1.0f) {
                wbVar2.draw(canvas);
            } else if (wbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(bp3Var.O0.getLeft(), bp3Var.O0.getTop(), bp3Var.O0.getRight(), bp3Var.O0.getBottom(), (int) (bp3Var.O0.getAlpha() * 255.0f), 31);
                canvas.translate(bp3Var.O0.getLeft(), bp3Var.O0.getTop());
                bp3Var.O0.draw(canvas);
                canvas.restore();
            }
        }
        if (!bp3Var.a0 && bp3Var.d3 == 0) {
            cm.P(canvas, this, bp3Var.getThemedColor(j6c.X5), bp3Var.p4, 1.0f);
        }
        bp3Var.Z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.h0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        bp3 bp3Var = this.i0;
        if (view == bp3Var.O0) {
            return true;
        }
        ap3[] ap3VarArr = bp3Var.i0;
        if (view == ap3VarArr[0] || ((ap3VarArr.length > 1 && view == ap3VarArr[1]) || view == bp3Var.O1 || view == bp3Var.D0)) {
            canvas.save();
            if (view != bp3Var.O1 && view != bp3Var.D0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = bp3Var.g4;
            if (f != 1.0f) {
                if (bp3Var.h4) {
                    canvas.translate((1.0f - bp3Var.g4) * cm.M(40.0f) * (-1), 0.0f);
                } else {
                    float e = le9.e(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - bp3Var.g4) * (-cm.M(4.0f)), 0.0f);
                    canvas.scale(e, e, 0.0f, (-getY()) + bp3Var.R + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) bp3Var).actionBar;
        if (view != aVar || bp3Var.g4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (bp3Var.h4) {
            canvas.translate((1.0f - bp3Var.g4) * cm.M(40.0f) * (-1), 0.0f);
        } else {
            float e2 = le9.e(1.0f, bp3Var.g4, 0.05f, 1.0f);
            canvas.translate((1.0f - bp3Var.g4) * (-cm.M(4.0f)), 0.0f);
            aVar2 = ((e) bp3Var).actionBar;
            canvas.scale(e2, e2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? cm.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pm pmVar = this.i0.I3;
        if (pmVar != null) {
            pmVar.a();
        }
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm pmVar = this.i0.I3;
        if (pmVar != null) {
            pmVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        po3 po3Var;
        int actionMasked = motionEvent.getActionMasked();
        bp3 bp3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) bp3Var).actionBar;
            if (aVar.B()) {
                bp3Var.d1 = true;
            }
        }
        return R() || ((po3Var = bp3Var.D0) != null && po3Var.T) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bp3 bp3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        qn3 qn3Var;
        qn3 qn3Var2;
        a aVar2;
        a aVar3;
        uo3 uo3Var = this;
        int childCount = uo3Var.getChildCount();
        int J = uo3Var.J();
        int i11 = 0;
        uo3Var.setBottomClip(0);
        int measuredWidth = uo3Var.getMeasuredWidth();
        int measuredHeight = uo3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            bp3Var = uo3Var.i0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = uo3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & v18.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + uo3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != bp3Var.b0 || childAt == bp3Var.d0 || childAt == (qn3Var2 = bp3Var.I0)) {
                            aVar = ((e) bp3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != bp3Var.b0 && childAt != bp3Var.I0 && childAt != bp3Var.d0) {
                                i10 += cm.M(48.0f);
                            }
                            if (bp3Var.O && childAt == bp3Var.b0) {
                                i10 = cm.M(81.0f) + i10;
                            }
                            qn3Var = bp3Var.I0;
                            if (childAt == qn3Var && qn3Var.getPremiumHint() != null) {
                                bp3Var.I0.getPremiumHint().layout(i7, fr1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, bp3Var.I0.getPremiumHint().getMeasuredHeight() + fr1.h(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == bp3Var.b0) {
                                i10 += cm.M(2.0f);
                            }
                        } else if (childAt == bp3Var.G0) {
                            i10 = -cm.M(bp3Var.a);
                        } else if (childAt instanceof ed3) {
                            aVar3 = ((e) bp3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof ap3) {
                            i10 = i11;
                        } else if (childAt == bp3Var.O1 || childAt == bp3Var.P1 || childAt == bp3Var.D0) {
                            aVar2 = ((e) bp3Var).actionBar;
                            i10 = cm.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (qn3Var2 != null && qn3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != bp3Var.b0) {
                    }
                    aVar = ((e) bp3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != bp3Var.b0) {
                        i10 += cm.M(48.0f);
                    }
                    if (bp3Var.O) {
                        i10 = cm.M(81.0f) + i10;
                    }
                    qn3Var = bp3Var.I0;
                    if (childAt == qn3Var) {
                        bp3Var.I0.getPremiumHint().layout(i7, fr1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, bp3Var.I0.getPremiumHint().getMeasuredHeight() + fr1.h(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == bp3Var.b0) {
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
                if (childAt != bp3Var.b0) {
                }
                aVar = ((e) bp3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != bp3Var.b0) {
                }
                if (bp3Var.O) {
                }
                qn3Var = bp3Var.I0;
                if (childAt == qn3Var) {
                }
                if (childAt == bp3Var.b0) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            uo3Var = this;
        }
        io3 io3Var = bp3Var.G0;
        if (io3Var != null) {
            io3Var.setKeyboardHeight(J);
        }
        K();
        bp3Var.D5();
        bp3Var.x5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        bp3 bp3Var = this.i0;
        byte b = bp3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = bp3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) bp3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? cm.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) bp3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) bp3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof ed3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = cm.M(10.0f);
                        int M2 = cm.M(2.0f) + size3;
                        aVar4 = ((e) bp3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof ap3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = cm.M(2.0f) + size2;
                        if (bp3Var.K3.c()) {
                            if (bp3Var.x) {
                                M3 = cm.M(50.0f) + M3;
                            }
                            if (bp3Var.O) {
                                M3 = cm.M(81.0f) + M3;
                            }
                            M3 = cm.M(48.0f) + M3;
                        }
                        int i4 = M3 + bp3Var.T;
                        if (bp3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = bp3Var.i4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(cm.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        io3 io3Var = bp3Var.G0;
                        if (childAt == io3Var) {
                            io3Var.setTranslationY(bp3Var.M0);
                            bp3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(cm.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            bp3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = cm.Q;
                            aVar3 = ((e) bp3Var).actionBar;
                            rect.set(0, (cm.M(b) + aVar3.getMeasuredHeight()) - cm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            jn3 jn3Var = bp3Var.G1;
                            if (jn3Var == null || !jn3Var.X0(childAt)) {
                                if (childAt == bp3Var.K3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = bp3Var.i4 ? (int) (size4 * 0.05f) : 0;
                                    bp3Var.K3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(cm.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!cm.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (cm.R1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(320.0f), getPaddingTop() + (size2 - cm.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - cm.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new to3(this, (byte) 1));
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
        aw5 aw5Var;
        po3 po3Var;
        aw5 aw5Var2;
        aw5 aw5Var3;
        aw5 aw5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        dd2 dd2Var;
        bp3 bp3Var = this.i0;
        aw5Var = ((e) bp3Var).parentLayout;
        Object[] objArr = 0;
        if (aw5Var != null && (po3Var = bp3Var.D0) != null && !po3Var.n && !bp3Var.o2 && !bp3Var.K3.c()) {
            aw5Var2 = ((e) bp3Var).parentLayout;
            if (!((ActionBarLayout) aw5Var2).h()) {
                aw5Var3 = ((e) bp3Var).parentLayout;
                if (!((ActionBarLayout) aw5Var3).v()) {
                    aw5Var4 = ((e) bp3Var).parentLayout;
                    if (!((ActionBarLayout) aw5Var4).n && (motionEvent == null || bp3Var.r3 || (motionEvent.getY() > T() + U() && ((dd2Var = bp3Var.D1) == null || dd2Var.getVisibility() != 0 || motionEvent.getY() < bp3Var.D1.getY())))) {
                        if (bp3Var.W0 != 3) {
                            i = ((e) bp3Var).currentAccount;
                            if (hwa.m(i) != 5) {
                                i2 = ((e) bp3Var).currentAccount;
                                if (hwa.m(i2) == 2) {
                                    ap3 ap3Var = bp3Var.i0[0];
                                    if (ap3Var != null) {
                                        int i3 = ap3Var.d.h;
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
                            bp3Var.r3 = true;
                            this.b0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.c0 = x;
                            boolean z2 = bp3Var.n3;
                            ap3[] ap3VarArr = bp3Var.i0;
                            float f3 = x;
                            if (z2) {
                                float translationX = bp3Var.i0[0].getTranslationX() + ap3VarArr[0].getMeasuredWidth();
                                ap3[] ap3VarArr2 = bp3Var.i0;
                                if (f3 < translationX) {
                                    bp3Var.o3 = ap3VarArr2[0].getTranslationX();
                                } else {
                                    ap3 ap3Var2 = ap3VarArr2[0];
                                    ap3 ap3Var3 = ap3VarArr2[1];
                                    ap3VarArr2[0] = ap3Var3;
                                    ap3VarArr2[1] = ap3Var2;
                                    bp3Var.n3 = false;
                                    bp3Var.o3 = ap3Var3.getTranslationX();
                                    bp3Var.D0.j(1.0f, bp3Var.i0[0].h);
                                    bp3Var.D0.j(bp3Var.o3 / r10[0].getMeasuredWidth(), bp3Var.i0[1].h);
                                    bp3Var.w5(true);
                                    bp3Var.i0[0].d.getClass();
                                    bp3Var.i0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = bp3Var.i0[1].getTranslationX() + ap3VarArr[1].getMeasuredWidth();
                                ap3[] ap3VarArr3 = bp3Var.i0;
                                if (f3 < translationX2) {
                                    ap3 ap3Var4 = ap3VarArr3[0];
                                    ap3 ap3Var5 = ap3VarArr3[1];
                                    ap3VarArr3[0] = ap3Var5;
                                    ap3VarArr3[1] = ap3Var4;
                                    bp3Var.n3 = true;
                                    bp3Var.o3 = ap3Var5.getTranslationX();
                                    bp3Var.D0.j(1.0f, bp3Var.i0[0].h);
                                    bp3Var.D0.j((-bp3Var.o3) / r10[0].getMeasuredWidth(), bp3Var.i0[1].h);
                                    bp3Var.w5(true);
                                    bp3Var.i0[0].d.getClass();
                                    bp3Var.i0[1].d.getClass();
                                } else {
                                    bp3Var.o3 = ap3VarArr3[0].getTranslationX();
                                }
                            }
                            bp3Var.l3.removeAllListeners();
                            bp3Var.l3.cancel();
                            bp3Var.m3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            bp3Var.o3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !bp3Var.r3 && !bp3Var.s3 && bp3Var.D0.getVisibility() == 0) {
                            this.b0 = motionEvent.getPointerId(0);
                            bp3Var.s3 = true;
                            this.c0 = (int) motionEvent.getX();
                            this.d0 = (int) motionEvent.getY();
                            this.e0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b0) {
                            int x2 = (int) ((motionEvent.getX() - this.c0) + bp3Var.o3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.d0);
                            if (bp3Var.r3 && (!bp3Var.n3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    bp3Var.s3 = true;
                                    bp3Var.r3 = false;
                                    bp3Var.i0[0].setTranslationX(0.0f);
                                    bp3Var.i0[1].setTranslationX(bp3Var.n3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    bp3Var.D0.j(0.0f, bp3Var.i0[1].h);
                                }
                            }
                            if (bp3Var.s3 && !bp3Var.r3) {
                                float c1 = cm.c1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.c0);
                                if (Math.abs(x3) >= c1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (bp3Var.r3) {
                                bp3Var.i0[0].setTranslationX(x2);
                                boolean z3 = bp3Var.n3;
                                ap3[] ap3VarArr4 = bp3Var.i0;
                                if (z3) {
                                    ap3VarArr4[1].setTranslationX(ap3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    ap3VarArr4[1].setTranslationX(x2 - ap3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / bp3Var.i0[0].getMeasuredWidth();
                                ap3 ap3Var6 = bp3Var.i0[1];
                                if (ap3Var6.I && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    bp3Var.D0.n(bp3Var.i0[1].h);
                                    cm.g3(new to3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                bp3Var.D0.j(abs2, ap3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.b0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.e0.computeCurrentVelocity(1000, bp3Var.q3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.e0.getXVelocity();
                                f2 = this.e0.getYVelocity();
                                if (!bp3Var.r3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (bp3Var.r3) {
                                float x4 = bp3Var.i0[0].getX();
                                bp3Var.l3 = new AnimatorSet();
                                if (bp3Var.i0[1].I) {
                                    bp3Var.p3 = true;
                                    z = true;
                                } else if (bp3Var.o3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = bp3Var.n3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        bp3Var.p3 = z;
                                    } else {
                                        ap3[] ap3VarArr5 = bp3Var.i0;
                                        if (z4) {
                                            z = ap3VarArr5[1].getX() > ((float) (bp3Var.i0[0].getMeasuredWidth() >> 1));
                                            bp3Var.p3 = z;
                                        } else {
                                            z = ap3VarArr5[0].getX() < ((float) (bp3Var.i0[0].getMeasuredWidth() >> 1));
                                            bp3Var.p3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) bp3Var.i0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    bp3Var.p3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = bp3Var.n3;
                                    AnimatorSet animatorSet = bp3Var.l3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(bp3Var.i0[0], (Property<ap3, Float>) property, 0.0f), ObjectAnimator.ofFloat(bp3Var.i0[1], (Property<ap3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(bp3Var.i0[0], (Property<ap3, Float>) property, 0.0f), ObjectAnimator.ofFloat(bp3Var.i0[1], (Property<ap3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = bp3Var.i0[0].getMeasuredWidth() - Math.abs(x4);
                                    bp3Var.O5(bp3Var.i0[1].h, true);
                                    boolean z6 = bp3Var.n3;
                                    AnimatorSet animatorSet2 = bp3Var.l3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(bp3Var.i0[0], (Property<ap3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(bp3Var.i0[1], (Property<ap3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(bp3Var.i0[0], (Property<ap3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(bp3Var.i0[1], (Property<ap3, Float>) property, 0.0f));
                                    }
                                }
                                bp3Var.l3.setInterpolator(bp3.K4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (cm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                bp3Var.l3.setDuration(Math.max(v18.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                bp3Var.l3.addListener(new bk2(this, (byte) 12));
                                bp3Var.l3.start();
                                bp3Var.m3 = true;
                                bp3Var.r3 = false;
                            } else {
                                bp3Var.s3 = false;
                                aVar = ((e) bp3Var).actionBar;
                                aVar.setEnabled(true);
                                bp3Var.D0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.e0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.e0 = null;
                            }
                        }
                        return bp3Var.r3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        bp3 bp3Var = this.i0;
        if (bp3Var.s3 && !bp3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
