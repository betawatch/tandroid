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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rp3 extends c5b {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final kn2 h0;
    public final /* synthetic */ yp3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp3(yp3 yp3Var, Context context) {
        super(context, null);
        this.i0 = yp3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new kn2(new gk3(this, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        yp3 yp3Var = this.i0;
        if (!yp3Var.m3) {
            return false;
        }
        boolean z = yp3Var.p3;
        xp3[] xp3VarArr = yp3Var.i0;
        if (!z) {
            if (Math.abs(xp3VarArr[1].getTranslationX()) < 1.0f) {
                yp3Var.i0[0].setTranslationX(r0.getMeasuredWidth() * (yp3Var.n3 ? -1 : 1));
                yp3Var.i0[1].setTranslationX(0.0f);
                yp3Var.r5(true);
                animatorSet = yp3Var.l3;
                if (animatorSet != null) {
                }
                yp3Var.m3 = false;
            }
            return yp3Var.m3;
        }
        if (Math.abs(xp3VarArr[0].getTranslationX()) < 1.0f) {
            yp3Var.i0[0].setTranslationX(0.0f);
            yp3Var.i0[1].setTranslationX(r0[0].getMeasuredWidth() * (yp3Var.n3 ? 1 : -1));
            yp3Var.r5(true);
            animatorSet = yp3Var.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
                yp3Var.l3 = null;
            }
            yp3Var.m3 = false;
        }
        return yp3Var.m3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = q28.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = q28.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (fqd.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        bqd bqdVar;
        bqd bqdVar2;
        int i2;
        bqd bqdVar3;
        if (pwa.f()) {
            yp3 yp3Var = this.i0;
            if (yp3Var.v4 != null) {
                i = ((e) yp3Var).currentAccount;
                bqdVar = ((e) yp3Var).resourceProvider;
                if (d0g.d(i, bqdVar)) {
                    bqdVar2 = ((e) yp3Var).resourceProvider;
                    if (bqdVar2 != null) {
                        bqdVar3 = ((e) yp3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    yp3Var.v4.h(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        yp3 yp3Var = this.i0;
        aVar = ((e) yp3Var).actionBar;
        float height = aVar.getHeight();
        qo3 qo3Var = yp3Var.K3;
        float f = (qo3Var == null || !qo3Var.c()) ? 0.0f : yp3Var.K3.e;
        if (yp3Var.O) {
            height = jl4.z(1.0f, yp3Var.z3, (1.0f - f) * (1.0f - yp3Var.C1) * an.M(81.0f), height);
        }
        return (int) jl4.z(1.0f, f, (1.0f - yp3Var.C1) * (1.0f - yp3Var.z3) * an.M(48.0f), height + yp3Var.X);
    }

    public final int U() {
        yp3 yp3Var = this.i0;
        float f = yp3Var.R;
        qo3 qo3Var = yp3Var.K3;
        return (int) jl4.z(1.0f, yp3Var.C1, jl4.h(1.0f, (qo3Var == null || !qo3Var.c()) ? 0.0f : yp3Var.K3.e, 1.0f - yp3Var.z3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        yp3 yp3Var = this.i0;
        mp3 mp3Var = yp3Var.D0;
        int i = mp3Var.o0.get(mp3Var.O + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        yp3Var.s3 = false;
        yp3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + yp3Var.o3);
        aVar = ((e) yp3Var).actionBar;
        aVar.setEnabled(false);
        yp3Var.D0.setEnabled(false);
        xp3 xp3Var = yp3Var.i0[1];
        xp3Var.h = i;
        xp3Var.setVisibility(0);
        yp3Var.n3 = z;
        yp3Var.r5(false);
        yp3Var.v5(true);
        xp3[] xp3VarArr = yp3Var.i0;
        if (z) {
            xp3VarArr[1].setTranslationX(xp3VarArr[0].getMeasuredWidth());
            return true;
        }
        xp3VarArr[1].setTranslationX(-xp3VarArr[0].getMeasuredWidth());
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
        da5 da5Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        lp3 lp3Var;
        a aVar;
        qo3 qo3Var;
        yp3 yp3Var = this.i0;
        Paint paint = yp3Var.k1;
        da5Var = ((e) yp3Var).glassEngine;
        da5Var.g();
        if (yp3Var.U && (((qo3Var = yp3Var.K3) == null || !qo3Var.c()) && yp3Var.z3 == 0.0f)) {
            yp3Var.U = false;
            int i = (yp3Var.F3() && yp3Var.i0[0].s == 0) ? 1 : 0;
            up3 up3Var = yp3Var.i0[0].a;
            boolean z3 = yp3Var.V;
            if (z3) {
                if (!yp3Var.g1) {
                    if (i == 0) {
                        yp3Var.V = false;
                        z3 = false;
                    }
                    if (z3) {
                        qo9 O = up3Var.O(0, false);
                        if (O == null) {
                            yp3Var.V = false;
                        } else {
                            View view = O.a;
                            if (view.getBottom() <= up3Var.getPaddingTop() - an.M(81.0f)) {
                                yp3Var.V = false;
                            } else if (view.getTop() >= up3Var.getPaddingTop()) {
                                yp3Var.V = false;
                            }
                        }
                        if (yp3Var.V) {
                        }
                    }
                }
                i = 0;
            }
            qo9 O2 = up3Var.O(i, false);
            if (O2 != null) {
                float paddingTop = up3Var.getPaddingTop() - O2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -yp3Var.x3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    yp3Var.e5(f3);
                } else {
                    yp3Var.e5(0.0f);
                }
            } else {
                yp3Var.e5(-yp3Var.x3());
            }
        }
        int T = T();
        z = ((e) yp3Var).inPreviewMode;
        int U = z ? an.m : U();
        int i2 = T + U;
        yp3Var.K3.setCurrentTop(i2);
        boolean z4 = yp3Var.x3;
        Paint paint2 = this.a0;
        Rect rect = this.f0;
        if (z4) {
            float f5 = yp3Var.C1;
            if (f5 == 1.0f) {
                paint2.setColor(yp3Var.getThemedColor(fqd.X5));
            } else if (f5 == 0.0f && (lp3Var = yp3Var.b0) != null) {
                lp3Var.setTranslationY(yp3Var.B3() + yp3Var.R);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - an.M(yp3Var.C1 * 2.0f));
            float f6 = yp3Var.C1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = yp3Var.C1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(yp3Var.getThemedColor(fqd.X5));
                if (!yp3Var.v3 && yp3Var.w3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - an.M(yp3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                lp3 lp3Var2 = yp3Var.b0;
                if (lp3Var2 != null) {
                    aVar = ((e) yp3Var).actionBar;
                    int height = aVar.getHeight();
                    lp3Var2.setTranslationY(yp3Var.B3() + (i2 - (height + (yp3Var.D0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) yp3Var).inPreviewMode;
            if (!z2) {
                if (yp3Var.z3 > 0.0f) {
                    paint2.setColor(yp3Var.getThemedColor(fqd.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - an.M(yp3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - an.M(yp3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        yp3Var.C3 = 0.0f;
        yp3Var.B3 = 0.0f;
        float min = 0.0f - Math.min((an.M(48.0f) + an.M(yp3Var.O ? 81.0f : 0.0f)) + yp3Var.R, yp3Var.z3 * (an.M(48.0f) + an.M(yp3Var.O ? 81.0f : 0.0f)));
        yp3Var.C3 = min;
        yp3Var.B3 = min;
        qo3 qo3Var2 = yp3Var.K3;
        if (qo3Var2 == null || !qo3Var2.c()) {
            lp3 lp3Var3 = yp3Var.b0;
            if (lp3Var3 != null) {
                lp3Var3.setTranslationY(an.V1(((yp3Var.R + yp3Var.C3) + yp3Var.X) - an.M(4.0f), -an.M((yp3Var.O ? 81 : 0) + 48), yp3Var.C1));
            }
            f = 1.0f;
        } else {
            float f8 = yp3Var.K3.e;
            float x3 = yp3Var.C3 - ((yp3Var.x3() + yp3Var.R) * f8);
            yp3Var.C3 = x3;
            yp3Var.B3 = x3;
            f = yp3Var.K0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            mp3 mp3Var = yp3Var.D0;
            if (mp3Var != null && mp3Var.getVisibility() == 0) {
                yp3Var.C3 -= (1.0f - yp3Var.r.e) * yp3Var.D0.getMeasuredHeight();
            }
            lp3 lp3Var4 = yp3Var.b0;
            if (lp3Var4 != null) {
                lp3Var4.setTranslationY(yp3Var.B3() + an.V1(yp3Var.R + yp3Var.C3, -an.M(yp3Var.O ? 81.0f : 0.0f), f8));
            }
            if (yp3Var.H) {
                float f9 = yp3Var.I ? 0.0f : yp3Var.R;
                f2 = -an.V1(-f9, f9, yp3Var.K3.e);
            } else {
                f2 = 0.0f;
            }
            yp3Var.i0[0].setTranslationY(f2 - (((yp3Var.O ? an.M(81.0f) + 0.0f : 0.0f) + an.M(48.0f)) * yp3Var.K3.e));
        }
        yp3Var.w5();
        yp3Var.L5(f);
        super.dispatchDraw(canvas);
        yp3Var.s3(canvas, i2);
        wb wbVar = yp3Var.O0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            float alpha = yp3Var.O0.getAlpha();
            wb wbVar2 = yp3Var.O0;
            if (alpha == 1.0f) {
                wbVar2.draw(canvas);
            } else if (wbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(yp3Var.O0.getLeft(), yp3Var.O0.getTop(), yp3Var.O0.getRight(), yp3Var.O0.getBottom(), (int) (yp3Var.O0.getAlpha() * 255.0f), 31);
                canvas.translate(yp3Var.O0.getLeft(), yp3Var.O0.getTop());
                yp3Var.O0.draw(canvas);
                canvas.restore();
            }
        }
        if (!yp3Var.a0 && yp3Var.d3 == 0) {
            an.P(canvas, this, yp3Var.getThemedColor(fqd.X5), yp3Var.p4, 1.0f);
        }
        yp3Var.Z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.h0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        yp3 yp3Var = this.i0;
        if (view == yp3Var.O0) {
            return true;
        }
        xp3[] xp3VarArr = yp3Var.i0;
        if (view == xp3VarArr[0] || ((xp3VarArr.length > 1 && view == xp3VarArr[1]) || view == yp3Var.O1 || view == yp3Var.D0)) {
            canvas.save();
            if (view != yp3Var.O1 && view != yp3Var.D0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = yp3Var.g4;
            if (f != 1.0f) {
                if (yp3Var.h4) {
                    canvas.translate((1.0f - yp3Var.g4) * an.M(40.0f) * (-1), 0.0f);
                } else {
                    float d = dd9.d(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - yp3Var.g4) * (-an.M(4.0f)), 0.0f);
                    canvas.scale(d, d, 0.0f, (-getY()) + yp3Var.R + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) yp3Var).actionBar;
        if (view != aVar || yp3Var.g4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (yp3Var.h4) {
            canvas.translate((1.0f - yp3Var.g4) * an.M(40.0f) * (-1), 0.0f);
        } else {
            float d2 = dd9.d(1.0f, yp3Var.g4, 0.05f, 1.0f);
            canvas.translate((1.0f - yp3Var.g4) * (-an.M(4.0f)), 0.0f);
            aVar2 = ((e) yp3Var).actionBar;
            canvas.scale(d2, d2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? an.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nn nnVar = this.i0.I3;
        if (nnVar != null) {
            nnVar.a();
        }
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nn nnVar = this.i0.I3;
        if (nnVar != null) {
            nnVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        mp3 mp3Var;
        int actionMasked = motionEvent.getActionMasked();
        yp3 yp3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) yp3Var).actionBar;
            if (aVar.D()) {
                yp3Var.d1 = true;
            }
        }
        return R() || ((mp3Var = yp3Var.D0) != null && mp3Var.T) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yp3 yp3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        no3 no3Var;
        no3 no3Var2;
        a aVar2;
        a aVar3;
        rp3 rp3Var = this;
        int childCount = rp3Var.getChildCount();
        int J = rp3Var.J();
        int i11 = 0;
        rp3Var.setBottomClip(0);
        int measuredWidth = rp3Var.getMeasuredWidth();
        int measuredHeight = rp3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            yp3Var = rp3Var.i0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = rp3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & q28.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + rp3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != yp3Var.b0 || childAt == yp3Var.d0 || childAt == (no3Var2 = yp3Var.I0)) {
                            aVar = ((e) yp3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != yp3Var.b0 && childAt != yp3Var.I0 && childAt != yp3Var.d0) {
                                i10 += an.M(48.0f);
                            }
                            if (yp3Var.O && childAt == yp3Var.b0) {
                                i10 = an.M(81.0f) + i10;
                            }
                            no3Var = yp3Var.I0;
                            if (childAt == no3Var && no3Var.getPremiumHint() != null) {
                                yp3Var.I0.getPremiumHint().layout(i7, wr1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, yp3Var.I0.getPremiumHint().getMeasuredHeight() + wr1.h(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == yp3Var.b0) {
                                i10 += an.M(2.0f);
                            }
                        } else if (childAt == yp3Var.G0) {
                            i10 = -an.M(yp3Var.a);
                        } else if (childAt instanceof zd3) {
                            aVar3 = ((e) yp3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof xp3) {
                            i10 = i11;
                        } else if (childAt == yp3Var.O1 || childAt == yp3Var.P1 || childAt == yp3Var.D0) {
                            aVar2 = ((e) yp3Var).actionBar;
                            i10 = an.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (no3Var2 != null && no3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != yp3Var.b0) {
                    }
                    aVar = ((e) yp3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != yp3Var.b0) {
                        i10 += an.M(48.0f);
                    }
                    if (yp3Var.O) {
                        i10 = an.M(81.0f) + i10;
                    }
                    no3Var = yp3Var.I0;
                    if (childAt == no3Var) {
                        yp3Var.I0.getPremiumHint().layout(i7, wr1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, yp3Var.I0.getPremiumHint().getMeasuredHeight() + wr1.h(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == yp3Var.b0) {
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
                if (childAt != yp3Var.b0) {
                }
                aVar = ((e) yp3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != yp3Var.b0) {
                }
                if (yp3Var.O) {
                }
                no3Var = yp3Var.I0;
                if (childAt == no3Var) {
                }
                if (childAt == yp3Var.b0) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            rp3Var = this;
        }
        fp3 fp3Var = yp3Var.G0;
        if (fp3Var != null) {
            fp3Var.setKeyboardHeight(J);
        }
        K();
        yp3Var.C5();
        yp3Var.w5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        yp3 yp3Var = this.i0;
        byte b = yp3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = yp3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) yp3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? an.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) yp3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) yp3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof zd3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = an.M(10.0f);
                        int M2 = an.M(2.0f) + size3;
                        aVar4 = ((e) yp3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof xp3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = an.M(2.0f) + size2;
                        if (yp3Var.K3.c()) {
                            if (yp3Var.x) {
                                M3 = an.M(50.0f) + M3;
                            }
                            if (yp3Var.O) {
                                M3 = an.M(81.0f) + M3;
                            }
                            M3 = an.M(48.0f) + M3;
                        }
                        int i4 = M3 + yp3Var.T;
                        if (yp3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = yp3Var.i4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(an.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        fp3 fp3Var = yp3Var.G0;
                        if (childAt == fp3Var) {
                            fp3Var.setTranslationY(yp3Var.M0);
                            yp3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(an.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            yp3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = an.Q;
                            aVar3 = ((e) yp3Var).actionBar;
                            rect.set(0, (an.M(b) + aVar3.getMeasuredHeight()) - an.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            go3 go3Var = yp3Var.G1;
                            if (go3Var == null || !go3Var.a1(childAt)) {
                                if (childAt == yp3Var.K3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = yp3Var.i4 ? (int) (size4 * 0.05f) : 0;
                                    yp3Var.K3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(an.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!an.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (an.S1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(an.M(320.0f), getPaddingTop() + (size2 - an.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - an.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new qp3(this, (byte) 1));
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
        ww5 ww5Var;
        mp3 mp3Var;
        ww5 ww5Var2;
        ww5 ww5Var3;
        ww5 ww5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        vd2 vd2Var;
        yp3 yp3Var = this.i0;
        ww5Var = ((e) yp3Var).parentLayout;
        Object[] objArr = 0;
        if (ww5Var != null && (mp3Var = yp3Var.D0) != null && !mp3Var.n && !yp3Var.o2 && !yp3Var.K3.c()) {
            ww5Var2 = ((e) yp3Var).parentLayout;
            if (!((ActionBarLayout) ww5Var2).i()) {
                ww5Var3 = ((e) yp3Var).parentLayout;
                if (!((ActionBarLayout) ww5Var3).w()) {
                    ww5Var4 = ((e) yp3Var).parentLayout;
                    if (!((ActionBarLayout) ww5Var4).n && (motionEvent == null || yp3Var.r3 || (motionEvent.getY() > T() + U() && ((vd2Var = yp3Var.D1) == null || vd2Var.getVisibility() != 0 || motionEvent.getY() < yp3Var.D1.getY())))) {
                        if (yp3Var.W0 != 3) {
                            i = ((e) yp3Var).currentAccount;
                            if (pwa.m(i) != 5) {
                                i2 = ((e) yp3Var).currentAccount;
                                if (pwa.m(i2) == 2) {
                                    xp3 xp3Var = yp3Var.i0[0];
                                    if (xp3Var != null) {
                                        int i3 = xp3Var.d.h;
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
                            yp3Var.r3 = true;
                            this.b0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.c0 = x;
                            boolean z2 = yp3Var.n3;
                            xp3[] xp3VarArr = yp3Var.i0;
                            float f3 = x;
                            if (z2) {
                                float translationX = yp3Var.i0[0].getTranslationX() + xp3VarArr[0].getMeasuredWidth();
                                xp3[] xp3VarArr2 = yp3Var.i0;
                                if (f3 < translationX) {
                                    yp3Var.o3 = xp3VarArr2[0].getTranslationX();
                                } else {
                                    xp3 xp3Var2 = xp3VarArr2[0];
                                    xp3 xp3Var3 = xp3VarArr2[1];
                                    xp3VarArr2[0] = xp3Var3;
                                    xp3VarArr2[1] = xp3Var2;
                                    yp3Var.n3 = false;
                                    yp3Var.o3 = xp3Var3.getTranslationX();
                                    yp3Var.D0.j(1.0f, yp3Var.i0[0].h);
                                    yp3Var.D0.j(yp3Var.o3 / r10[0].getMeasuredWidth(), yp3Var.i0[1].h);
                                    yp3Var.v5(true);
                                    yp3Var.i0[0].d.getClass();
                                    yp3Var.i0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = yp3Var.i0[1].getTranslationX() + xp3VarArr[1].getMeasuredWidth();
                                xp3[] xp3VarArr3 = yp3Var.i0;
                                if (f3 < translationX2) {
                                    xp3 xp3Var4 = xp3VarArr3[0];
                                    xp3 xp3Var5 = xp3VarArr3[1];
                                    xp3VarArr3[0] = xp3Var5;
                                    xp3VarArr3[1] = xp3Var4;
                                    yp3Var.n3 = true;
                                    yp3Var.o3 = xp3Var5.getTranslationX();
                                    yp3Var.D0.j(1.0f, yp3Var.i0[0].h);
                                    yp3Var.D0.j((-yp3Var.o3) / r10[0].getMeasuredWidth(), yp3Var.i0[1].h);
                                    yp3Var.v5(true);
                                    yp3Var.i0[0].d.getClass();
                                    yp3Var.i0[1].d.getClass();
                                } else {
                                    yp3Var.o3 = xp3VarArr3[0].getTranslationX();
                                }
                            }
                            yp3Var.l3.removeAllListeners();
                            yp3Var.l3.cancel();
                            yp3Var.m3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            yp3Var.o3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !yp3Var.r3 && !yp3Var.s3 && yp3Var.D0.getVisibility() == 0) {
                            this.b0 = motionEvent.getPointerId(0);
                            yp3Var.s3 = true;
                            this.c0 = (int) motionEvent.getX();
                            this.d0 = (int) motionEvent.getY();
                            this.e0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b0) {
                            int x2 = (int) ((motionEvent.getX() - this.c0) + yp3Var.o3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.d0);
                            if (yp3Var.r3 && (!yp3Var.n3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    yp3Var.s3 = true;
                                    yp3Var.r3 = false;
                                    yp3Var.i0[0].setTranslationX(0.0f);
                                    yp3Var.i0[1].setTranslationX(yp3Var.n3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    yp3Var.D0.j(0.0f, yp3Var.i0[1].h);
                                }
                            }
                            if (yp3Var.s3 && !yp3Var.r3) {
                                float d1 = an.d1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.c0);
                                if (Math.abs(x3) >= d1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (yp3Var.r3) {
                                yp3Var.i0[0].setTranslationX(x2);
                                boolean z3 = yp3Var.n3;
                                xp3[] xp3VarArr4 = yp3Var.i0;
                                if (z3) {
                                    xp3VarArr4[1].setTranslationX(xp3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    xp3VarArr4[1].setTranslationX(x2 - xp3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / yp3Var.i0[0].getMeasuredWidth();
                                xp3 xp3Var6 = yp3Var.i0[1];
                                if (xp3Var6.I && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    yp3Var.D0.n(yp3Var.i0[1].h);
                                    an.i3(new qp3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                yp3Var.D0.j(abs2, xp3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.b0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.e0.computeCurrentVelocity(1000, yp3Var.q3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.e0.getXVelocity();
                                f2 = this.e0.getYVelocity();
                                if (!yp3Var.r3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (yp3Var.r3) {
                                float x4 = yp3Var.i0[0].getX();
                                yp3Var.l3 = new AnimatorSet();
                                if (yp3Var.i0[1].I) {
                                    yp3Var.p3 = true;
                                    z = true;
                                } else if (yp3Var.o3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = yp3Var.n3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        yp3Var.p3 = z;
                                    } else {
                                        xp3[] xp3VarArr5 = yp3Var.i0;
                                        if (z4) {
                                            z = xp3VarArr5[1].getX() > ((float) (yp3Var.i0[0].getMeasuredWidth() >> 1));
                                            yp3Var.p3 = z;
                                        } else {
                                            z = xp3VarArr5[0].getX() < ((float) (yp3Var.i0[0].getMeasuredWidth() >> 1));
                                            yp3Var.p3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) yp3Var.i0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    yp3Var.p3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = yp3Var.n3;
                                    AnimatorSet animatorSet = yp3Var.l3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(yp3Var.i0[0], (Property<xp3, Float>) property, 0.0f), ObjectAnimator.ofFloat(yp3Var.i0[1], (Property<xp3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(yp3Var.i0[0], (Property<xp3, Float>) property, 0.0f), ObjectAnimator.ofFloat(yp3Var.i0[1], (Property<xp3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = yp3Var.i0[0].getMeasuredWidth() - Math.abs(x4);
                                    yp3Var.N5(yp3Var.i0[1].h, true);
                                    boolean z6 = yp3Var.n3;
                                    AnimatorSet animatorSet2 = yp3Var.l3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(yp3Var.i0[0], (Property<xp3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(yp3Var.i0[1], (Property<xp3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(yp3Var.i0[0], (Property<xp3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(yp3Var.i0[1], (Property<xp3, Float>) property, 0.0f));
                                    }
                                }
                                yp3Var.l3.setInterpolator(yp3.K4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (an.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                yp3Var.l3.setDuration(Math.max(q28.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                yp3Var.l3.addListener(new pi2((Object) this, (byte) 14));
                                yp3Var.l3.start();
                                yp3Var.m3 = true;
                                yp3Var.r3 = false;
                            } else {
                                yp3Var.s3 = false;
                                aVar = ((e) yp3Var).actionBar;
                                aVar.setEnabled(true);
                                yp3Var.D0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.e0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.e0 = null;
                            }
                        }
                        return yp3Var.r3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        yp3 yp3Var = this.i0;
        if (yp3Var.s3 && !yp3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
