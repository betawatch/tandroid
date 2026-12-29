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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tm3 extends uwa {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final wk2 h0;
    public final /* synthetic */ an3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm3(an3 an3Var, Context context) {
        super(context, null);
        this.i0 = an3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new wk2(new oag(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q() {
        AnimatorSet animatorSet;
        an3 an3Var = this.i0;
        if (!an3Var.m3) {
            return false;
        }
        boolean z = an3Var.p3;
        zm3[] zm3VarArr = an3Var.i0;
        if (!z) {
            if (Math.abs(zm3VarArr[1].getTranslationX()) < 1.0f) {
                an3Var.i0[0].setTranslationX(r0.getMeasuredWidth() * (an3Var.n3 ? -1 : 1));
                an3Var.i0[1].setTranslationX(0.0f);
                an3Var.r5(true);
                animatorSet = an3Var.l3;
                if (animatorSet != null) {
                }
                an3Var.m3 = false;
            }
            return an3Var.m3;
        }
        if (Math.abs(zm3VarArr[0].getTranslationX()) < 1.0f) {
            an3Var.i0[0].setTranslationX(0.0f);
            an3Var.i0[1].setTranslationX(r0[0].getMeasuredWidth() * (an3Var.n3 ? 1 : -1));
            an3Var.r5(true);
            animatorSet = an3Var.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
                an3Var.l3 = null;
            }
            an3Var.m3 = false;
        }
        return an3Var.m3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = ex7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = ex7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (yle.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        ule uleVar;
        ule uleVar2;
        int i2;
        ule uleVar3;
        if (apa.f()) {
            an3 an3Var = this.i0;
            if (an3Var.v4 != null) {
                i = ((e) an3Var).currentAccount;
                uleVar = ((e) an3Var).resourceProvider;
                if (awg.d(i, uleVar)) {
                    uleVar2 = ((e) an3Var).resourceProvider;
                    if (uleVar2 != null) {
                        uleVar3 = ((e) an3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    an3Var.v4.n(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        an3 an3Var = this.i0;
        aVar = ((e) an3Var).actionBar;
        float height = aVar.getHeight();
        ul3 ul3Var = an3Var.K3;
        float f = (ul3Var == null || !ul3Var.c()) ? 0.0f : an3Var.K3.e;
        if (an3Var.O) {
            height = sh4.z(1.0f, an3Var.z3, (1.0f - f) * (1.0f - an3Var.C1) * nm.M(81.0f), height);
        }
        return (int) sh4.z(1.0f, f, (1.0f - an3Var.C1) * (1.0f - an3Var.z3) * nm.M(48.0f), height + an3Var.X);
    }

    public final int U() {
        an3 an3Var = this.i0;
        float f = an3Var.R;
        ul3 ul3Var = an3Var.K3;
        return (int) sh4.z(1.0f, an3Var.C1, sh4.h(1.0f, (ul3Var == null || !ul3Var.c()) ? 0.0f : an3Var.K3.e, 1.0f - an3Var.z3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        an3 an3Var = this.i0;
        om3 om3Var = an3Var.D0;
        int i = om3Var.o0.get(om3Var.O + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        an3Var.s3 = false;
        an3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + an3Var.o3);
        aVar = ((e) an3Var).actionBar;
        aVar.setEnabled(false);
        an3Var.D0.setEnabled(false);
        zm3 zm3Var = an3Var.i0[1];
        zm3Var.h = i;
        zm3Var.setVisibility(0);
        an3Var.n3 = z;
        an3Var.r5(false);
        an3Var.v5(true);
        zm3[] zm3VarArr = an3Var.i0;
        if (z) {
            zm3VarArr[1].setTranslationX(zm3VarArr[0].getMeasuredWidth());
            return true;
        }
        zm3VarArr[1].setTranslationX(-zm3VarArr[0].getMeasuredWidth());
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
        d65 d65Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        nm3 nm3Var;
        a aVar;
        ul3 ul3Var;
        an3 an3Var = this.i0;
        Paint paint = an3Var.k1;
        d65Var = ((e) an3Var).glassEngine;
        d65Var.g();
        if (an3Var.U && (((ul3Var = an3Var.K3) == null || !ul3Var.c()) && an3Var.z3 == 0.0f)) {
            an3Var.U = false;
            int i = (an3Var.F3() && an3Var.i0[0].s == 0) ? 1 : 0;
            wm3 wm3Var = an3Var.i0[0].a;
            boolean z3 = an3Var.V;
            if (z3) {
                if (!an3Var.g1) {
                    if (i == 0) {
                        an3Var.V = false;
                        z3 = false;
                    }
                    if (z3) {
                        ci9 O = wm3Var.O(0, false);
                        if (O == null) {
                            an3Var.V = false;
                        } else {
                            View view = O.a;
                            if (view.getBottom() <= wm3Var.getPaddingTop() - nm.M(81.0f)) {
                                an3Var.V = false;
                            } else if (view.getTop() >= wm3Var.getPaddingTop()) {
                                an3Var.V = false;
                            }
                        }
                        if (an3Var.V) {
                        }
                    }
                }
                i = 0;
            }
            ci9 O2 = wm3Var.O(i, false);
            if (O2 != null) {
                float paddingTop = wm3Var.getPaddingTop() - O2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -an3Var.x3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    an3Var.e5(f3);
                } else {
                    an3Var.e5(0.0f);
                }
            } else {
                an3Var.e5(-an3Var.x3());
            }
        }
        int T = T();
        z = ((e) an3Var).inPreviewMode;
        int U = z ? nm.m : U();
        int i2 = T + U;
        an3Var.K3.setCurrentTop(i2);
        boolean z4 = an3Var.x3;
        Paint paint2 = this.a0;
        Rect rect = this.f0;
        if (z4) {
            float f5 = an3Var.C1;
            if (f5 == 1.0f) {
                paint2.setColor(an3Var.getThemedColor(yle.X5));
            } else if (f5 == 0.0f && (nm3Var = an3Var.b0) != null) {
                nm3Var.setTranslationY(an3Var.B3() + an3Var.R);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - nm.M(an3Var.C1 * 2.0f));
            float f6 = an3Var.C1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = an3Var.C1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(an3Var.getThemedColor(yle.X5));
                if (!an3Var.v3 && an3Var.w3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - nm.M(an3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                nm3 nm3Var2 = an3Var.b0;
                if (nm3Var2 != null) {
                    aVar = ((e) an3Var).actionBar;
                    int height = aVar.getHeight();
                    nm3Var2.setTranslationY(an3Var.B3() + (i2 - (height + (an3Var.D0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) an3Var).inPreviewMode;
            if (!z2) {
                if (an3Var.z3 > 0.0f) {
                    paint2.setColor(an3Var.getThemedColor(yle.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - nm.M(an3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - nm.M(an3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        an3Var.C3 = 0.0f;
        an3Var.B3 = 0.0f;
        float min = 0.0f - Math.min((nm.M(48.0f) + nm.M(an3Var.O ? 81.0f : 0.0f)) + an3Var.R, an3Var.z3 * (nm.M(48.0f) + nm.M(an3Var.O ? 81.0f : 0.0f)));
        an3Var.C3 = min;
        an3Var.B3 = min;
        ul3 ul3Var2 = an3Var.K3;
        if (ul3Var2 == null || !ul3Var2.c()) {
            nm3 nm3Var3 = an3Var.b0;
            if (nm3Var3 != null) {
                nm3Var3.setTranslationY(nm.V1(((an3Var.R + an3Var.C3) + an3Var.X) - nm.M(4.0f), -nm.M((an3Var.O ? 81 : 0) + 48), an3Var.C1));
            }
            f = 1.0f;
        } else {
            float f8 = an3Var.K3.e;
            float x3 = an3Var.C3 - ((an3Var.x3() + an3Var.R) * f8);
            an3Var.C3 = x3;
            an3Var.B3 = x3;
            f = an3Var.K0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            om3 om3Var = an3Var.D0;
            if (om3Var != null && om3Var.getVisibility() == 0) {
                an3Var.C3 -= (1.0f - an3Var.r.e) * an3Var.D0.getMeasuredHeight();
            }
            nm3 nm3Var4 = an3Var.b0;
            if (nm3Var4 != null) {
                nm3Var4.setTranslationY(an3Var.B3() + nm.V1(an3Var.R + an3Var.C3, -nm.M(an3Var.O ? 81.0f : 0.0f), f8));
            }
            if (an3Var.H) {
                float f9 = an3Var.I ? 0.0f : an3Var.R;
                f2 = -nm.V1(-f9, f9, an3Var.K3.e);
            } else {
                f2 = 0.0f;
            }
            an3Var.i0[0].setTranslationY(f2 - (((an3Var.O ? nm.M(81.0f) + 0.0f : 0.0f) + nm.M(48.0f)) * an3Var.K3.e));
        }
        an3Var.w5();
        an3Var.L5(f);
        super.dispatchDraw(canvas);
        an3Var.s3(canvas, i2);
        ub ubVar = an3Var.O0;
        if (ubVar != null && ubVar.getVisibility() == 0) {
            float alpha = an3Var.O0.getAlpha();
            ub ubVar2 = an3Var.O0;
            if (alpha == 1.0f) {
                ubVar2.draw(canvas);
            } else if (ubVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(an3Var.O0.getLeft(), an3Var.O0.getTop(), an3Var.O0.getRight(), an3Var.O0.getBottom(), (int) (an3Var.O0.getAlpha() * 255.0f), 31);
                canvas.translate(an3Var.O0.getLeft(), an3Var.O0.getTop());
                an3Var.O0.draw(canvas);
                canvas.restore();
            }
        }
        if (!an3Var.a0 && an3Var.d3 == 0) {
            nm.P(canvas, this, an3Var.getThemedColor(yle.X5), an3Var.p4, 1.0f);
        }
        an3Var.Z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.h0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        an3 an3Var = this.i0;
        if (view == an3Var.O0) {
            return true;
        }
        zm3[] zm3VarArr = an3Var.i0;
        if (view == zm3VarArr[0] || ((zm3VarArr.length > 1 && view == zm3VarArr[1]) || view == an3Var.O1 || view == an3Var.D0)) {
            canvas.save();
            if (view != an3Var.O1 && view != an3Var.D0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = an3Var.g4;
            if (f != 1.0f) {
                if (an3Var.h4) {
                    canvas.translate((1.0f - an3Var.g4) * nm.M(40.0f) * (-1), 0.0f);
                } else {
                    float d = y69.d(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - an3Var.g4) * (-nm.M(4.0f)), 0.0f);
                    canvas.scale(d, d, 0.0f, (-getY()) + an3Var.R + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) an3Var).actionBar;
        if (view != aVar || an3Var.g4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (an3Var.h4) {
            canvas.translate((1.0f - an3Var.g4) * nm.M(40.0f) * (-1), 0.0f);
        } else {
            float d2 = y69.d(1.0f, an3Var.g4, 0.05f, 1.0f);
            canvas.translate((1.0f - an3Var.g4) * (-nm.M(4.0f)), 0.0f);
            aVar2 = ((e) an3Var).actionBar;
            canvas.scale(d2, d2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? nm.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an anVar = this.i0.I3;
        if (anVar != null) {
            anVar.a();
        }
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an anVar = this.i0.I3;
        if (anVar != null) {
            anVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        om3 om3Var;
        int actionMasked = motionEvent.getActionMasked();
        an3 an3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) an3Var).actionBar;
            if (aVar.D()) {
                an3Var.d1 = true;
            }
        }
        return Q() || ((om3Var = an3Var.D0) != null && om3Var.T) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // uwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        an3 an3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        rl3 rl3Var;
        rl3 rl3Var2;
        a aVar2;
        a aVar3;
        tm3 tm3Var = this;
        int childCount = tm3Var.getChildCount();
        int J = tm3Var.J();
        int i11 = 0;
        tm3Var.setBottomClip(0);
        int measuredWidth = tm3Var.getMeasuredWidth();
        int measuredHeight = tm3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            an3Var = tm3Var.i0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = tm3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & ex7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + tm3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != an3Var.b0 || childAt == an3Var.d0 || childAt == (rl3Var2 = an3Var.I0)) {
                            aVar = ((e) an3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != an3Var.b0 && childAt != an3Var.I0 && childAt != an3Var.d0) {
                                i10 += nm.M(48.0f);
                            }
                            if (an3Var.O && childAt == an3Var.b0) {
                                i10 = nm.M(81.0f) + i10;
                            }
                            rl3Var = an3Var.I0;
                            if (childAt == rl3Var && rl3Var.getPremiumHint() != null) {
                                an3Var.I0.getPremiumHint().layout(i7, oq1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, an3Var.I0.getPremiumHint().getMeasuredHeight() + oq1.h(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == an3Var.b0) {
                                i10 += nm.M(2.0f);
                            }
                        } else if (childAt == an3Var.G0) {
                            i10 = -nm.M(an3Var.a);
                        } else if (childAt instanceof eb3) {
                            aVar3 = ((e) an3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof zm3) {
                            i10 = i11;
                        } else if (childAt == an3Var.O1 || childAt == an3Var.P1 || childAt == an3Var.D0) {
                            aVar2 = ((e) an3Var).actionBar;
                            i10 = nm.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (rl3Var2 != null && rl3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != an3Var.b0) {
                    }
                    aVar = ((e) an3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != an3Var.b0) {
                        i10 += nm.M(48.0f);
                    }
                    if (an3Var.O) {
                        i10 = nm.M(81.0f) + i10;
                    }
                    rl3Var = an3Var.I0;
                    if (childAt == rl3Var) {
                        an3Var.I0.getPremiumHint().layout(i7, oq1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, an3Var.I0.getPremiumHint().getMeasuredHeight() + oq1.h(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == an3Var.b0) {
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
                if (childAt != an3Var.b0) {
                }
                aVar = ((e) an3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != an3Var.b0) {
                }
                if (an3Var.O) {
                }
                rl3Var = an3Var.I0;
                if (childAt == rl3Var) {
                }
                if (childAt == an3Var.b0) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            tm3Var = this;
        }
        im3 im3Var = an3Var.G0;
        if (im3Var != null) {
            im3Var.setKeyboardHeight(J);
        }
        K();
        an3Var.C5();
        an3Var.w5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        an3 an3Var = this.i0;
        byte b = an3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        r7 r7Var = an3Var.q0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) an3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? nm.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) an3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) an3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof eb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = nm.M(10.0f);
                        int M2 = nm.M(2.0f) + size3;
                        aVar4 = ((e) an3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof zm3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = nm.M(2.0f) + size2;
                        if (an3Var.K3.c()) {
                            if (an3Var.x) {
                                M3 = nm.M(50.0f) + M3;
                            }
                            if (an3Var.O) {
                                M3 = nm.M(81.0f) + M3;
                            }
                            M3 = nm.M(48.0f) + M3;
                        }
                        int i4 = M3 + an3Var.T;
                        if (an3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = an3Var.i4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        im3 im3Var = an3Var.G0;
                        if (childAt == im3Var) {
                            im3Var.setTranslationY(an3Var.M0);
                            an3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(nm.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            an3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = nm.Q;
                            aVar3 = ((e) an3Var).actionBar;
                            rect.set(0, (nm.M(b) + aVar3.getMeasuredHeight()) - nm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            kl3 kl3Var = an3Var.G1;
                            if (kl3Var == null || !kl3Var.a1(childAt)) {
                                if (childAt == an3Var.K3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = an3Var.i4 ? (int) (size4 * 0.05f) : 0;
                                    an3Var.K3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!nm.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (nm.S1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(320.0f), getPaddingTop() + (size2 - nm.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - nm.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new sm3(this, (byte) 1));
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
        lr5 lr5Var;
        om3 om3Var;
        lr5 lr5Var2;
        lr5 lr5Var3;
        lr5 lr5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        ub2 ub2Var;
        an3 an3Var = this.i0;
        lr5Var = ((e) an3Var).parentLayout;
        Object[] objArr = 0;
        if (lr5Var != null && (om3Var = an3Var.D0) != null && !om3Var.n && !an3Var.o2 && !an3Var.K3.c()) {
            lr5Var2 = ((e) an3Var).parentLayout;
            if (!((ActionBarLayout) lr5Var2).i()) {
                lr5Var3 = ((e) an3Var).parentLayout;
                if (!((ActionBarLayout) lr5Var3).w()) {
                    lr5Var4 = ((e) an3Var).parentLayout;
                    if (!((ActionBarLayout) lr5Var4).n && (motionEvent == null || an3Var.r3 || (motionEvent.getY() > T() + U() && ((ub2Var = an3Var.D1) == null || ub2Var.getVisibility() != 0 || motionEvent.getY() < an3Var.D1.getY())))) {
                        if (an3Var.W0 != 3) {
                            i = ((e) an3Var).currentAccount;
                            if (apa.m(i) != 5) {
                                i2 = ((e) an3Var).currentAccount;
                                if (apa.m(i2) == 2) {
                                    zm3 zm3Var = an3Var.i0[0];
                                    if (zm3Var != null) {
                                        int i3 = zm3Var.d.h;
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
                        if (motionEvent != null && motionEvent.getAction() == 0 && Q()) {
                            an3Var.r3 = true;
                            this.b0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.c0 = x;
                            boolean z2 = an3Var.n3;
                            zm3[] zm3VarArr = an3Var.i0;
                            float f3 = x;
                            if (z2) {
                                float translationX = an3Var.i0[0].getTranslationX() + zm3VarArr[0].getMeasuredWidth();
                                zm3[] zm3VarArr2 = an3Var.i0;
                                if (f3 < translationX) {
                                    an3Var.o3 = zm3VarArr2[0].getTranslationX();
                                } else {
                                    zm3 zm3Var2 = zm3VarArr2[0];
                                    zm3 zm3Var3 = zm3VarArr2[1];
                                    zm3VarArr2[0] = zm3Var3;
                                    zm3VarArr2[1] = zm3Var2;
                                    an3Var.n3 = false;
                                    an3Var.o3 = zm3Var3.getTranslationX();
                                    an3Var.D0.j(1.0f, an3Var.i0[0].h);
                                    an3Var.D0.j(an3Var.o3 / r10[0].getMeasuredWidth(), an3Var.i0[1].h);
                                    an3Var.v5(true);
                                    an3Var.i0[0].d.getClass();
                                    an3Var.i0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = an3Var.i0[1].getTranslationX() + zm3VarArr[1].getMeasuredWidth();
                                zm3[] zm3VarArr3 = an3Var.i0;
                                if (f3 < translationX2) {
                                    zm3 zm3Var4 = zm3VarArr3[0];
                                    zm3 zm3Var5 = zm3VarArr3[1];
                                    zm3VarArr3[0] = zm3Var5;
                                    zm3VarArr3[1] = zm3Var4;
                                    an3Var.n3 = true;
                                    an3Var.o3 = zm3Var5.getTranslationX();
                                    an3Var.D0.j(1.0f, an3Var.i0[0].h);
                                    an3Var.D0.j((-an3Var.o3) / r10[0].getMeasuredWidth(), an3Var.i0[1].h);
                                    an3Var.v5(true);
                                    an3Var.i0[0].d.getClass();
                                    an3Var.i0[1].d.getClass();
                                } else {
                                    an3Var.o3 = zm3VarArr3[0].getTranslationX();
                                }
                            }
                            an3Var.l3.removeAllListeners();
                            an3Var.l3.cancel();
                            an3Var.m3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            an3Var.o3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !an3Var.r3 && !an3Var.s3 && an3Var.D0.getVisibility() == 0) {
                            this.b0 = motionEvent.getPointerId(0);
                            an3Var.s3 = true;
                            this.c0 = (int) motionEvent.getX();
                            this.d0 = (int) motionEvent.getY();
                            this.e0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b0) {
                            int x2 = (int) ((motionEvent.getX() - this.c0) + an3Var.o3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.d0);
                            if (an3Var.r3 && (!an3Var.n3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    an3Var.s3 = true;
                                    an3Var.r3 = false;
                                    an3Var.i0[0].setTranslationX(0.0f);
                                    an3Var.i0[1].setTranslationX(an3Var.n3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    an3Var.D0.j(0.0f, an3Var.i0[1].h);
                                }
                            }
                            if (an3Var.s3 && !an3Var.r3) {
                                float d1 = nm.d1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.c0);
                                if (Math.abs(x3) >= d1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (an3Var.r3) {
                                an3Var.i0[0].setTranslationX(x2);
                                boolean z3 = an3Var.n3;
                                zm3[] zm3VarArr4 = an3Var.i0;
                                if (z3) {
                                    zm3VarArr4[1].setTranslationX(zm3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    zm3VarArr4[1].setTranslationX(x2 - zm3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / an3Var.i0[0].getMeasuredWidth();
                                zm3 zm3Var6 = an3Var.i0[1];
                                if (zm3Var6.I && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    an3Var.D0.n(an3Var.i0[1].h);
                                    nm.i3(new sm3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                an3Var.D0.j(abs2, zm3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.b0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.e0.computeCurrentVelocity(1000, an3Var.q3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.e0.getXVelocity();
                                f2 = this.e0.getYVelocity();
                                if (!an3Var.r3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (an3Var.r3) {
                                float x4 = an3Var.i0[0].getX();
                                an3Var.l3 = new AnimatorSet();
                                if (an3Var.i0[1].I) {
                                    an3Var.p3 = true;
                                    z = true;
                                } else if (an3Var.o3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = an3Var.n3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        an3Var.p3 = z;
                                    } else {
                                        zm3[] zm3VarArr5 = an3Var.i0;
                                        if (z4) {
                                            z = zm3VarArr5[1].getX() > ((float) (an3Var.i0[0].getMeasuredWidth() >> 1));
                                            an3Var.p3 = z;
                                        } else {
                                            z = zm3VarArr5[0].getX() < ((float) (an3Var.i0[0].getMeasuredWidth() >> 1));
                                            an3Var.p3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) an3Var.i0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    an3Var.p3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = an3Var.n3;
                                    AnimatorSet animatorSet = an3Var.l3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(an3Var.i0[0], (Property<zm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(an3Var.i0[1], (Property<zm3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(an3Var.i0[0], (Property<zm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(an3Var.i0[1], (Property<zm3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = an3Var.i0[0].getMeasuredWidth() - Math.abs(x4);
                                    an3Var.N5(an3Var.i0[1].h, true);
                                    boolean z6 = an3Var.n3;
                                    AnimatorSet animatorSet2 = an3Var.l3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(an3Var.i0[0], (Property<zm3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(an3Var.i0[1], (Property<zm3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(an3Var.i0[0], (Property<zm3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(an3Var.i0[1], (Property<zm3, Float>) property, 0.0f));
                                    }
                                }
                                an3Var.l3.setInterpolator(an3.K4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (nm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                an3Var.l3.setDuration(Math.max(ex7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                an3Var.l3.addListener(new dh2((Object) this, (byte) 13));
                                an3Var.l3.start();
                                an3Var.m3 = true;
                                an3Var.r3 = false;
                            } else {
                                an3Var.s3 = false;
                                aVar = ((e) an3Var).actionBar;
                                aVar.setEnabled(true);
                                an3Var.D0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.e0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.e0 = null;
                            }
                        }
                        return an3Var.r3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        an3 an3Var = this.i0;
        if (an3Var.s3 && !an3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
