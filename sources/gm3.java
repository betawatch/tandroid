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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gm3 extends jwa {
    public final Paint U;
    public int V;
    public int W;
    public int a0;
    public VelocityTracker b0;
    public final Rect c0;
    public boolean d0;
    public final nl2 e0;
    public final /* synthetic */ nm3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm3(nm3 nm3Var, Context context) {
        super(context, null);
        this.f0 = nm3Var;
        this.U = new Paint(1);
        this.c0 = new Rect();
        this.e0 = new nl2(new ui9(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        nm3 nm3Var = this.f0;
        if (!nm3Var.j3) {
            return false;
        }
        boolean z = nm3Var.m3;
        mm3[] mm3VarArr = nm3Var.f0;
        if (!z) {
            if (Math.abs(mm3VarArr[1].getTranslationX()) < 1.0f) {
                nm3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (nm3Var.k3 ? -1 : 1));
                nm3Var.f0[1].setTranslationX(0.0f);
                nm3Var.k5(true);
                animatorSet = nm3Var.i3;
                if (animatorSet != null) {
                }
                nm3Var.j3 = false;
            }
            return nm3Var.j3;
        }
        if (Math.abs(mm3VarArr[0].getTranslationX()) < 1.0f) {
            nm3Var.f0[0].setTranslationX(0.0f);
            nm3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (nm3Var.k3 ? 1 : -1));
            nm3Var.k5(true);
            animatorSet = nm3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                nm3Var.i3 = null;
            }
            nm3Var.j3 = false;
        }
        return nm3Var.j3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = ov7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = ov7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (vxb.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        rxb rxbVar;
        rxb rxbVar2;
        int i2;
        rxb rxbVar3;
        if (doa.f()) {
            nm3 nm3Var = this.f0;
            if (nm3Var.s4 != null) {
                i = ((e) nm3Var).currentAccount;
                rxbVar = ((e) nm3Var).resourceProvider;
                if (g4e.d(i, rxbVar)) {
                    rxbVar2 = ((e) nm3Var).resourceProvider;
                    if (rxbVar2 != null) {
                        rxbVar3 = ((e) nm3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    nm3Var.s4.J(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        nm3 nm3Var = this.f0;
        aVar = ((e) nm3Var).actionBar;
        float height = aVar.getHeight();
        fl3 fl3Var = nm3Var.H3;
        float f = (fl3Var == null || !fl3Var.c()) ? 0.0f : nm3Var.H3.e;
        if (nm3Var.L) {
            height = go4.z(1.0f, nm3Var.w3, (1.0f - f) * (1.0f - nm3Var.z1) * bm.M(81.0f), height);
        }
        return (int) go4.z(1.0f, f, (1.0f - nm3Var.z1) * (1.0f - nm3Var.w3) * bm.M(48.0f), height + nm3Var.U);
    }

    public final int U() {
        nm3 nm3Var = this.f0;
        float f = nm3Var.O;
        fl3 fl3Var = nm3Var.H3;
        return (int) go4.z(1.0f, nm3Var.z1, go4.y(1.0f, (fl3Var == null || !fl3Var.c()) ? 0.0f : nm3Var.H3.e, 1.0f - nm3Var.w3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        nm3 nm3Var = this.f0;
        bm3 bm3Var = nm3Var.A0;
        int i = bm3Var.l0.get(bm3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        nm3Var.p3 = false;
        nm3Var.o3 = true;
        this.W = (int) (motionEvent.getX() + nm3Var.l3);
        aVar = ((e) nm3Var).actionBar;
        aVar.setEnabled(false);
        nm3Var.A0.setEnabled(false);
        mm3 mm3Var = nm3Var.f0[1];
        mm3Var.h = i;
        mm3Var.setVisibility(0);
        nm3Var.k3 = z;
        nm3Var.k5(false);
        nm3Var.o5(true);
        mm3[] mm3VarArr = nm3Var.f0;
        if (z) {
            mm3VarArr[1].setTranslationX(mm3VarArr[0].getMeasuredWidth());
            return true;
        }
        mm3VarArr[1].setTranslationX(-mm3VarArr[0].getMeasuredWidth());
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
        j45 j45Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        am3 am3Var;
        a aVar;
        fl3 fl3Var;
        nm3 nm3Var = this.f0;
        Paint paint = nm3Var.h1;
        j45Var = ((e) nm3Var).glassEngine;
        j45Var.g();
        if (nm3Var.R && (((fl3Var = nm3Var.H3) == null || !fl3Var.c()) && nm3Var.w3 == 0.0f)) {
            nm3Var.R = false;
            int i = (nm3Var.y3() && nm3Var.f0[0].s == 0) ? 1 : 0;
            jm3 jm3Var = nm3Var.f0[0].a;
            boolean z3 = nm3Var.S;
            if (z3) {
                if (!nm3Var.d1) {
                    if (i == 0) {
                        nm3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        bh9 N = jm3Var.N(0, false);
                        if (N == null) {
                            nm3Var.S = false;
                        } else {
                            View view = N.a;
                            if (view.getBottom() <= jm3Var.getPaddingTop() - bm.M(81.0f)) {
                                nm3Var.S = false;
                            } else if (view.getTop() >= jm3Var.getPaddingTop()) {
                                nm3Var.S = false;
                            }
                        }
                        if (nm3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            bh9 N2 = jm3Var.N(i, false);
            if (N2 != null) {
                float paddingTop = jm3Var.getPaddingTop() - N2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -nm3Var.q3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    nm3Var.X4(f3);
                } else {
                    nm3Var.X4(0.0f);
                }
            } else {
                nm3Var.X4(-nm3Var.q3());
            }
        }
        int T = T();
        z = ((e) nm3Var).inPreviewMode;
        int U = z ? bm.m : U();
        int i2 = T + U;
        nm3Var.H3.setCurrentTop(i2);
        boolean z4 = nm3Var.u3;
        Paint paint2 = this.U;
        Rect rect = this.c0;
        if (z4) {
            float f5 = nm3Var.z1;
            if (f5 == 1.0f) {
                paint2.setColor(nm3Var.getThemedColor(vxb.X5));
            } else if (f5 == 0.0f && (am3Var = nm3Var.Y) != null) {
                am3Var.setTranslationY(nm3Var.u3() + nm3Var.O);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - bm.M(nm3Var.z1 * 2.0f));
            float f6 = nm3Var.z1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = nm3Var.z1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(nm3Var.getThemedColor(vxb.X5));
                if (!nm3Var.s3 && nm3Var.t3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - bm.M(nm3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                am3 am3Var2 = nm3Var.Y;
                if (am3Var2 != null) {
                    aVar = ((e) nm3Var).actionBar;
                    int height = aVar.getHeight();
                    am3Var2.setTranslationY(nm3Var.u3() + (i2 - (height + (nm3Var.A0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) nm3Var).inPreviewMode;
            if (!z2) {
                if (nm3Var.w3 > 0.0f) {
                    paint2.setColor(nm3Var.getThemedColor(vxb.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - bm.M(nm3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - bm.M(nm3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        nm3Var.z3 = 0.0f;
        nm3Var.y3 = 0.0f;
        float min = 0.0f - Math.min((bm.M(48.0f) + bm.M(nm3Var.L ? 81.0f : 0.0f)) + nm3Var.O, nm3Var.w3 * (bm.M(48.0f) + bm.M(nm3Var.L ? 81.0f : 0.0f)));
        nm3Var.z3 = min;
        nm3Var.y3 = min;
        fl3 fl3Var2 = nm3Var.H3;
        if (fl3Var2 == null || !fl3Var2.c()) {
            am3 am3Var3 = nm3Var.Y;
            if (am3Var3 != null) {
                am3Var3.setTranslationY(bm.U1(((nm3Var.O + nm3Var.z3) + nm3Var.U) - bm.M(4.0f), -bm.M((nm3Var.L ? 81 : 0) + 48), nm3Var.z1));
            }
            f = 1.0f;
        } else {
            float f8 = nm3Var.H3.e;
            float q3 = nm3Var.z3 - ((nm3Var.q3() + nm3Var.O) * f8);
            nm3Var.z3 = q3;
            nm3Var.y3 = q3;
            f = nm3Var.H0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            bm3 bm3Var = nm3Var.A0;
            if (bm3Var != null && bm3Var.getVisibility() == 0) {
                nm3Var.z3 -= (1.0f - nm3Var.r.e) * nm3Var.A0.getMeasuredHeight();
            }
            am3 am3Var4 = nm3Var.Y;
            if (am3Var4 != null) {
                am3Var4.setTranslationY(nm3Var.u3() + bm.U1(nm3Var.O + nm3Var.z3, -bm.M(nm3Var.L ? 81.0f : 0.0f), f8));
            }
            if (nm3Var.E) {
                float f9 = nm3Var.F ? 0.0f : nm3Var.O;
                f2 = -bm.U1(-f9, f9, nm3Var.H3.e);
            } else {
                f2 = 0.0f;
            }
            nm3Var.f0[0].setTranslationY(f2 - (((nm3Var.L ? bm.M(81.0f) + 0.0f : 0.0f) + bm.M(48.0f)) * nm3Var.H3.e));
        }
        nm3Var.p5();
        nm3Var.E5(f);
        super.dispatchDraw(canvas);
        nm3Var.l3(canvas, i2);
        wb wbVar = nm3Var.L0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            float alpha = nm3Var.L0.getAlpha();
            wb wbVar2 = nm3Var.L0;
            if (alpha == 1.0f) {
                wbVar2.draw(canvas);
            } else if (wbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(nm3Var.L0.getLeft(), nm3Var.L0.getTop(), nm3Var.L0.getRight(), nm3Var.L0.getBottom(), (int) (nm3Var.L0.getAlpha() * 255.0f), 31);
                canvas.translate(nm3Var.L0.getLeft(), nm3Var.L0.getTop());
                nm3Var.L0.draw(canvas);
                canvas.restore();
            }
        }
        if (!nm3Var.X && nm3Var.a3 == 0) {
            bm.P(canvas, this, nm3Var.getThemedColor(vxb.X5), nm3Var.m4, 1.0f);
        }
        nm3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.e0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        nm3 nm3Var = this.f0;
        if (view == nm3Var.L0) {
            return true;
        }
        mm3[] mm3VarArr = nm3Var.f0;
        if (view == mm3VarArr[0] || ((mm3VarArr.length > 1 && view == mm3VarArr[1]) || view == nm3Var.L1 || view == nm3Var.A0)) {
            canvas.save();
            if (view != nm3Var.L1 && view != nm3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = nm3Var.d4;
            if (f != 1.0f) {
                if (nm3Var.e4) {
                    canvas.translate((1.0f - nm3Var.d4) * bm.M(40.0f) * (-1), 0.0f);
                } else {
                    float z = a37.z(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - nm3Var.d4) * (-bm.M(4.0f)), 0.0f);
                    canvas.scale(z, z, 0.0f, (-getY()) + nm3Var.O + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) nm3Var).actionBar;
        if (view != aVar || nm3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (nm3Var.e4) {
            canvas.translate((1.0f - nm3Var.d4) * bm.M(40.0f) * (-1), 0.0f);
        } else {
            float z2 = a37.z(1.0f, nm3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - nm3Var.d4) * (-bm.M(4.0f)), 0.0f);
            aVar2 = ((e) nm3Var).actionBar;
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

    @Override // jwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        om omVar = this.f0.F3;
        if (omVar != null) {
            omVar.a();
        }
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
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
        nm3 nm3Var = this.f0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) nm3Var).actionBar;
            if (aVar.C()) {
                nm3Var.a1 = true;
            }
        }
        return R() || ((bm3Var = nm3Var.A0) != null && bm3Var.Q) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // jwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        nm3 nm3Var;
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
        gm3 gm3Var = this;
        int childCount = gm3Var.getChildCount();
        int J = gm3Var.J();
        int i11 = 0;
        gm3Var.setBottomClip(0);
        int measuredWidth = gm3Var.getMeasuredWidth();
        int measuredHeight = gm3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            nm3Var = gm3Var.f0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = gm3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & ov7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + gm3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != nm3Var.Y || childAt == nm3Var.a0 || childAt == (cl3Var2 = nm3Var.F0)) {
                            aVar = ((e) nm3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != nm3Var.Y && childAt != nm3Var.F0 && childAt != nm3Var.a0) {
                                i10 += bm.M(48.0f);
                            }
                            if (nm3Var.L && childAt == nm3Var.Y) {
                                i10 = bm.M(81.0f) + i10;
                            }
                            cl3Var = nm3Var.F0;
                            if (childAt == cl3Var && cl3Var.getPremiumHint() != null) {
                                nm3Var.F0.getPremiumHint().layout(i7, ds1.k(54.0f, i10, measuredHeight2), i7 + measuredWidth2, nm3Var.F0.getPremiumHint().getMeasuredHeight() + ds1.k(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == nm3Var.Y) {
                                i10 += bm.M(2.0f);
                            }
                        } else if (childAt == nm3Var.D0) {
                            i10 = -bm.M(nm3Var.a);
                        } else if (childAt instanceof yb3) {
                            aVar3 = ((e) nm3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof mm3) {
                            i10 = i11;
                        } else if (childAt == nm3Var.L1 || childAt == nm3Var.M1 || childAt == nm3Var.A0) {
                            aVar2 = ((e) nm3Var).actionBar;
                            i10 = bm.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (cl3Var2 != null && cl3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != nm3Var.Y) {
                    }
                    aVar = ((e) nm3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != nm3Var.Y) {
                        i10 += bm.M(48.0f);
                    }
                    if (nm3Var.L) {
                        i10 = bm.M(81.0f) + i10;
                    }
                    cl3Var = nm3Var.F0;
                    if (childAt == cl3Var) {
                        nm3Var.F0.getPremiumHint().layout(i7, ds1.k(54.0f, i10, measuredHeight2), i7 + measuredWidth2, nm3Var.F0.getPremiumHint().getMeasuredHeight() + ds1.k(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == nm3Var.Y) {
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
                if (childAt != nm3Var.Y) {
                }
                aVar = ((e) nm3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != nm3Var.Y) {
                }
                if (nm3Var.L) {
                }
                cl3Var = nm3Var.F0;
                if (childAt == cl3Var) {
                }
                if (childAt == nm3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            gm3Var = this;
        }
        ul3 ul3Var = nm3Var.D0;
        if (ul3Var != null) {
            ul3Var.setKeyboardHeight(J);
        }
        K();
        nm3Var.v5();
        nm3Var.p5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        nm3 nm3Var = this.f0;
        byte b = nm3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = nm3Var.n0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) nm3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? bm.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) nm3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) nm3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof yb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = bm.M(10.0f);
                        int M2 = bm.M(2.0f) + size3;
                        aVar4 = ((e) nm3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof mm3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = bm.M(2.0f) + size2;
                        if (nm3Var.H3.c()) {
                            if (nm3Var.x) {
                                M3 = bm.M(50.0f) + M3;
                            }
                            if (nm3Var.L) {
                                M3 = bm.M(81.0f) + M3;
                            }
                            M3 = bm.M(48.0f) + M3;
                        }
                        int i4 = M3 + nm3Var.Q;
                        if (nm3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = nm3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        ul3 ul3Var = nm3Var.D0;
                        if (childAt == ul3Var) {
                            ul3Var.setTranslationY(nm3Var.J0);
                            nm3Var.D0.s0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(bm.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            nm3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = bm.Q;
                            aVar3 = ((e) nm3Var).actionBar;
                            rect.set(0, (bm.M(b) + aVar3.getMeasuredHeight()) - bm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            vk3 vk3Var = nm3Var.D1;
                            if (vk3Var == null || !vk3Var.U0(childAt)) {
                                if (childAt == nm3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = nm3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    nm3Var.H3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!bm.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (bm.R1()) {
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
        dr5 dr5Var;
        bm3 bm3Var;
        dr5 dr5Var2;
        dr5 dr5Var3;
        dr5 dr5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        ac2 ac2Var;
        nm3 nm3Var = this.f0;
        dr5Var = ((e) nm3Var).parentLayout;
        Object[] objArr = 0;
        if (dr5Var != null && (bm3Var = nm3Var.A0) != null && !bm3Var.n && !nm3Var.l2 && !nm3Var.H3.c()) {
            dr5Var2 = ((e) nm3Var).parentLayout;
            if (!((ActionBarLayout) dr5Var2).h()) {
                dr5Var3 = ((e) nm3Var).parentLayout;
                if (!((ActionBarLayout) dr5Var3).v()) {
                    dr5Var4 = ((e) nm3Var).parentLayout;
                    if (!((ActionBarLayout) dr5Var4).n && (motionEvent == null || nm3Var.o3 || (motionEvent.getY() > T() + U() && ((ac2Var = nm3Var.A1) == null || ac2Var.getVisibility() != 0 || motionEvent.getY() < nm3Var.A1.getY())))) {
                        if (nm3Var.T0 != 3) {
                            i = ((e) nm3Var).currentAccount;
                            if (doa.m(i) != 5) {
                                i2 = ((e) nm3Var).currentAccount;
                                if (doa.m(i2) == 2) {
                                    mm3 mm3Var = nm3Var.f0[0];
                                    if (mm3Var != null) {
                                        int i3 = mm3Var.d.h;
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
                            nm3Var.o3 = true;
                            this.V = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.W = x;
                            boolean z2 = nm3Var.k3;
                            mm3[] mm3VarArr = nm3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = nm3Var.f0[0].getTranslationX() + mm3VarArr[0].getMeasuredWidth();
                                mm3[] mm3VarArr2 = nm3Var.f0;
                                if (f3 < translationX) {
                                    nm3Var.l3 = mm3VarArr2[0].getTranslationX();
                                } else {
                                    mm3 mm3Var2 = mm3VarArr2[0];
                                    mm3 mm3Var3 = mm3VarArr2[1];
                                    mm3VarArr2[0] = mm3Var3;
                                    mm3VarArr2[1] = mm3Var2;
                                    nm3Var.k3 = false;
                                    nm3Var.l3 = mm3Var3.getTranslationX();
                                    nm3Var.A0.j(1.0f, nm3Var.f0[0].h);
                                    nm3Var.A0.j(nm3Var.l3 / r10[0].getMeasuredWidth(), nm3Var.f0[1].h);
                                    nm3Var.o5(true);
                                    nm3Var.f0[0].d.getClass();
                                    nm3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = nm3Var.f0[1].getTranslationX() + mm3VarArr[1].getMeasuredWidth();
                                mm3[] mm3VarArr3 = nm3Var.f0;
                                if (f3 < translationX2) {
                                    mm3 mm3Var4 = mm3VarArr3[0];
                                    mm3 mm3Var5 = mm3VarArr3[1];
                                    mm3VarArr3[0] = mm3Var5;
                                    mm3VarArr3[1] = mm3Var4;
                                    nm3Var.k3 = true;
                                    nm3Var.l3 = mm3Var5.getTranslationX();
                                    nm3Var.A0.j(1.0f, nm3Var.f0[0].h);
                                    nm3Var.A0.j((-nm3Var.l3) / r10[0].getMeasuredWidth(), nm3Var.f0[1].h);
                                    nm3Var.o5(true);
                                    nm3Var.f0[0].d.getClass();
                                    nm3Var.f0[1].d.getClass();
                                } else {
                                    nm3Var.l3 = mm3VarArr3[0].getTranslationX();
                                }
                            }
                            nm3Var.i3.removeAllListeners();
                            nm3Var.i3.cancel();
                            nm3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            nm3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !nm3Var.o3 && !nm3Var.p3 && nm3Var.A0.getVisibility() == 0) {
                            this.V = motionEvent.getPointerId(0);
                            nm3Var.p3 = true;
                            this.W = (int) motionEvent.getX();
                            this.a0 = (int) motionEvent.getY();
                            this.b0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.V) {
                            int x2 = (int) ((motionEvent.getX() - this.W) + nm3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.a0);
                            if (nm3Var.o3 && (!nm3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    nm3Var.p3 = true;
                                    nm3Var.o3 = false;
                                    nm3Var.f0[0].setTranslationX(0.0f);
                                    nm3Var.f0[1].setTranslationX(nm3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    nm3Var.A0.j(0.0f, nm3Var.f0[1].h);
                                }
                            }
                            if (nm3Var.p3 && !nm3Var.o3) {
                                float c1 = bm.c1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.W);
                                if (Math.abs(x3) >= c1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (nm3Var.o3) {
                                nm3Var.f0[0].setTranslationX(x2);
                                boolean z3 = nm3Var.k3;
                                mm3[] mm3VarArr4 = nm3Var.f0;
                                if (z3) {
                                    mm3VarArr4[1].setTranslationX(mm3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    mm3VarArr4[1].setTranslationX(x2 - mm3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / nm3Var.f0[0].getMeasuredWidth();
                                mm3 mm3Var6 = nm3Var.f0[1];
                                if (mm3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    nm3Var.A0.n(nm3Var.f0[1].h);
                                    bm.g3(new fm3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                nm3Var.A0.j(abs2, mm3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.V && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.b0.computeCurrentVelocity(1000, nm3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.b0.getXVelocity();
                                f2 = this.b0.getYVelocity();
                                if (!nm3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (nm3Var.o3) {
                                float x4 = nm3Var.f0[0].getX();
                                nm3Var.i3 = new AnimatorSet();
                                if (nm3Var.f0[1].F) {
                                    nm3Var.m3 = true;
                                    z = true;
                                } else if (nm3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = nm3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        nm3Var.m3 = z;
                                    } else {
                                        mm3[] mm3VarArr5 = nm3Var.f0;
                                        if (z4) {
                                            z = mm3VarArr5[1].getX() > ((float) (nm3Var.f0[0].getMeasuredWidth() >> 1));
                                            nm3Var.m3 = z;
                                        } else {
                                            z = mm3VarArr5[0].getX() < ((float) (nm3Var.f0[0].getMeasuredWidth() >> 1));
                                            nm3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) nm3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    nm3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = nm3Var.k3;
                                    AnimatorSet animatorSet = nm3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(nm3Var.f0[0], (Property<mm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(nm3Var.f0[1], (Property<mm3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(nm3Var.f0[0], (Property<mm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(nm3Var.f0[1], (Property<mm3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = nm3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    nm3Var.G5(nm3Var.f0[1].h, true);
                                    boolean z6 = nm3Var.k3;
                                    AnimatorSet animatorSet2 = nm3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nm3Var.f0[0], (Property<mm3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(nm3Var.f0[1], (Property<mm3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nm3Var.f0[0], (Property<mm3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(nm3Var.f0[1], (Property<mm3, Float>) property, 0.0f));
                                    }
                                }
                                nm3Var.i3.setInterpolator(nm3.H4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                nm3Var.i3.setDuration(Math.max(ov7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                nm3Var.i3.addListener(new zi2(this, (byte) 11));
                                nm3Var.i3.start();
                                nm3Var.j3 = true;
                                nm3Var.o3 = false;
                            } else {
                                nm3Var.p3 = false;
                                aVar = ((e) nm3Var).actionBar;
                                aVar.setEnabled(true);
                                nm3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.b0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.b0 = null;
                            }
                        }
                        return nm3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        nm3 nm3Var = this.f0;
        if (nm3Var.p3 && !nm3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
