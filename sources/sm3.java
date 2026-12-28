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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sm3 extends zua {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final vk2 h0;
    public final /* synthetic */ zm3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm3(zm3 zm3Var, Context context) {
        super(context, null);
        this.i0 = zm3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new vk2(new u6g(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q() {
        AnimatorSet animatorSet;
        zm3 zm3Var = this.i0;
        if (!zm3Var.m3) {
            return false;
        }
        boolean z = zm3Var.p3;
        ym3[] ym3VarArr = zm3Var.i0;
        if (!z) {
            if (Math.abs(ym3VarArr[1].getTranslationX()) < 1.0f) {
                zm3Var.i0[0].setTranslationX(r0.getMeasuredWidth() * (zm3Var.n3 ? -1 : 1));
                zm3Var.i0[1].setTranslationX(0.0f);
                zm3Var.r5(true);
                animatorSet = zm3Var.l3;
                if (animatorSet != null) {
                }
                zm3Var.m3 = false;
            }
            return zm3Var.m3;
        }
        if (Math.abs(ym3VarArr[0].getTranslationX()) < 1.0f) {
            zm3Var.i0[0].setTranslationX(0.0f);
            zm3Var.i0[1].setTranslationX(r0[0].getMeasuredWidth() * (zm3Var.n3 ? 1 : -1));
            zm3Var.r5(true);
            animatorSet = zm3Var.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
                zm3Var.l3 = null;
            }
            zm3Var.m3 = false;
        }
        return zm3Var.m3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = yv7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = yv7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (aje.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        wie wieVar;
        wie wieVar2;
        int i2;
        wie wieVar3;
        if (fna.f()) {
            zm3 zm3Var = this.i0;
            if (zm3Var.v4 != null) {
                i = ((e) zm3Var).currentAccount;
                wieVar = ((e) zm3Var).resourceProvider;
                if (ksg.d(i, wieVar)) {
                    wieVar2 = ((e) zm3Var).resourceProvider;
                    if (wieVar2 != null) {
                        wieVar3 = ((e) zm3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    zm3Var.v4.n(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        zm3 zm3Var = this.i0;
        aVar = ((e) zm3Var).actionBar;
        float height = aVar.getHeight();
        tl3 tl3Var = zm3Var.K3;
        float f = (tl3Var == null || !tl3Var.c()) ? 0.0f : zm3Var.K3.e;
        if (zm3Var.O) {
            height = rh4.z(1.0f, zm3Var.z3, (1.0f - f) * (1.0f - zm3Var.C1) * nm.M(81.0f), height);
        }
        return (int) rh4.z(1.0f, f, (1.0f - zm3Var.C1) * (1.0f - zm3Var.z3) * nm.M(48.0f), height + zm3Var.X);
    }

    public final int U() {
        zm3 zm3Var = this.i0;
        float f = zm3Var.R;
        tl3 tl3Var = zm3Var.K3;
        return (int) rh4.z(1.0f, zm3Var.C1, rh4.h(1.0f, (tl3Var == null || !tl3Var.c()) ? 0.0f : zm3Var.K3.e, 1.0f - zm3Var.z3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        zm3 zm3Var = this.i0;
        nm3 nm3Var = zm3Var.D0;
        int i = nm3Var.o0.get(nm3Var.O + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        zm3Var.s3 = false;
        zm3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + zm3Var.o3);
        aVar = ((e) zm3Var).actionBar;
        aVar.setEnabled(false);
        zm3Var.D0.setEnabled(false);
        ym3 ym3Var = zm3Var.i0[1];
        ym3Var.h = i;
        ym3Var.setVisibility(0);
        zm3Var.n3 = z;
        zm3Var.r5(false);
        zm3Var.v5(true);
        ym3[] ym3VarArr = zm3Var.i0;
        if (z) {
            ym3VarArr[1].setTranslationX(ym3VarArr[0].getMeasuredWidth());
            return true;
        }
        ym3VarArr[1].setTranslationX(-ym3VarArr[0].getMeasuredWidth());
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
        c65 c65Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        mm3 mm3Var;
        a aVar;
        tl3 tl3Var;
        zm3 zm3Var = this.i0;
        Paint paint = zm3Var.k1;
        c65Var = ((e) zm3Var).glassEngine;
        c65Var.g();
        if (zm3Var.U && (((tl3Var = zm3Var.K3) == null || !tl3Var.c()) && zm3Var.z3 == 0.0f)) {
            zm3Var.U = false;
            int i = (zm3Var.F3() && zm3Var.i0[0].s == 0) ? 1 : 0;
            vm3 vm3Var = zm3Var.i0[0].a;
            boolean z3 = zm3Var.V;
            if (z3) {
                if (!zm3Var.g1) {
                    if (i == 0) {
                        zm3Var.V = false;
                        z3 = false;
                    }
                    if (z3) {
                        kg9 O = vm3Var.O(0, false);
                        if (O == null) {
                            zm3Var.V = false;
                        } else {
                            View view = O.a;
                            if (view.getBottom() <= vm3Var.getPaddingTop() - nm.M(81.0f)) {
                                zm3Var.V = false;
                            } else if (view.getTop() >= vm3Var.getPaddingTop()) {
                                zm3Var.V = false;
                            }
                        }
                        if (zm3Var.V) {
                        }
                    }
                }
                i = 0;
            }
            kg9 O2 = vm3Var.O(i, false);
            if (O2 != null) {
                float paddingTop = vm3Var.getPaddingTop() - O2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -zm3Var.x3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    zm3Var.e5(f3);
                } else {
                    zm3Var.e5(0.0f);
                }
            } else {
                zm3Var.e5(-zm3Var.x3());
            }
        }
        int T = T();
        z = ((e) zm3Var).inPreviewMode;
        int U = z ? nm.m : U();
        int i2 = T + U;
        zm3Var.K3.setCurrentTop(i2);
        boolean z4 = zm3Var.x3;
        Paint paint2 = this.a0;
        Rect rect = this.f0;
        if (z4) {
            float f5 = zm3Var.C1;
            if (f5 == 1.0f) {
                paint2.setColor(zm3Var.getThemedColor(aje.X5));
            } else if (f5 == 0.0f && (mm3Var = zm3Var.b0) != null) {
                mm3Var.setTranslationY(zm3Var.B3() + zm3Var.R);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - nm.M(zm3Var.C1 * 2.0f));
            float f6 = zm3Var.C1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = zm3Var.C1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(zm3Var.getThemedColor(aje.X5));
                if (!zm3Var.v3 && zm3Var.w3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - nm.M(zm3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                mm3 mm3Var2 = zm3Var.b0;
                if (mm3Var2 != null) {
                    aVar = ((e) zm3Var).actionBar;
                    int height = aVar.getHeight();
                    mm3Var2.setTranslationY(zm3Var.B3() + (i2 - (height + (zm3Var.D0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) zm3Var).inPreviewMode;
            if (!z2) {
                if (zm3Var.z3 > 0.0f) {
                    paint2.setColor(zm3Var.getThemedColor(aje.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - nm.M(zm3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - nm.M(zm3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        zm3Var.C3 = 0.0f;
        zm3Var.B3 = 0.0f;
        float min = 0.0f - Math.min((nm.M(48.0f) + nm.M(zm3Var.O ? 81.0f : 0.0f)) + zm3Var.R, zm3Var.z3 * (nm.M(48.0f) + nm.M(zm3Var.O ? 81.0f : 0.0f)));
        zm3Var.C3 = min;
        zm3Var.B3 = min;
        tl3 tl3Var2 = zm3Var.K3;
        if (tl3Var2 == null || !tl3Var2.c()) {
            mm3 mm3Var3 = zm3Var.b0;
            if (mm3Var3 != null) {
                mm3Var3.setTranslationY(nm.V1(((zm3Var.R + zm3Var.C3) + zm3Var.X) - nm.M(4.0f), -nm.M((zm3Var.O ? 81 : 0) + 48), zm3Var.C1));
            }
            f = 1.0f;
        } else {
            float f8 = zm3Var.K3.e;
            float x3 = zm3Var.C3 - ((zm3Var.x3() + zm3Var.R) * f8);
            zm3Var.C3 = x3;
            zm3Var.B3 = x3;
            f = zm3Var.K0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            nm3 nm3Var = zm3Var.D0;
            if (nm3Var != null && nm3Var.getVisibility() == 0) {
                zm3Var.C3 -= (1.0f - zm3Var.r.e) * zm3Var.D0.getMeasuredHeight();
            }
            mm3 mm3Var4 = zm3Var.b0;
            if (mm3Var4 != null) {
                mm3Var4.setTranslationY(zm3Var.B3() + nm.V1(zm3Var.R + zm3Var.C3, -nm.M(zm3Var.O ? 81.0f : 0.0f), f8));
            }
            if (zm3Var.H) {
                float f9 = zm3Var.I ? 0.0f : zm3Var.R;
                f2 = -nm.V1(-f9, f9, zm3Var.K3.e);
            } else {
                f2 = 0.0f;
            }
            zm3Var.i0[0].setTranslationY(f2 - (((zm3Var.O ? nm.M(81.0f) + 0.0f : 0.0f) + nm.M(48.0f)) * zm3Var.K3.e));
        }
        zm3Var.w5();
        zm3Var.L5(f);
        super.dispatchDraw(canvas);
        zm3Var.s3(canvas, i2);
        ub ubVar = zm3Var.O0;
        if (ubVar != null && ubVar.getVisibility() == 0) {
            float alpha = zm3Var.O0.getAlpha();
            ub ubVar2 = zm3Var.O0;
            if (alpha == 1.0f) {
                ubVar2.draw(canvas);
            } else if (ubVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(zm3Var.O0.getLeft(), zm3Var.O0.getTop(), zm3Var.O0.getRight(), zm3Var.O0.getBottom(), (int) (zm3Var.O0.getAlpha() * 255.0f), 31);
                canvas.translate(zm3Var.O0.getLeft(), zm3Var.O0.getTop());
                zm3Var.O0.draw(canvas);
                canvas.restore();
            }
        }
        if (!zm3Var.a0 && zm3Var.d3 == 0) {
            nm.P(canvas, this, zm3Var.getThemedColor(aje.X5), zm3Var.p4, 1.0f);
        }
        zm3Var.Z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.h0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        zm3 zm3Var = this.i0;
        if (view == zm3Var.O0) {
            return true;
        }
        ym3[] ym3VarArr = zm3Var.i0;
        if (view == ym3VarArr[0] || ((ym3VarArr.length > 1 && view == ym3VarArr[1]) || view == zm3Var.O1 || view == zm3Var.D0)) {
            canvas.save();
            if (view != zm3Var.O1 && view != zm3Var.D0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = zm3Var.g4;
            if (f != 1.0f) {
                if (zm3Var.h4) {
                    canvas.translate((1.0f - zm3Var.g4) * nm.M(40.0f) * (-1), 0.0f);
                } else {
                    float d = g59.d(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - zm3Var.g4) * (-nm.M(4.0f)), 0.0f);
                    canvas.scale(d, d, 0.0f, (-getY()) + zm3Var.R + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) zm3Var).actionBar;
        if (view != aVar || zm3Var.g4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (zm3Var.h4) {
            canvas.translate((1.0f - zm3Var.g4) * nm.M(40.0f) * (-1), 0.0f);
        } else {
            float d2 = g59.d(1.0f, zm3Var.g4, 0.05f, 1.0f);
            canvas.translate((1.0f - zm3Var.g4) * (-nm.M(4.0f)), 0.0f);
            aVar2 = ((e) zm3Var).actionBar;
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

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an anVar = this.i0.I3;
        if (anVar != null) {
            anVar.a();
        }
    }

    @Override // zua, android.view.ViewGroup, android.view.View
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
        nm3 nm3Var;
        int actionMasked = motionEvent.getActionMasked();
        zm3 zm3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) zm3Var).actionBar;
            if (aVar.D()) {
                zm3Var.d1 = true;
            }
        }
        return Q() || ((nm3Var = zm3Var.D0) != null && nm3Var.T) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // zua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zm3 zm3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        ql3 ql3Var;
        ql3 ql3Var2;
        a aVar2;
        a aVar3;
        sm3 sm3Var = this;
        int childCount = sm3Var.getChildCount();
        int J = sm3Var.J();
        int i11 = 0;
        sm3Var.setBottomClip(0);
        int measuredWidth = sm3Var.getMeasuredWidth();
        int measuredHeight = sm3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            zm3Var = sm3Var.i0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = sm3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & yv7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + sm3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != zm3Var.b0 || childAt == zm3Var.d0 || childAt == (ql3Var2 = zm3Var.I0)) {
                            aVar = ((e) zm3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != zm3Var.b0 && childAt != zm3Var.I0 && childAt != zm3Var.d0) {
                                i10 += nm.M(48.0f);
                            }
                            if (zm3Var.O && childAt == zm3Var.b0) {
                                i10 = nm.M(81.0f) + i10;
                            }
                            ql3Var = zm3Var.I0;
                            if (childAt == ql3Var && ql3Var.getPremiumHint() != null) {
                                zm3Var.I0.getPremiumHint().layout(i7, mq1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, zm3Var.I0.getPremiumHint().getMeasuredHeight() + mq1.h(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == zm3Var.b0) {
                                i10 += nm.M(2.0f);
                            }
                        } else if (childAt == zm3Var.G0) {
                            i10 = -nm.M(zm3Var.a);
                        } else if (childAt instanceof db3) {
                            aVar3 = ((e) zm3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof ym3) {
                            i10 = i11;
                        } else if (childAt == zm3Var.O1 || childAt == zm3Var.P1 || childAt == zm3Var.D0) {
                            aVar2 = ((e) zm3Var).actionBar;
                            i10 = nm.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (ql3Var2 != null && ql3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != zm3Var.b0) {
                    }
                    aVar = ((e) zm3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != zm3Var.b0) {
                        i10 += nm.M(48.0f);
                    }
                    if (zm3Var.O) {
                        i10 = nm.M(81.0f) + i10;
                    }
                    ql3Var = zm3Var.I0;
                    if (childAt == ql3Var) {
                        zm3Var.I0.getPremiumHint().layout(i7, mq1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, zm3Var.I0.getPremiumHint().getMeasuredHeight() + mq1.h(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == zm3Var.b0) {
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
                if (childAt != zm3Var.b0) {
                }
                aVar = ((e) zm3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != zm3Var.b0) {
                }
                if (zm3Var.O) {
                }
                ql3Var = zm3Var.I0;
                if (childAt == ql3Var) {
                }
                if (childAt == zm3Var.b0) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            sm3Var = this;
        }
        hm3 hm3Var = zm3Var.G0;
        if (hm3Var != null) {
            hm3Var.setKeyboardHeight(J);
        }
        K();
        zm3Var.C5();
        zm3Var.w5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        zm3 zm3Var = this.i0;
        byte b = zm3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        r7 r7Var = zm3Var.q0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) zm3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? nm.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) zm3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) zm3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof db3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = nm.M(10.0f);
                        int M2 = nm.M(2.0f) + size3;
                        aVar4 = ((e) zm3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof ym3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = nm.M(2.0f) + size2;
                        if (zm3Var.K3.c()) {
                            if (zm3Var.x) {
                                M3 = nm.M(50.0f) + M3;
                            }
                            if (zm3Var.O) {
                                M3 = nm.M(81.0f) + M3;
                            }
                            M3 = nm.M(48.0f) + M3;
                        }
                        int i4 = M3 + zm3Var.T;
                        if (zm3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = zm3Var.i4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        hm3 hm3Var = zm3Var.G0;
                        if (childAt == hm3Var) {
                            hm3Var.setTranslationY(zm3Var.M0);
                            zm3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(nm.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            zm3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = nm.Q;
                            aVar3 = ((e) zm3Var).actionBar;
                            rect.set(0, (nm.M(b) + aVar3.getMeasuredHeight()) - nm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            jl3 jl3Var = zm3Var.G1;
                            if (jl3Var == null || !jl3Var.a1(childAt)) {
                                if (childAt == zm3Var.K3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = zm3Var.i4 ? (int) (size4 * 0.05f) : 0;
                                    zm3Var.K3.setTransitionPaddingBottom(i6);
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
            post(new rm3(this, (byte) 1));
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
        jr5 jr5Var;
        nm3 nm3Var;
        jr5 jr5Var2;
        jr5 jr5Var3;
        jr5 jr5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        tb2 tb2Var;
        zm3 zm3Var = this.i0;
        jr5Var = ((e) zm3Var).parentLayout;
        Object[] objArr = 0;
        if (jr5Var != null && (nm3Var = zm3Var.D0) != null && !nm3Var.n && !zm3Var.o2 && !zm3Var.K3.c()) {
            jr5Var2 = ((e) zm3Var).parentLayout;
            if (!((ActionBarLayout) jr5Var2).i()) {
                jr5Var3 = ((e) zm3Var).parentLayout;
                if (!((ActionBarLayout) jr5Var3).w()) {
                    jr5Var4 = ((e) zm3Var).parentLayout;
                    if (!((ActionBarLayout) jr5Var4).n && (motionEvent == null || zm3Var.r3 || (motionEvent.getY() > T() + U() && ((tb2Var = zm3Var.D1) == null || tb2Var.getVisibility() != 0 || motionEvent.getY() < zm3Var.D1.getY())))) {
                        if (zm3Var.W0 != 3) {
                            i = ((e) zm3Var).currentAccount;
                            if (fna.m(i) != 5) {
                                i2 = ((e) zm3Var).currentAccount;
                                if (fna.m(i2) == 2) {
                                    ym3 ym3Var = zm3Var.i0[0];
                                    if (ym3Var != null) {
                                        int i3 = ym3Var.d.h;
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
                            zm3Var.r3 = true;
                            this.b0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.c0 = x;
                            boolean z2 = zm3Var.n3;
                            ym3[] ym3VarArr = zm3Var.i0;
                            float f3 = x;
                            if (z2) {
                                float translationX = zm3Var.i0[0].getTranslationX() + ym3VarArr[0].getMeasuredWidth();
                                ym3[] ym3VarArr2 = zm3Var.i0;
                                if (f3 < translationX) {
                                    zm3Var.o3 = ym3VarArr2[0].getTranslationX();
                                } else {
                                    ym3 ym3Var2 = ym3VarArr2[0];
                                    ym3 ym3Var3 = ym3VarArr2[1];
                                    ym3VarArr2[0] = ym3Var3;
                                    ym3VarArr2[1] = ym3Var2;
                                    zm3Var.n3 = false;
                                    zm3Var.o3 = ym3Var3.getTranslationX();
                                    zm3Var.D0.j(1.0f, zm3Var.i0[0].h);
                                    zm3Var.D0.j(zm3Var.o3 / r10[0].getMeasuredWidth(), zm3Var.i0[1].h);
                                    zm3Var.v5(true);
                                    zm3Var.i0[0].d.getClass();
                                    zm3Var.i0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = zm3Var.i0[1].getTranslationX() + ym3VarArr[1].getMeasuredWidth();
                                ym3[] ym3VarArr3 = zm3Var.i0;
                                if (f3 < translationX2) {
                                    ym3 ym3Var4 = ym3VarArr3[0];
                                    ym3 ym3Var5 = ym3VarArr3[1];
                                    ym3VarArr3[0] = ym3Var5;
                                    ym3VarArr3[1] = ym3Var4;
                                    zm3Var.n3 = true;
                                    zm3Var.o3 = ym3Var5.getTranslationX();
                                    zm3Var.D0.j(1.0f, zm3Var.i0[0].h);
                                    zm3Var.D0.j((-zm3Var.o3) / r10[0].getMeasuredWidth(), zm3Var.i0[1].h);
                                    zm3Var.v5(true);
                                    zm3Var.i0[0].d.getClass();
                                    zm3Var.i0[1].d.getClass();
                                } else {
                                    zm3Var.o3 = ym3VarArr3[0].getTranslationX();
                                }
                            }
                            zm3Var.l3.removeAllListeners();
                            zm3Var.l3.cancel();
                            zm3Var.m3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            zm3Var.o3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !zm3Var.r3 && !zm3Var.s3 && zm3Var.D0.getVisibility() == 0) {
                            this.b0 = motionEvent.getPointerId(0);
                            zm3Var.s3 = true;
                            this.c0 = (int) motionEvent.getX();
                            this.d0 = (int) motionEvent.getY();
                            this.e0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b0) {
                            int x2 = (int) ((motionEvent.getX() - this.c0) + zm3Var.o3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.d0);
                            if (zm3Var.r3 && (!zm3Var.n3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    zm3Var.s3 = true;
                                    zm3Var.r3 = false;
                                    zm3Var.i0[0].setTranslationX(0.0f);
                                    zm3Var.i0[1].setTranslationX(zm3Var.n3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    zm3Var.D0.j(0.0f, zm3Var.i0[1].h);
                                }
                            }
                            if (zm3Var.s3 && !zm3Var.r3) {
                                float d1 = nm.d1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.c0);
                                if (Math.abs(x3) >= d1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (zm3Var.r3) {
                                zm3Var.i0[0].setTranslationX(x2);
                                boolean z3 = zm3Var.n3;
                                ym3[] ym3VarArr4 = zm3Var.i0;
                                if (z3) {
                                    ym3VarArr4[1].setTranslationX(ym3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    ym3VarArr4[1].setTranslationX(x2 - ym3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / zm3Var.i0[0].getMeasuredWidth();
                                ym3 ym3Var6 = zm3Var.i0[1];
                                if (ym3Var6.I && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    zm3Var.D0.n(zm3Var.i0[1].h);
                                    nm.i3(new rm3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                zm3Var.D0.j(abs2, ym3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.b0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.e0.computeCurrentVelocity(1000, zm3Var.q3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.e0.getXVelocity();
                                f2 = this.e0.getYVelocity();
                                if (!zm3Var.r3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (zm3Var.r3) {
                                float x4 = zm3Var.i0[0].getX();
                                zm3Var.l3 = new AnimatorSet();
                                if (zm3Var.i0[1].I) {
                                    zm3Var.p3 = true;
                                    z = true;
                                } else if (zm3Var.o3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = zm3Var.n3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        zm3Var.p3 = z;
                                    } else {
                                        ym3[] ym3VarArr5 = zm3Var.i0;
                                        if (z4) {
                                            z = ym3VarArr5[1].getX() > ((float) (zm3Var.i0[0].getMeasuredWidth() >> 1));
                                            zm3Var.p3 = z;
                                        } else {
                                            z = ym3VarArr5[0].getX() < ((float) (zm3Var.i0[0].getMeasuredWidth() >> 1));
                                            zm3Var.p3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) zm3Var.i0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    zm3Var.p3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = zm3Var.n3;
                                    AnimatorSet animatorSet = zm3Var.l3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(zm3Var.i0[0], (Property<ym3, Float>) property, 0.0f), ObjectAnimator.ofFloat(zm3Var.i0[1], (Property<ym3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(zm3Var.i0[0], (Property<ym3, Float>) property, 0.0f), ObjectAnimator.ofFloat(zm3Var.i0[1], (Property<ym3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = zm3Var.i0[0].getMeasuredWidth() - Math.abs(x4);
                                    zm3Var.N5(zm3Var.i0[1].h, true);
                                    boolean z6 = zm3Var.n3;
                                    AnimatorSet animatorSet2 = zm3Var.l3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zm3Var.i0[0], (Property<ym3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(zm3Var.i0[1], (Property<ym3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zm3Var.i0[0], (Property<ym3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(zm3Var.i0[1], (Property<ym3, Float>) property, 0.0f));
                                    }
                                }
                                zm3Var.l3.setInterpolator(zm3.K4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (nm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                zm3Var.l3.setDuration(Math.max(yv7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                zm3Var.l3.addListener(new ch2((Object) this, (byte) 13));
                                zm3Var.l3.start();
                                zm3Var.m3 = true;
                                zm3Var.r3 = false;
                            } else {
                                zm3Var.s3 = false;
                                aVar = ((e) zm3Var).actionBar;
                                aVar.setEnabled(true);
                                zm3Var.D0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.e0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.e0 = null;
                            }
                        }
                        return zm3Var.r3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        zm3 zm3Var = this.i0;
        if (zm3Var.s3 && !zm3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
