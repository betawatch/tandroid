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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hm3 extends oya {
    public final Paint U;
    public int V;
    public int W;
    public int a0;
    public VelocityTracker b0;
    public final Rect c0;
    public boolean d0;
    public final nl2 e0;
    public final /* synthetic */ om3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm3(om3 om3Var, Context context) {
        super(context, null);
        this.f0 = om3Var;
        this.U = new Paint(1);
        this.c0 = new Rect();
        this.e0 = new nl2(new gm3(this, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        om3 om3Var = this.f0;
        if (!om3Var.j3) {
            return false;
        }
        boolean z = om3Var.m3;
        nm3[] nm3VarArr = om3Var.f0;
        if (!z) {
            if (Math.abs(nm3VarArr[1].getTranslationX()) < 1.0f) {
                om3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (om3Var.k3 ? -1 : 1));
                om3Var.f0[1].setTranslationX(0.0f);
                om3Var.k5(true);
                animatorSet = om3Var.i3;
                if (animatorSet != null) {
                }
                om3Var.j3 = false;
            }
            return om3Var.j3;
        }
        if (Math.abs(nm3VarArr[0].getTranslationX()) < 1.0f) {
            om3Var.f0[0].setTranslationX(0.0f);
            om3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (om3Var.k3 ? 1 : -1));
            om3Var.k5(true);
            animatorSet = om3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                om3Var.i3 = null;
            }
            om3Var.j3 = false;
        }
        return om3Var.j3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = xw7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = xw7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (p0c.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        k0c k0cVar;
        k0c k0cVar2;
        int i2;
        k0c k0cVar3;
        if (hqa.f()) {
            om3 om3Var = this.f0;
            if (om3Var.s4 != null) {
                i = ((e) om3Var).currentAccount;
                k0cVar = ((e) om3Var).resourceProvider;
                if (v7e.d(i, k0cVar)) {
                    k0cVar2 = ((e) om3Var).resourceProvider;
                    if (k0cVar2 != null) {
                        k0cVar3 = ((e) om3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    om3Var.s4.f(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        om3 om3Var = this.f0;
        aVar = ((e) om3Var).actionBar;
        float height = aVar.getHeight();
        fl3 fl3Var = om3Var.H3;
        float f = (fl3Var == null || !fl3Var.c()) ? 0.0f : om3Var.H3.e;
        if (om3Var.L) {
            height = ho4.z(1.0f, om3Var.w3, (1.0f - f) * (1.0f - om3Var.z1) * bm.M(81.0f), height);
        }
        return (int) ho4.z(1.0f, f, (1.0f - om3Var.z1) * (1.0f - om3Var.w3) * bm.M(48.0f), height + om3Var.U);
    }

    public final int U() {
        om3 om3Var = this.f0;
        float f = om3Var.O;
        fl3 fl3Var = om3Var.H3;
        return (int) ho4.z(1.0f, om3Var.z1, ho4.f(1.0f, (fl3Var == null || !fl3Var.c()) ? 0.0f : om3Var.H3.e, 1.0f - om3Var.w3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        om3 om3Var = this.f0;
        bm3 bm3Var = om3Var.A0;
        int i = bm3Var.l0.get(bm3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        om3Var.p3 = false;
        om3Var.o3 = true;
        this.W = (int) (motionEvent.getX() + om3Var.l3);
        aVar = ((e) om3Var).actionBar;
        aVar.setEnabled(false);
        om3Var.A0.setEnabled(false);
        nm3 nm3Var = om3Var.f0[1];
        nm3Var.h = i;
        nm3Var.setVisibility(0);
        om3Var.k3 = z;
        om3Var.k5(false);
        om3Var.o5(true);
        nm3[] nm3VarArr = om3Var.f0;
        if (z) {
            nm3VarArr[1].setTranslationX(nm3VarArr[0].getMeasuredWidth());
            return true;
        }
        nm3VarArr[1].setTranslationX(-nm3VarArr[0].getMeasuredWidth());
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
        x45 x45Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        am3 am3Var;
        a aVar;
        fl3 fl3Var;
        om3 om3Var = this.f0;
        Paint paint = om3Var.h1;
        x45Var = ((e) om3Var).glassEngine;
        x45Var.g();
        if (om3Var.R && (((fl3Var = om3Var.H3) == null || !fl3Var.c()) && om3Var.w3 == 0.0f)) {
            om3Var.R = false;
            int i = (om3Var.y3() && om3Var.f0[0].s == 0) ? 1 : 0;
            km3 km3Var = om3Var.f0[0].a;
            boolean z3 = om3Var.S;
            if (z3) {
                if (!om3Var.d1) {
                    if (i == 0) {
                        om3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        cj9 O = km3Var.O(0, false);
                        if (O == null) {
                            om3Var.S = false;
                        } else {
                            View view = O.a;
                            if (view.getBottom() <= km3Var.getPaddingTop() - bm.M(81.0f)) {
                                om3Var.S = false;
                            } else if (view.getTop() >= km3Var.getPaddingTop()) {
                                om3Var.S = false;
                            }
                        }
                        if (om3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            cj9 O2 = km3Var.O(i, false);
            if (O2 != null) {
                float paddingTop = km3Var.getPaddingTop() - O2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -om3Var.q3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    om3Var.X4(f3);
                } else {
                    om3Var.X4(0.0f);
                }
            } else {
                om3Var.X4(-om3Var.q3());
            }
        }
        int T = T();
        z = ((e) om3Var).inPreviewMode;
        int U = z ? bm.m : U();
        int i2 = T + U;
        om3Var.H3.setCurrentTop(i2);
        boolean z4 = om3Var.u3;
        Paint paint2 = this.U;
        Rect rect = this.c0;
        if (z4) {
            float f5 = om3Var.z1;
            if (f5 == 1.0f) {
                paint2.setColor(om3Var.getThemedColor(p0c.X5));
            } else if (f5 == 0.0f && (am3Var = om3Var.Y) != null) {
                am3Var.setTranslationY(om3Var.u3() + om3Var.O);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - bm.M(om3Var.z1 * 2.0f));
            float f6 = om3Var.z1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = om3Var.z1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(om3Var.getThemedColor(p0c.X5));
                if (!om3Var.s3 && om3Var.t3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - bm.M(om3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                am3 am3Var2 = om3Var.Y;
                if (am3Var2 != null) {
                    aVar = ((e) om3Var).actionBar;
                    int height = aVar.getHeight();
                    am3Var2.setTranslationY(om3Var.u3() + (i2 - (height + (om3Var.A0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) om3Var).inPreviewMode;
            if (!z2) {
                if (om3Var.w3 > 0.0f) {
                    paint2.setColor(om3Var.getThemedColor(p0c.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - bm.M(om3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - bm.M(om3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        om3Var.z3 = 0.0f;
        om3Var.y3 = 0.0f;
        float min = 0.0f - Math.min((bm.M(48.0f) + bm.M(om3Var.L ? 81.0f : 0.0f)) + om3Var.O, om3Var.w3 * (bm.M(48.0f) + bm.M(om3Var.L ? 81.0f : 0.0f)));
        om3Var.z3 = min;
        om3Var.y3 = min;
        fl3 fl3Var2 = om3Var.H3;
        if (fl3Var2 == null || !fl3Var2.c()) {
            am3 am3Var3 = om3Var.Y;
            if (am3Var3 != null) {
                am3Var3.setTranslationY(bm.V1(((om3Var.O + om3Var.z3) + om3Var.U) - bm.M(4.0f), -bm.M((om3Var.L ? 81 : 0) + 48), om3Var.z1));
            }
            f = 1.0f;
        } else {
            float f8 = om3Var.H3.e;
            float q3 = om3Var.z3 - ((om3Var.q3() + om3Var.O) * f8);
            om3Var.z3 = q3;
            om3Var.y3 = q3;
            f = om3Var.H0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            bm3 bm3Var = om3Var.A0;
            if (bm3Var != null && bm3Var.getVisibility() == 0) {
                om3Var.z3 -= (1.0f - om3Var.r.e) * om3Var.A0.getMeasuredHeight();
            }
            am3 am3Var4 = om3Var.Y;
            if (am3Var4 != null) {
                am3Var4.setTranslationY(om3Var.u3() + bm.V1(om3Var.O + om3Var.z3, -bm.M(om3Var.L ? 81.0f : 0.0f), f8));
            }
            if (om3Var.E) {
                float f9 = om3Var.F ? 0.0f : om3Var.O;
                f2 = -bm.V1(-f9, f9, om3Var.H3.e);
            } else {
                f2 = 0.0f;
            }
            om3Var.f0[0].setTranslationY(f2 - (((om3Var.L ? bm.M(81.0f) + 0.0f : 0.0f) + bm.M(48.0f)) * om3Var.H3.e));
        }
        om3Var.p5();
        om3Var.E5(f);
        super.dispatchDraw(canvas);
        om3Var.l3(canvas, i2);
        wb wbVar = om3Var.L0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            float alpha = om3Var.L0.getAlpha();
            wb wbVar2 = om3Var.L0;
            if (alpha == 1.0f) {
                wbVar2.draw(canvas);
            } else if (wbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(om3Var.L0.getLeft(), om3Var.L0.getTop(), om3Var.L0.getRight(), om3Var.L0.getBottom(), (int) (om3Var.L0.getAlpha() * 255.0f), 31);
                canvas.translate(om3Var.L0.getLeft(), om3Var.L0.getTop());
                om3Var.L0.draw(canvas);
                canvas.restore();
            }
        }
        if (!om3Var.X && om3Var.a3 == 0) {
            bm.P(canvas, this, om3Var.getThemedColor(p0c.X5), om3Var.m4, 1.0f);
        }
        om3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.e0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        om3 om3Var = this.f0;
        if (view == om3Var.L0) {
            return true;
        }
        nm3[] nm3VarArr = om3Var.f0;
        if (view == nm3VarArr[0] || ((nm3VarArr.length > 1 && view == nm3VarArr[1]) || view == om3Var.L1 || view == om3Var.A0)) {
            canvas.save();
            if (view != om3Var.L1 && view != om3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = om3Var.d4;
            if (f != 1.0f) {
                if (om3Var.e4) {
                    canvas.translate((1.0f - om3Var.d4) * bm.M(40.0f) * (-1), 0.0f);
                } else {
                    float z = j47.z(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - om3Var.d4) * (-bm.M(4.0f)), 0.0f);
                    canvas.scale(z, z, 0.0f, (-getY()) + om3Var.O + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) om3Var).actionBar;
        if (view != aVar || om3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (om3Var.e4) {
            canvas.translate((1.0f - om3Var.d4) * bm.M(40.0f) * (-1), 0.0f);
        } else {
            float z2 = j47.z(1.0f, om3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - om3Var.d4) * (-bm.M(4.0f)), 0.0f);
            aVar2 = ((e) om3Var).actionBar;
            canvas.scale(z2, z2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? bm.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        om omVar = this.f0.F3;
        if (omVar != null) {
            omVar.a();
        }
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        om omVar = this.f0.F3;
        if (omVar != null) {
            omVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        bm3 bm3Var;
        int actionMasked = motionEvent.getActionMasked();
        om3 om3Var = this.f0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) om3Var).actionBar;
            if (aVar.C()) {
                om3Var.a1 = true;
            }
        }
        return R() || ((bm3Var = om3Var.A0) != null && bm3Var.Q) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        om3 om3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        cl3 cl3Var;
        cl3 cl3Var2;
        a aVar2;
        a aVar3;
        hm3 hm3Var = this;
        int childCount = hm3Var.getChildCount();
        int J = hm3Var.J();
        int i11 = 0;
        hm3Var.setBottomClip(0);
        int measuredWidth = hm3Var.getMeasuredWidth();
        int measuredHeight = hm3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            om3Var = hm3Var.f0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = hm3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & xw7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + hm3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != om3Var.Y || childAt == om3Var.a0 || childAt == (cl3Var2 = om3Var.F0)) {
                            aVar = ((e) om3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != om3Var.Y && childAt != om3Var.F0 && childAt != om3Var.a0) {
                                i10 += bm.M(48.0f);
                            }
                            if (om3Var.L && childAt == om3Var.Y) {
                                i10 = bm.M(81.0f) + i10;
                            }
                            cl3Var = om3Var.F0;
                            if (childAt == cl3Var && cl3Var.getPremiumHint() != null) {
                                om3Var.F0.getPremiumHint().layout(i7, xr1.k(54.0f, i10, measuredHeight2), i7 + measuredWidth2, om3Var.F0.getPremiumHint().getMeasuredHeight() + xr1.k(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == om3Var.Y) {
                                i10 += bm.M(2.0f);
                            }
                        } else if (childAt == om3Var.D0) {
                            i10 = -bm.M(om3Var.a);
                        } else if (childAt instanceof tb3) {
                            aVar3 = ((e) om3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof nm3) {
                            i10 = i11;
                        } else if (childAt == om3Var.L1 || childAt == om3Var.M1 || childAt == om3Var.A0) {
                            aVar2 = ((e) om3Var).actionBar;
                            i10 = bm.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (cl3Var2 != null && cl3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != om3Var.Y) {
                    }
                    aVar = ((e) om3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != om3Var.Y) {
                        i10 += bm.M(48.0f);
                    }
                    if (om3Var.L) {
                        i10 = bm.M(81.0f) + i10;
                    }
                    cl3Var = om3Var.F0;
                    if (childAt == cl3Var) {
                        om3Var.F0.getPremiumHint().layout(i7, xr1.k(54.0f, i10, measuredHeight2), i7 + measuredWidth2, om3Var.F0.getPremiumHint().getMeasuredHeight() + xr1.k(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == om3Var.Y) {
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
                if (childAt != om3Var.Y) {
                }
                aVar = ((e) om3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != om3Var.Y) {
                }
                if (om3Var.L) {
                }
                cl3Var = om3Var.F0;
                if (childAt == cl3Var) {
                }
                if (childAt == om3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            hm3Var = this;
        }
        ul3 ul3Var = om3Var.D0;
        if (ul3Var != null) {
            ul3Var.setKeyboardHeight(J);
        }
        K();
        om3Var.v5();
        om3Var.p5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        om3 om3Var = this.f0;
        byte b = om3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = om3Var.n0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) om3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? bm.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) om3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) om3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof tb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = bm.M(10.0f);
                        int M2 = bm.M(2.0f) + size3;
                        aVar4 = ((e) om3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof nm3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = bm.M(2.0f) + size2;
                        if (om3Var.H3.c()) {
                            if (om3Var.x) {
                                M3 = bm.M(50.0f) + M3;
                            }
                            if (om3Var.L) {
                                M3 = bm.M(81.0f) + M3;
                            }
                            M3 = bm.M(48.0f) + M3;
                        }
                        int i4 = M3 + om3Var.Q;
                        if (om3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = om3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        ul3 ul3Var = om3Var.D0;
                        if (childAt == ul3Var) {
                            ul3Var.setTranslationY(om3Var.J0);
                            om3Var.D0.s0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(bm.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            om3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = bm.Q;
                            aVar3 = ((e) om3Var).actionBar;
                            rect.set(0, (bm.M(b) + aVar3.getMeasuredHeight()) - bm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            vk3 vk3Var = om3Var.D1;
                            if (vk3Var == null || !vk3Var.V0(childAt)) {
                                if (childAt == om3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = om3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    om3Var.H3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!bm.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (bm.S1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(320.0f), getPaddingTop() + (size2 - bm.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - bm.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.d0) {
            post(new fm3(this, (byte) 1));
            this.d0 = z;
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
        tr5 tr5Var;
        bm3 bm3Var;
        tr5 tr5Var2;
        tr5 tr5Var3;
        tr5 tr5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        zb2 zb2Var;
        om3 om3Var = this.f0;
        tr5Var = ((e) om3Var).parentLayout;
        Object[] objArr = 0;
        if (tr5Var != null && (bm3Var = om3Var.A0) != null && !bm3Var.n && !om3Var.l2 && !om3Var.H3.c()) {
            tr5Var2 = ((e) om3Var).parentLayout;
            if (!((ActionBarLayout) tr5Var2).h()) {
                tr5Var3 = ((e) om3Var).parentLayout;
                if (!((ActionBarLayout) tr5Var3).v()) {
                    tr5Var4 = ((e) om3Var).parentLayout;
                    if (!((ActionBarLayout) tr5Var4).n && (motionEvent == null || om3Var.o3 || (motionEvent.getY() > T() + U() && ((zb2Var = om3Var.A1) == null || zb2Var.getVisibility() != 0 || motionEvent.getY() < om3Var.A1.getY())))) {
                        if (om3Var.T0 != 3) {
                            i = ((e) om3Var).currentAccount;
                            if (hqa.m(i) != 5) {
                                i2 = ((e) om3Var).currentAccount;
                                if (hqa.m(i2) == 2) {
                                    nm3 nm3Var = om3Var.f0[0];
                                    if (nm3Var != null) {
                                        int i3 = nm3Var.d.h;
                                        if (i3 != 7) {
                                        }
                                    }
                                }
                            }
                        }
                        if (motionEvent != null) {
                            VelocityTracker velocityTracker = this.b0;
                            if (velocityTracker == null) {
                                velocityTracker = VelocityTracker.obtain();
                                this.b0 = velocityTracker;
                            }
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && R()) {
                            om3Var.o3 = true;
                            this.V = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.W = x;
                            boolean z2 = om3Var.k3;
                            nm3[] nm3VarArr = om3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = om3Var.f0[0].getTranslationX() + nm3VarArr[0].getMeasuredWidth();
                                nm3[] nm3VarArr2 = om3Var.f0;
                                if (f3 < translationX) {
                                    om3Var.l3 = nm3VarArr2[0].getTranslationX();
                                } else {
                                    nm3 nm3Var2 = nm3VarArr2[0];
                                    nm3 nm3Var3 = nm3VarArr2[1];
                                    nm3VarArr2[0] = nm3Var3;
                                    nm3VarArr2[1] = nm3Var2;
                                    om3Var.k3 = false;
                                    om3Var.l3 = nm3Var3.getTranslationX();
                                    om3Var.A0.j(1.0f, om3Var.f0[0].h);
                                    om3Var.A0.j(om3Var.l3 / r10[0].getMeasuredWidth(), om3Var.f0[1].h);
                                    om3Var.o5(true);
                                    om3Var.f0[0].d.getClass();
                                    om3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = om3Var.f0[1].getTranslationX() + nm3VarArr[1].getMeasuredWidth();
                                nm3[] nm3VarArr3 = om3Var.f0;
                                if (f3 < translationX2) {
                                    nm3 nm3Var4 = nm3VarArr3[0];
                                    nm3 nm3Var5 = nm3VarArr3[1];
                                    nm3VarArr3[0] = nm3Var5;
                                    nm3VarArr3[1] = nm3Var4;
                                    om3Var.k3 = true;
                                    om3Var.l3 = nm3Var5.getTranslationX();
                                    om3Var.A0.j(1.0f, om3Var.f0[0].h);
                                    om3Var.A0.j((-om3Var.l3) / r10[0].getMeasuredWidth(), om3Var.f0[1].h);
                                    om3Var.o5(true);
                                    om3Var.f0[0].d.getClass();
                                    om3Var.f0[1].d.getClass();
                                } else {
                                    om3Var.l3 = nm3VarArr3[0].getTranslationX();
                                }
                            }
                            om3Var.i3.removeAllListeners();
                            om3Var.i3.cancel();
                            om3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            om3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !om3Var.o3 && !om3Var.p3 && om3Var.A0.getVisibility() == 0) {
                            this.V = motionEvent.getPointerId(0);
                            om3Var.p3 = true;
                            this.W = (int) motionEvent.getX();
                            this.a0 = (int) motionEvent.getY();
                            this.b0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.V) {
                            int x2 = (int) ((motionEvent.getX() - this.W) + om3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.a0);
                            if (om3Var.o3 && (!om3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    om3Var.p3 = true;
                                    om3Var.o3 = false;
                                    om3Var.f0[0].setTranslationX(0.0f);
                                    om3Var.f0[1].setTranslationX(om3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    om3Var.A0.j(0.0f, om3Var.f0[1].h);
                                }
                            }
                            if (om3Var.p3 && !om3Var.o3) {
                                float d1 = bm.d1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.W);
                                if (Math.abs(x3) >= d1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (om3Var.o3) {
                                om3Var.f0[0].setTranslationX(x2);
                                boolean z3 = om3Var.k3;
                                nm3[] nm3VarArr4 = om3Var.f0;
                                if (z3) {
                                    nm3VarArr4[1].setTranslationX(nm3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    nm3VarArr4[1].setTranslationX(x2 - nm3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / om3Var.f0[0].getMeasuredWidth();
                                nm3 nm3Var6 = om3Var.f0[1];
                                if (nm3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    om3Var.A0.n(om3Var.f0[1].h);
                                    bm.h3(new fm3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                om3Var.A0.j(abs2, nm3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.V && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.b0.computeCurrentVelocity(1000, om3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.b0.getXVelocity();
                                f2 = this.b0.getYVelocity();
                                if (!om3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (om3Var.o3) {
                                float x4 = om3Var.f0[0].getX();
                                om3Var.i3 = new AnimatorSet();
                                if (om3Var.f0[1].F) {
                                    om3Var.m3 = true;
                                    z = true;
                                } else if (om3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = om3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        om3Var.m3 = z;
                                    } else {
                                        nm3[] nm3VarArr5 = om3Var.f0;
                                        if (z4) {
                                            z = nm3VarArr5[1].getX() > ((float) (om3Var.f0[0].getMeasuredWidth() >> 1));
                                            om3Var.m3 = z;
                                        } else {
                                            z = nm3VarArr5[0].getX() < ((float) (om3Var.f0[0].getMeasuredWidth() >> 1));
                                            om3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) om3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    om3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = om3Var.k3;
                                    AnimatorSet animatorSet = om3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(om3Var.f0[0], (Property<nm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(om3Var.f0[1], (Property<nm3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(om3Var.f0[0], (Property<nm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(om3Var.f0[1], (Property<nm3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = om3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    om3Var.G5(om3Var.f0[1].h, true);
                                    boolean z6 = om3Var.k3;
                                    AnimatorSet animatorSet2 = om3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(om3Var.f0[0], (Property<nm3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(om3Var.f0[1], (Property<nm3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(om3Var.f0[0], (Property<nm3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(om3Var.f0[1], (Property<nm3, Float>) property, 0.0f));
                                    }
                                }
                                om3Var.i3.setInterpolator(om3.H4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                om3Var.i3.setDuration(Math.max(xw7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                om3Var.i3.addListener(new zi2(this, (byte) 11));
                                om3Var.i3.start();
                                om3Var.j3 = true;
                                om3Var.o3 = false;
                            } else {
                                om3Var.p3 = false;
                                aVar = ((e) om3Var).actionBar;
                                aVar.setEnabled(true);
                                om3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.b0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.b0 = null;
                            }
                        }
                        return om3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        om3 om3Var = this.f0;
        if (om3Var.p3 && !om3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
