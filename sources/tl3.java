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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tl3 extends bva {
    public final Paint T;
    public int U;
    public int V;
    public int W;
    public VelocityTracker a0;
    public final Rect b0;
    public boolean c0;
    public final bl2 d0;
    public final /* synthetic */ am3 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl3(am3 am3Var, Context context) {
        super(context, null);
        this.e0 = am3Var;
        this.T = new Paint(1);
        this.b0 = new Rect();
        this.d0 = new bl2(new a55(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        am3 am3Var = this.e0;
        if (!am3Var.j3) {
            return false;
        }
        boolean z = am3Var.m3;
        zl3[] zl3VarArr = am3Var.f0;
        if (!z) {
            if (Math.abs(zl3VarArr[1].getTranslationX()) < 1.0f) {
                am3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (am3Var.k3 ? -1 : 1));
                am3Var.f0[1].setTranslationX(0.0f);
                am3Var.k5(true);
                animatorSet = am3Var.i3;
                if (animatorSet != null) {
                }
                am3Var.j3 = false;
            }
            return am3Var.j3;
        }
        if (Math.abs(zl3VarArr[0].getTranslationX()) < 1.0f) {
            am3Var.f0[0].setTranslationX(0.0f);
            am3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (am3Var.k3 ? 1 : -1));
            am3Var.k5(true);
            animatorSet = am3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                am3Var.i3 = null;
            }
            am3Var.j3 = false;
        }
        return am3Var.j3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.b() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = ru7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = ru7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (jwb.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        ewb ewbVar;
        ewb ewbVar2;
        int i2;
        ewb ewbVar3;
        if (uma.f()) {
            am3 am3Var = this.e0;
            if (am3Var.s4 != null) {
                i = ((e) am3Var).currentAccount;
                ewbVar = ((e) am3Var).resourceProvider;
                if (o2e.d(i, ewbVar)) {
                    ewbVar2 = ((e) am3Var).resourceProvider;
                    if (ewbVar2 != null) {
                        ewbVar3 = ((e) am3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    am3Var.s4.P(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        am3 am3Var = this.e0;
        aVar = ((e) am3Var).actionBar;
        float height = aVar.getHeight();
        sk3 sk3Var = am3Var.H3;
        float f = (sk3Var == null || !sk3Var.c()) ? 0.0f : am3Var.H3.e;
        if (am3Var.L) {
            height = ah4.A(1.0f, am3Var.w3, (1.0f - f) * (1.0f - am3Var.z1) * am.M(81.0f), height);
        }
        return (int) ah4.A(1.0f, f, (1.0f - am3Var.z1) * (1.0f - am3Var.w3) * am.M(48.0f), height + am3Var.U);
    }

    public final int U() {
        am3 am3Var = this.e0;
        float f = am3Var.O;
        sk3 sk3Var = am3Var.H3;
        return (int) ah4.A(1.0f, am3Var.z1, ah4.z(1.0f, (sk3Var == null || !sk3Var.c()) ? 0.0f : am3Var.H3.e, 1.0f - am3Var.w3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        am3 am3Var = this.e0;
        ol3 ol3Var = am3Var.A0;
        int i = ol3Var.l0.get(ol3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        am3Var.p3 = false;
        am3Var.o3 = true;
        this.V = (int) (motionEvent.getX() + am3Var.l3);
        aVar = ((e) am3Var).actionBar;
        aVar.setEnabled(false);
        am3Var.A0.setEnabled(false);
        zl3 zl3Var = am3Var.f0[1];
        zl3Var.h = i;
        zl3Var.setVisibility(0);
        am3Var.k3 = z;
        am3Var.k5(false);
        am3Var.o5(true);
        zl3[] zl3VarArr = am3Var.f0;
        if (z) {
            zl3VarArr[1].setTranslationX(zl3VarArr[0].getMeasuredWidth());
            return true;
        }
        zl3VarArr[1].setTranslationX(-zl3VarArr[0].getMeasuredWidth());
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
        y35 y35Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        nl3 nl3Var;
        a aVar;
        sk3 sk3Var;
        am3 am3Var = this.e0;
        Paint paint = am3Var.h1;
        y35Var = ((e) am3Var).glassEngine;
        y35Var.g();
        if (am3Var.R && (((sk3Var = am3Var.H3) == null || !sk3Var.c()) && am3Var.w3 == 0.0f)) {
            am3Var.R = false;
            int i = (am3Var.y3() && am3Var.f0[0].s == 0) ? 1 : 0;
            wl3 wl3Var = am3Var.f0[0].a;
            boolean z3 = am3Var.S;
            if (z3) {
                if (!am3Var.d1) {
                    if (i == 0) {
                        am3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        zf9 M = wl3Var.M(0, false);
                        if (M == null) {
                            am3Var.S = false;
                        } else {
                            View view = M.a;
                            if (view.getBottom() <= wl3Var.getPaddingTop() - am.M(81.0f)) {
                                am3Var.S = false;
                            } else if (view.getTop() >= wl3Var.getPaddingTop()) {
                                am3Var.S = false;
                            }
                        }
                        if (am3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            zf9 M2 = wl3Var.M(i, false);
            if (M2 != null) {
                float paddingTop = wl3Var.getPaddingTop() - M2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -am3Var.q3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    am3Var.X4(f3);
                } else {
                    am3Var.X4(0.0f);
                }
            } else {
                am3Var.X4(-am3Var.q3());
            }
        }
        int T = T();
        z = ((e) am3Var).inPreviewMode;
        int U = z ? am.m : U();
        int i2 = T + U;
        am3Var.H3.setCurrentTop(i2);
        boolean z4 = am3Var.u3;
        Paint paint2 = this.T;
        Rect rect = this.b0;
        if (z4) {
            float f5 = am3Var.z1;
            if (f5 == 1.0f) {
                paint2.setColor(am3Var.getThemedColor(jwb.d6));
            } else if (f5 == 0.0f && (nl3Var = am3Var.Y) != null) {
                nl3Var.setTranslationY(am3Var.u3() + am3Var.O);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - am.M(am3Var.z1 * 2.0f));
            float f6 = am3Var.z1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = am3Var.z1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(am3Var.getThemedColor(jwb.d6));
                if (!am3Var.s3 && am3Var.t3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - am.M(am3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                nl3 nl3Var2 = am3Var.Y;
                if (nl3Var2 != null) {
                    aVar = ((e) am3Var).actionBar;
                    int height = aVar.getHeight();
                    nl3Var2.setTranslationY(am3Var.u3() + (i2 - (height + (am3Var.A0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) am3Var).inPreviewMode;
            if (!z2) {
                if (am3Var.w3 > 0.0f) {
                    paint2.setColor(am3Var.getThemedColor(jwb.d6));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - am.M(am3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - am.M(am3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        am3Var.z3 = 0.0f;
        am3Var.y3 = 0.0f;
        float min = 0.0f - Math.min((am.M(48.0f) + am.M(am3Var.L ? 81.0f : 0.0f)) + am3Var.O, am3Var.w3 * (am.M(48.0f) + am.M(am3Var.L ? 81.0f : 0.0f)));
        am3Var.z3 = min;
        am3Var.y3 = min;
        sk3 sk3Var2 = am3Var.H3;
        if (sk3Var2 == null || !sk3Var2.c()) {
            nl3 nl3Var3 = am3Var.Y;
            if (nl3Var3 != null) {
                nl3Var3.setTranslationY(am.U1(((am3Var.O + am3Var.z3) + am3Var.U) - am.M(4.0f), -am.M((am3Var.L ? 81 : 0) + 48), am3Var.z1));
            }
            f = 1.0f;
        } else {
            float f8 = am3Var.H3.e;
            float q3 = am3Var.z3 - ((am3Var.q3() + am3Var.O) * f8);
            am3Var.z3 = q3;
            am3Var.y3 = q3;
            f = am3Var.H0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            ol3 ol3Var = am3Var.A0;
            if (ol3Var != null && ol3Var.getVisibility() == 0) {
                am3Var.z3 -= (1.0f - am3Var.r.e) * am3Var.A0.getMeasuredHeight();
            }
            nl3 nl3Var4 = am3Var.Y;
            if (nl3Var4 != null) {
                nl3Var4.setTranslationY(am3Var.u3() + am.U1(am3Var.O + am3Var.z3, -am.M(am3Var.L ? 81.0f : 0.0f), f8));
            }
            if (am3Var.E) {
                float f9 = am3Var.F ? 0.0f : am3Var.O;
                f2 = -am.U1(-f9, f9, am3Var.H3.e);
            } else {
                f2 = 0.0f;
            }
            am3Var.f0[0].setTranslationY(f2 - (((am3Var.L ? am.M(81.0f) + 0.0f : 0.0f) + am.M(48.0f)) * am3Var.H3.e));
        }
        am3Var.p5();
        am3Var.E5(f);
        super.dispatchDraw(canvas);
        am3Var.l3(canvas, i2);
        vb vbVar = am3Var.L0;
        if (vbVar != null && vbVar.getVisibility() == 0) {
            float alpha = am3Var.L0.getAlpha();
            vb vbVar2 = am3Var.L0;
            if (alpha == 1.0f) {
                vbVar2.draw(canvas);
            } else if (vbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(am3Var.L0.getLeft(), am3Var.L0.getTop(), am3Var.L0.getRight(), am3Var.L0.getBottom(), (int) (am3Var.L0.getAlpha() * 255.0f), 31);
                canvas.translate(am3Var.L0.getLeft(), am3Var.L0.getTop());
                am3Var.L0.draw(canvas);
                canvas.restore();
            }
        }
        if (!am3Var.X && am3Var.a3 == 0) {
            am.P(canvas, this, am3Var.getThemedColor(jwb.d6), am3Var.m4, 1.0f);
        }
        am3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.d0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        am3 am3Var = this.e0;
        if (view == am3Var.L0) {
            return true;
        }
        zl3[] zl3VarArr = am3Var.f0;
        if (view == zl3VarArr[0] || ((zl3VarArr.length > 1 && view == zl3VarArr[1]) || view == am3Var.L1 || view == am3Var.A0)) {
            canvas.save();
            if (view != am3Var.L1 && view != am3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = am3Var.d4;
            if (f != 1.0f) {
                if (am3Var.e4) {
                    canvas.translate((1.0f - am3Var.d4) * am.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = xz6.B(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - am3Var.d4) * (-am.M(4.0f)), 0.0f);
                    canvas.scale(B, B, 0.0f, (-getY()) + am3Var.O + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) am3Var).actionBar;
        if (view != aVar || am3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (am3Var.e4) {
            canvas.translate((1.0f - am3Var.d4) * am.M(40.0f) * (-1), 0.0f);
        } else {
            float B2 = xz6.B(1.0f, am3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - am3Var.d4) * (-am.M(4.0f)), 0.0f);
            aVar2 = ((e) am3Var).actionBar;
            canvas.scale(B2, B2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? am.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nm nmVar = this.e0.F3;
        if (nmVar != null) {
            nmVar.a();
        }
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm nmVar = this.e0.F3;
        if (nmVar != null) {
            nmVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ol3 ol3Var;
        int actionMasked = motionEvent.getActionMasked();
        am3 am3Var = this.e0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) am3Var).actionBar;
            if (aVar.C()) {
                am3Var.a1 = true;
            }
        }
        return R() || ((ol3Var = am3Var.A0) != null && ol3Var.Q) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        am3 am3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        pk3 pk3Var;
        pk3 pk3Var2;
        a aVar2;
        a aVar3;
        tl3 tl3Var = this;
        int childCount = tl3Var.getChildCount();
        int J = tl3Var.J();
        int i11 = 0;
        tl3Var.setBottomClip(0);
        int measuredWidth = tl3Var.getMeasuredWidth();
        int measuredHeight = tl3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            am3Var = tl3Var.e0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = tl3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & ru7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + tl3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != am3Var.Y || childAt == am3Var.a0 || childAt == (pk3Var2 = am3Var.F0)) {
                            aVar = ((e) am3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != am3Var.Y && childAt != am3Var.F0 && childAt != am3Var.a0) {
                                i10 += am.M(48.0f);
                            }
                            if (am3Var.L && childAt == am3Var.Y) {
                                i10 = am.M(81.0f) + i10;
                            }
                            pk3Var = am3Var.F0;
                            if (childAt == pk3Var && pk3Var.getPremiumHint() != null) {
                                am3Var.F0.getPremiumHint().layout(i7, j10.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, am3Var.F0.getPremiumHint().getMeasuredHeight() + j10.A(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == am3Var.Y) {
                                i10 += am.M(2.0f);
                            }
                        } else if (childAt == am3Var.D0) {
                            i10 = -am.M(am3Var.a);
                        } else if (childAt instanceof kb3) {
                            aVar3 = ((e) am3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof zl3) {
                            i10 = i11;
                        } else if (childAt == am3Var.L1 || childAt == am3Var.M1 || childAt == am3Var.A0) {
                            aVar2 = ((e) am3Var).actionBar;
                            i10 = am.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (pk3Var2 != null && pk3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != am3Var.Y) {
                    }
                    aVar = ((e) am3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != am3Var.Y) {
                        i10 += am.M(48.0f);
                    }
                    if (am3Var.L) {
                        i10 = am.M(81.0f) + i10;
                    }
                    pk3Var = am3Var.F0;
                    if (childAt == pk3Var) {
                        am3Var.F0.getPremiumHint().layout(i7, j10.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, am3Var.F0.getPremiumHint().getMeasuredHeight() + j10.A(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == am3Var.Y) {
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
                if (childAt != am3Var.Y) {
                }
                aVar = ((e) am3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != am3Var.Y) {
                }
                if (am3Var.L) {
                }
                pk3Var = am3Var.F0;
                if (childAt == pk3Var) {
                }
                if (childAt == am3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            tl3Var = this;
        }
        hl3 hl3Var = am3Var.D0;
        if (hl3Var != null) {
            hl3Var.setKeyboardHeight(J);
        }
        K();
        am3Var.v5();
        am3Var.p5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        am3 am3Var = this.e0;
        byte b = am3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = am3Var.n0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) am3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? am.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) am3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) am3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof kb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = am.M(10.0f);
                        int M2 = am.M(2.0f) + size3;
                        aVar4 = ((e) am3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof zl3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = am.M(2.0f) + size2;
                        if (am3Var.H3.c()) {
                            if (am3Var.x) {
                                M3 = am.M(50.0f) + M3;
                            }
                            if (am3Var.L) {
                                M3 = am.M(81.0f) + M3;
                            }
                            M3 = am.M(48.0f) + M3;
                        }
                        int i4 = M3 + am3Var.Q;
                        if (am3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = am3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(am.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        hl3 hl3Var = am3Var.D0;
                        if (childAt == hl3Var) {
                            hl3Var.setTranslationY(am3Var.J0);
                            am3Var.D0.s0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(am.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            am3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = am.Q;
                            aVar3 = ((e) am3Var).actionBar;
                            rect.set(0, (am.M(b) + aVar3.getMeasuredHeight()) - am.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ik3 ik3Var = am3Var.D1;
                            if (ik3Var == null || !ik3Var.U0(childAt)) {
                                if (childAt == am3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = am3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    am3Var.H3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(am.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!am.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (am.R1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(am.M(320.0f), getPaddingTop() + (size2 - am.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - am.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.c0) {
            post(new sl3(this, (byte) 1));
            this.c0 = z;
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
        iq5 iq5Var;
        ol3 ol3Var;
        iq5 iq5Var2;
        iq5 iq5Var3;
        iq5 iq5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        wb2 wb2Var;
        am3 am3Var = this.e0;
        iq5Var = ((e) am3Var).parentLayout;
        Object[] objArr = 0;
        if (iq5Var != null && (ol3Var = am3Var.A0) != null && !ol3Var.n && !am3Var.l2 && !am3Var.H3.c()) {
            iq5Var2 = ((e) am3Var).parentLayout;
            if (!((ActionBarLayout) iq5Var2).h()) {
                iq5Var3 = ((e) am3Var).parentLayout;
                if (!((ActionBarLayout) iq5Var3).v()) {
                    iq5Var4 = ((e) am3Var).parentLayout;
                    if (!((ActionBarLayout) iq5Var4).n && (motionEvent == null || am3Var.o3 || (motionEvent.getY() > T() + U() && ((wb2Var = am3Var.A1) == null || wb2Var.getVisibility() != 0 || motionEvent.getY() < am3Var.A1.getY())))) {
                        if (am3Var.T0 != 3) {
                            i = ((e) am3Var).currentAccount;
                            if (uma.m(i) != 5) {
                                i2 = ((e) am3Var).currentAccount;
                                if (uma.m(i2) == 2) {
                                    zl3 zl3Var = am3Var.f0[0];
                                    if (zl3Var != null) {
                                        int i3 = zl3Var.d.h;
                                        if (i3 != 7) {
                                        }
                                    }
                                }
                            }
                        }
                        if (motionEvent != null) {
                            VelocityTracker velocityTracker = this.a0;
                            if (velocityTracker == null) {
                                velocityTracker = VelocityTracker.obtain();
                                this.a0 = velocityTracker;
                            }
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && R()) {
                            am3Var.o3 = true;
                            this.U = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.V = x;
                            boolean z2 = am3Var.k3;
                            zl3[] zl3VarArr = am3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = am3Var.f0[0].getTranslationX() + zl3VarArr[0].getMeasuredWidth();
                                zl3[] zl3VarArr2 = am3Var.f0;
                                if (f3 < translationX) {
                                    am3Var.l3 = zl3VarArr2[0].getTranslationX();
                                } else {
                                    zl3 zl3Var2 = zl3VarArr2[0];
                                    zl3 zl3Var3 = zl3VarArr2[1];
                                    zl3VarArr2[0] = zl3Var3;
                                    zl3VarArr2[1] = zl3Var2;
                                    am3Var.k3 = false;
                                    am3Var.l3 = zl3Var3.getTranslationX();
                                    am3Var.A0.j(1.0f, am3Var.f0[0].h);
                                    am3Var.A0.j(am3Var.l3 / r10[0].getMeasuredWidth(), am3Var.f0[1].h);
                                    am3Var.o5(true);
                                    am3Var.f0[0].d.getClass();
                                    am3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = am3Var.f0[1].getTranslationX() + zl3VarArr[1].getMeasuredWidth();
                                zl3[] zl3VarArr3 = am3Var.f0;
                                if (f3 < translationX2) {
                                    zl3 zl3Var4 = zl3VarArr3[0];
                                    zl3 zl3Var5 = zl3VarArr3[1];
                                    zl3VarArr3[0] = zl3Var5;
                                    zl3VarArr3[1] = zl3Var4;
                                    am3Var.k3 = true;
                                    am3Var.l3 = zl3Var5.getTranslationX();
                                    am3Var.A0.j(1.0f, am3Var.f0[0].h);
                                    am3Var.A0.j((-am3Var.l3) / r10[0].getMeasuredWidth(), am3Var.f0[1].h);
                                    am3Var.o5(true);
                                    am3Var.f0[0].d.getClass();
                                    am3Var.f0[1].d.getClass();
                                } else {
                                    am3Var.l3 = zl3VarArr3[0].getTranslationX();
                                }
                            }
                            am3Var.i3.removeAllListeners();
                            am3Var.i3.cancel();
                            am3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            am3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !am3Var.o3 && !am3Var.p3 && am3Var.A0.getVisibility() == 0) {
                            this.U = motionEvent.getPointerId(0);
                            am3Var.p3 = true;
                            this.V = (int) motionEvent.getX();
                            this.W = (int) motionEvent.getY();
                            this.a0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.U) {
                            int x2 = (int) ((motionEvent.getX() - this.V) + am3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.W);
                            if (am3Var.o3 && (!am3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    am3Var.p3 = true;
                                    am3Var.o3 = false;
                                    am3Var.f0[0].setTranslationX(0.0f);
                                    am3Var.f0[1].setTranslationX(am3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    am3Var.A0.j(0.0f, am3Var.f0[1].h);
                                }
                            }
                            if (am3Var.p3 && !am3Var.o3) {
                                float c1 = am.c1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.V);
                                if (Math.abs(x3) >= c1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (am3Var.o3) {
                                am3Var.f0[0].setTranslationX(x2);
                                boolean z3 = am3Var.k3;
                                zl3[] zl3VarArr4 = am3Var.f0;
                                if (z3) {
                                    zl3VarArr4[1].setTranslationX(zl3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    zl3VarArr4[1].setTranslationX(x2 - zl3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / am3Var.f0[0].getMeasuredWidth();
                                zl3 zl3Var6 = am3Var.f0[1];
                                if (zl3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    am3Var.A0.n(am3Var.f0[1].h);
                                    am.g3(new sl3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                am3Var.A0.j(abs2, zl3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.U && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.a0.computeCurrentVelocity(1000, am3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.a0.getXVelocity();
                                f2 = this.a0.getYVelocity();
                                if (!am3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (am3Var.o3) {
                                float x4 = am3Var.f0[0].getX();
                                am3Var.i3 = new AnimatorSet();
                                if (am3Var.f0[1].F) {
                                    am3Var.m3 = true;
                                    z = true;
                                } else if (am3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = am3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        am3Var.m3 = z;
                                    } else {
                                        zl3[] zl3VarArr5 = am3Var.f0;
                                        if (z4) {
                                            z = zl3VarArr5[1].getX() > ((float) (am3Var.f0[0].getMeasuredWidth() >> 1));
                                            am3Var.m3 = z;
                                        } else {
                                            z = zl3VarArr5[0].getX() < ((float) (am3Var.f0[0].getMeasuredWidth() >> 1));
                                            am3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) am3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    am3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = am3Var.k3;
                                    AnimatorSet animatorSet = am3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(am3Var.f0[0], (Property<zl3, Float>) property, 0.0f), ObjectAnimator.ofFloat(am3Var.f0[1], (Property<zl3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(am3Var.f0[0], (Property<zl3, Float>) property, 0.0f), ObjectAnimator.ofFloat(am3Var.f0[1], (Property<zl3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = am3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    am3Var.G5(am3Var.f0[1].h, true);
                                    boolean z6 = am3Var.k3;
                                    AnimatorSet animatorSet2 = am3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(am3Var.f0[0], (Property<zl3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(am3Var.f0[1], (Property<zl3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(am3Var.f0[0], (Property<zl3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(am3Var.f0[1], (Property<zl3, Float>) property, 0.0f));
                                    }
                                }
                                am3Var.i3.setInterpolator(am3.H4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (am.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                am3Var.i3.setDuration(Math.max(ru7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                am3Var.i3.addListener(new ni2(this, (byte) 11));
                                am3Var.i3.start();
                                am3Var.j3 = true;
                                am3Var.o3 = false;
                            } else {
                                am3Var.p3 = false;
                                aVar = ((e) am3Var).actionBar;
                                aVar.setEnabled(true);
                                am3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.a0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.a0 = null;
                            }
                        }
                        return am3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        am3 am3Var = this.e0;
        if (am3Var.p3 && !am3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
