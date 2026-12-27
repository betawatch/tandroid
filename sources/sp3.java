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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sp3 extends b6b {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final ln2 h0;
    public final /* synthetic */ zp3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp3(zp3 zp3Var, Context context) {
        super(context, null);
        this.i0 = zp3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new ln2(new hk3(this, (byte) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        zp3 zp3Var = this.i0;
        if (!zp3Var.m3) {
            return false;
        }
        boolean z = zp3Var.p3;
        yp3[] yp3VarArr = zp3Var.i0;
        if (!z) {
            if (Math.abs(yp3VarArr[1].getTranslationX()) < 1.0f) {
                zp3Var.i0[0].setTranslationX(r0.getMeasuredWidth() * (zp3Var.n3 ? -1 : 1));
                zp3Var.i0[1].setTranslationX(0.0f);
                zp3Var.r5(true);
                animatorSet = zp3Var.l3;
                if (animatorSet != null) {
                }
                zp3Var.m3 = false;
            }
            return zp3Var.m3;
        }
        if (Math.abs(yp3VarArr[0].getTranslationX()) < 1.0f) {
            zp3Var.i0[0].setTranslationX(0.0f);
            zp3Var.i0[1].setTranslationX(r0[0].getMeasuredWidth() * (zp3Var.n3 ? 1 : -1));
            zp3Var.r5(true);
            animatorSet = zp3Var.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
                zp3Var.l3 = null;
            }
            zp3Var.m3 = false;
        }
        return zp3Var.m3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.a() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = e38.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = e38.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (ord.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        krd krdVar;
        krd krdVar2;
        int i2;
        krd krdVar3;
        if (pxa.f()) {
            zp3 zp3Var = this.i0;
            if (zp3Var.v4 != null) {
                i = ((e) zp3Var).currentAccount;
                krdVar = ((e) zp3Var).resourceProvider;
                if (r1g.d(i, krdVar)) {
                    krdVar2 = ((e) zp3Var).resourceProvider;
                    if (krdVar2 != null) {
                        krdVar3 = ((e) zp3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    zp3Var.v4.h(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        zp3 zp3Var = this.i0;
        aVar = ((e) zp3Var).actionBar;
        float height = aVar.getHeight();
        ro3 ro3Var = zp3Var.K3;
        float f = (ro3Var == null || !ro3Var.c()) ? 0.0f : zp3Var.K3.e;
        if (zp3Var.O) {
            height = kl4.z(1.0f, zp3Var.z3, (1.0f - f) * (1.0f - zp3Var.C1) * an.M(81.0f), height);
        }
        return (int) kl4.z(1.0f, f, (1.0f - zp3Var.C1) * (1.0f - zp3Var.z3) * an.M(48.0f), height + zp3Var.X);
    }

    public final int U() {
        zp3 zp3Var = this.i0;
        float f = zp3Var.R;
        ro3 ro3Var = zp3Var.K3;
        return (int) kl4.z(1.0f, zp3Var.C1, kl4.h(1.0f, (ro3Var == null || !ro3Var.c()) ? 0.0f : zp3Var.K3.e, 1.0f - zp3Var.z3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        zp3 zp3Var = this.i0;
        np3 np3Var = zp3Var.D0;
        int i = np3Var.o0.get(np3Var.O + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        zp3Var.s3 = false;
        zp3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + zp3Var.o3);
        aVar = ((e) zp3Var).actionBar;
        aVar.setEnabled(false);
        zp3Var.D0.setEnabled(false);
        yp3 yp3Var = zp3Var.i0[1];
        yp3Var.h = i;
        yp3Var.setVisibility(0);
        zp3Var.n3 = z;
        zp3Var.r5(false);
        zp3Var.v5(true);
        yp3[] yp3VarArr = zp3Var.i0;
        if (z) {
            yp3VarArr[1].setTranslationX(yp3VarArr[0].getMeasuredWidth());
            return true;
        }
        yp3VarArr[1].setTranslationX(-yp3VarArr[0].getMeasuredWidth());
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
        ea5 ea5Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        mp3 mp3Var;
        a aVar;
        ro3 ro3Var;
        zp3 zp3Var = this.i0;
        Paint paint = zp3Var.k1;
        ea5Var = ((e) zp3Var).glassEngine;
        ea5Var.g();
        if (zp3Var.U && (((ro3Var = zp3Var.K3) == null || !ro3Var.c()) && zp3Var.z3 == 0.0f)) {
            zp3Var.U = false;
            int i = (zp3Var.F3() && zp3Var.i0[0].s == 0) ? 1 : 0;
            vp3 vp3Var = zp3Var.i0[0].a;
            boolean z3 = zp3Var.V;
            if (z3) {
                if (!zp3Var.g1) {
                    if (i == 0) {
                        zp3Var.V = false;
                        z3 = false;
                    }
                    if (z3) {
                        pp9 O = vp3Var.O(0, false);
                        if (O == null) {
                            zp3Var.V = false;
                        } else {
                            View view = O.a;
                            if (view.getBottom() <= vp3Var.getPaddingTop() - an.M(81.0f)) {
                                zp3Var.V = false;
                            } else if (view.getTop() >= vp3Var.getPaddingTop()) {
                                zp3Var.V = false;
                            }
                        }
                        if (zp3Var.V) {
                        }
                    }
                }
                i = 0;
            }
            pp9 O2 = vp3Var.O(i, false);
            if (O2 != null) {
                float paddingTop = vp3Var.getPaddingTop() - O2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -zp3Var.x3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    zp3Var.e5(f3);
                } else {
                    zp3Var.e5(0.0f);
                }
            } else {
                zp3Var.e5(-zp3Var.x3());
            }
        }
        int T = T();
        z = ((e) zp3Var).inPreviewMode;
        int U = z ? an.m : U();
        int i2 = T + U;
        zp3Var.K3.setCurrentTop(i2);
        boolean z4 = zp3Var.x3;
        Paint paint2 = this.a0;
        Rect rect = this.f0;
        if (z4) {
            float f5 = zp3Var.C1;
            if (f5 == 1.0f) {
                paint2.setColor(zp3Var.getThemedColor(ord.X5));
            } else if (f5 == 0.0f && (mp3Var = zp3Var.b0) != null) {
                mp3Var.setTranslationY(zp3Var.B3() + zp3Var.R);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - an.M(zp3Var.C1 * 2.0f));
            float f6 = zp3Var.C1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = zp3Var.C1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(zp3Var.getThemedColor(ord.X5));
                if (!zp3Var.v3 && zp3Var.w3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - an.M(zp3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                mp3 mp3Var2 = zp3Var.b0;
                if (mp3Var2 != null) {
                    aVar = ((e) zp3Var).actionBar;
                    int height = aVar.getHeight();
                    mp3Var2.setTranslationY(zp3Var.B3() + (i2 - (height + (zp3Var.D0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) zp3Var).inPreviewMode;
            if (!z2) {
                if (zp3Var.z3 > 0.0f) {
                    paint2.setColor(zp3Var.getThemedColor(ord.X5));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - an.M(zp3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - an.M(zp3Var.C1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        zp3Var.C3 = 0.0f;
        zp3Var.B3 = 0.0f;
        float min = 0.0f - Math.min((an.M(48.0f) + an.M(zp3Var.O ? 81.0f : 0.0f)) + zp3Var.R, zp3Var.z3 * (an.M(48.0f) + an.M(zp3Var.O ? 81.0f : 0.0f)));
        zp3Var.C3 = min;
        zp3Var.B3 = min;
        ro3 ro3Var2 = zp3Var.K3;
        if (ro3Var2 == null || !ro3Var2.c()) {
            mp3 mp3Var3 = zp3Var.b0;
            if (mp3Var3 != null) {
                mp3Var3.setTranslationY(an.V1(((zp3Var.R + zp3Var.C3) + zp3Var.X) - an.M(4.0f), -an.M((zp3Var.O ? 81 : 0) + 48), zp3Var.C1));
            }
            f = 1.0f;
        } else {
            float f8 = zp3Var.K3.e;
            float x3 = zp3Var.C3 - ((zp3Var.x3() + zp3Var.R) * f8);
            zp3Var.C3 = x3;
            zp3Var.B3 = x3;
            f = zp3Var.K0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            np3 np3Var = zp3Var.D0;
            if (np3Var != null && np3Var.getVisibility() == 0) {
                zp3Var.C3 -= (1.0f - zp3Var.r.e) * zp3Var.D0.getMeasuredHeight();
            }
            mp3 mp3Var4 = zp3Var.b0;
            if (mp3Var4 != null) {
                mp3Var4.setTranslationY(zp3Var.B3() + an.V1(zp3Var.R + zp3Var.C3, -an.M(zp3Var.O ? 81.0f : 0.0f), f8));
            }
            if (zp3Var.H) {
                float f9 = zp3Var.I ? 0.0f : zp3Var.R;
                f2 = -an.V1(-f9, f9, zp3Var.K3.e);
            } else {
                f2 = 0.0f;
            }
            zp3Var.i0[0].setTranslationY(f2 - (((zp3Var.O ? an.M(81.0f) + 0.0f : 0.0f) + an.M(48.0f)) * zp3Var.K3.e));
        }
        zp3Var.w5();
        zp3Var.L5(f);
        super.dispatchDraw(canvas);
        zp3Var.s3(canvas, i2);
        wb wbVar = zp3Var.O0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            float alpha = zp3Var.O0.getAlpha();
            wb wbVar2 = zp3Var.O0;
            if (alpha == 1.0f) {
                wbVar2.draw(canvas);
            } else if (wbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(zp3Var.O0.getLeft(), zp3Var.O0.getTop(), zp3Var.O0.getRight(), zp3Var.O0.getBottom(), (int) (zp3Var.O0.getAlpha() * 255.0f), 31);
                canvas.translate(zp3Var.O0.getLeft(), zp3Var.O0.getTop());
                zp3Var.O0.draw(canvas);
                canvas.restore();
            }
        }
        if (!zp3Var.a0 && zp3Var.d3 == 0) {
            an.P(canvas, this, zp3Var.getThemedColor(ord.X5), zp3Var.p4, 1.0f);
        }
        zp3Var.Z = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.h0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        zp3 zp3Var = this.i0;
        if (view == zp3Var.O0) {
            return true;
        }
        yp3[] yp3VarArr = zp3Var.i0;
        if (view == yp3VarArr[0] || ((yp3VarArr.length > 1 && view == yp3VarArr[1]) || view == zp3Var.O1 || view == zp3Var.D0)) {
            canvas.save();
            if (view != zp3Var.O1 && view != zp3Var.D0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = zp3Var.g4;
            if (f != 1.0f) {
                if (zp3Var.h4) {
                    canvas.translate((1.0f - zp3Var.g4) * an.M(40.0f) * (-1), 0.0f);
                } else {
                    float d = de9.d(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - zp3Var.g4) * (-an.M(4.0f)), 0.0f);
                    canvas.scale(d, d, 0.0f, (-getY()) + zp3Var.R + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) zp3Var).actionBar;
        if (view != aVar || zp3Var.g4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (zp3Var.h4) {
            canvas.translate((1.0f - zp3Var.g4) * an.M(40.0f) * (-1), 0.0f);
        } else {
            float d2 = de9.d(1.0f, zp3Var.g4, 0.05f, 1.0f);
            canvas.translate((1.0f - zp3Var.g4) * (-an.M(4.0f)), 0.0f);
            aVar2 = ((e) zp3Var).actionBar;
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

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nn nnVar = this.i0.I3;
        if (nnVar != null) {
            nnVar.a();
        }
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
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
        np3 np3Var;
        int actionMasked = motionEvent.getActionMasked();
        zp3 zp3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) zp3Var).actionBar;
            if (aVar.D()) {
                zp3Var.d1 = true;
            }
        }
        return R() || ((np3Var = zp3Var.D0) != null && np3Var.T) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zp3 zp3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        oo3 oo3Var;
        oo3 oo3Var2;
        a aVar2;
        a aVar3;
        sp3 sp3Var = this;
        int childCount = sp3Var.getChildCount();
        int J = sp3Var.J();
        int i11 = 0;
        sp3Var.setBottomClip(0);
        int measuredWidth = sp3Var.getMeasuredWidth();
        int measuredHeight = sp3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            zp3Var = sp3Var.i0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = sp3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & e38.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + sp3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != zp3Var.b0 || childAt == zp3Var.d0 || childAt == (oo3Var2 = zp3Var.I0)) {
                            aVar = ((e) zp3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != zp3Var.b0 && childAt != zp3Var.I0 && childAt != zp3Var.d0) {
                                i10 += an.M(48.0f);
                            }
                            if (zp3Var.O && childAt == zp3Var.b0) {
                                i10 = an.M(81.0f) + i10;
                            }
                            oo3Var = zp3Var.I0;
                            if (childAt == oo3Var && oo3Var.getPremiumHint() != null) {
                                zp3Var.I0.getPremiumHint().layout(i7, xr1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, zp3Var.I0.getPremiumHint().getMeasuredHeight() + xr1.h(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == zp3Var.b0) {
                                i10 += an.M(2.0f);
                            }
                        } else if (childAt == zp3Var.G0) {
                            i10 = -an.M(zp3Var.a);
                        } else if (childAt instanceof ae3) {
                            aVar3 = ((e) zp3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof yp3) {
                            i10 = i11;
                        } else if (childAt == zp3Var.O1 || childAt == zp3Var.P1 || childAt == zp3Var.D0) {
                            aVar2 = ((e) zp3Var).actionBar;
                            i10 = an.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (oo3Var2 != null && oo3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != zp3Var.b0) {
                    }
                    aVar = ((e) zp3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != zp3Var.b0) {
                        i10 += an.M(48.0f);
                    }
                    if (zp3Var.O) {
                        i10 = an.M(81.0f) + i10;
                    }
                    oo3Var = zp3Var.I0;
                    if (childAt == oo3Var) {
                        zp3Var.I0.getPremiumHint().layout(i7, xr1.h(54.0f, i10, measuredHeight2), i7 + measuredWidth2, zp3Var.I0.getPremiumHint().getMeasuredHeight() + xr1.h(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == zp3Var.b0) {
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
                if (childAt != zp3Var.b0) {
                }
                aVar = ((e) zp3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != zp3Var.b0) {
                }
                if (zp3Var.O) {
                }
                oo3Var = zp3Var.I0;
                if (childAt == oo3Var) {
                }
                if (childAt == zp3Var.b0) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            sp3Var = this;
        }
        gp3 gp3Var = zp3Var.G0;
        if (gp3Var != null) {
            gp3Var.setKeyboardHeight(J);
        }
        K();
        zp3Var.C5();
        zp3Var.w5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        zp3 zp3Var = this.i0;
        byte b = zp3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = zp3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) zp3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? an.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) zp3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) zp3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof ae3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = an.M(10.0f);
                        int M2 = an.M(2.0f) + size3;
                        aVar4 = ((e) zp3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof yp3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = an.M(2.0f) + size2;
                        if (zp3Var.K3.c()) {
                            if (zp3Var.x) {
                                M3 = an.M(50.0f) + M3;
                            }
                            if (zp3Var.O) {
                                M3 = an.M(81.0f) + M3;
                            }
                            M3 = an.M(48.0f) + M3;
                        }
                        int i4 = M3 + zp3Var.T;
                        if (zp3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = zp3Var.i4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(an.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        gp3 gp3Var = zp3Var.G0;
                        if (childAt == gp3Var) {
                            gp3Var.setTranslationY(zp3Var.M0);
                            zp3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(an.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            zp3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = an.Q;
                            aVar3 = ((e) zp3Var).actionBar;
                            rect.set(0, (an.M(b) + aVar3.getMeasuredHeight()) - an.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ho3 ho3Var = zp3Var.G1;
                            if (ho3Var == null || !ho3Var.a1(childAt)) {
                                if (childAt == zp3Var.K3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = zp3Var.i4 ? (int) (size4 * 0.05f) : 0;
                                    zp3Var.K3.setTransitionPaddingBottom(i6);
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
            post(new rp3(this, (byte) 1));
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
        yw5 yw5Var;
        np3 np3Var;
        yw5 yw5Var2;
        yw5 yw5Var3;
        yw5 yw5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        wd2 wd2Var;
        zp3 zp3Var = this.i0;
        yw5Var = ((e) zp3Var).parentLayout;
        Object[] objArr = 0;
        if (yw5Var != null && (np3Var = zp3Var.D0) != null && !np3Var.n && !zp3Var.o2 && !zp3Var.K3.c()) {
            yw5Var2 = ((e) zp3Var).parentLayout;
            if (!((ActionBarLayout) yw5Var2).i()) {
                yw5Var3 = ((e) zp3Var).parentLayout;
                if (!((ActionBarLayout) yw5Var3).w()) {
                    yw5Var4 = ((e) zp3Var).parentLayout;
                    if (!((ActionBarLayout) yw5Var4).n && (motionEvent == null || zp3Var.r3 || (motionEvent.getY() > T() + U() && ((wd2Var = zp3Var.D1) == null || wd2Var.getVisibility() != 0 || motionEvent.getY() < zp3Var.D1.getY())))) {
                        if (zp3Var.W0 != 3) {
                            i = ((e) zp3Var).currentAccount;
                            if (pxa.m(i) != 5) {
                                i2 = ((e) zp3Var).currentAccount;
                                if (pxa.m(i2) == 2) {
                                    yp3 yp3Var = zp3Var.i0[0];
                                    if (yp3Var != null) {
                                        int i3 = yp3Var.d.h;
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
                            zp3Var.r3 = true;
                            this.b0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.c0 = x;
                            boolean z2 = zp3Var.n3;
                            yp3[] yp3VarArr = zp3Var.i0;
                            float f3 = x;
                            if (z2) {
                                float translationX = zp3Var.i0[0].getTranslationX() + yp3VarArr[0].getMeasuredWidth();
                                yp3[] yp3VarArr2 = zp3Var.i0;
                                if (f3 < translationX) {
                                    zp3Var.o3 = yp3VarArr2[0].getTranslationX();
                                } else {
                                    yp3 yp3Var2 = yp3VarArr2[0];
                                    yp3 yp3Var3 = yp3VarArr2[1];
                                    yp3VarArr2[0] = yp3Var3;
                                    yp3VarArr2[1] = yp3Var2;
                                    zp3Var.n3 = false;
                                    zp3Var.o3 = yp3Var3.getTranslationX();
                                    zp3Var.D0.j(1.0f, zp3Var.i0[0].h);
                                    zp3Var.D0.j(zp3Var.o3 / r10[0].getMeasuredWidth(), zp3Var.i0[1].h);
                                    zp3Var.v5(true);
                                    zp3Var.i0[0].d.getClass();
                                    zp3Var.i0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = zp3Var.i0[1].getTranslationX() + yp3VarArr[1].getMeasuredWidth();
                                yp3[] yp3VarArr3 = zp3Var.i0;
                                if (f3 < translationX2) {
                                    yp3 yp3Var4 = yp3VarArr3[0];
                                    yp3 yp3Var5 = yp3VarArr3[1];
                                    yp3VarArr3[0] = yp3Var5;
                                    yp3VarArr3[1] = yp3Var4;
                                    zp3Var.n3 = true;
                                    zp3Var.o3 = yp3Var5.getTranslationX();
                                    zp3Var.D0.j(1.0f, zp3Var.i0[0].h);
                                    zp3Var.D0.j((-zp3Var.o3) / r10[0].getMeasuredWidth(), zp3Var.i0[1].h);
                                    zp3Var.v5(true);
                                    zp3Var.i0[0].d.getClass();
                                    zp3Var.i0[1].d.getClass();
                                } else {
                                    zp3Var.o3 = yp3VarArr3[0].getTranslationX();
                                }
                            }
                            zp3Var.l3.removeAllListeners();
                            zp3Var.l3.cancel();
                            zp3Var.m3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            zp3Var.o3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !zp3Var.r3 && !zp3Var.s3 && zp3Var.D0.getVisibility() == 0) {
                            this.b0 = motionEvent.getPointerId(0);
                            zp3Var.s3 = true;
                            this.c0 = (int) motionEvent.getX();
                            this.d0 = (int) motionEvent.getY();
                            this.e0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.b0) {
                            int x2 = (int) ((motionEvent.getX() - this.c0) + zp3Var.o3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.d0);
                            if (zp3Var.r3 && (!zp3Var.n3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    zp3Var.s3 = true;
                                    zp3Var.r3 = false;
                                    zp3Var.i0[0].setTranslationX(0.0f);
                                    zp3Var.i0[1].setTranslationX(zp3Var.n3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    zp3Var.D0.j(0.0f, zp3Var.i0[1].h);
                                }
                            }
                            if (zp3Var.s3 && !zp3Var.r3) {
                                float d1 = an.d1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.c0);
                                if (Math.abs(x3) >= d1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (zp3Var.r3) {
                                zp3Var.i0[0].setTranslationX(x2);
                                boolean z3 = zp3Var.n3;
                                yp3[] yp3VarArr4 = zp3Var.i0;
                                if (z3) {
                                    yp3VarArr4[1].setTranslationX(yp3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    yp3VarArr4[1].setTranslationX(x2 - yp3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / zp3Var.i0[0].getMeasuredWidth();
                                yp3 yp3Var6 = zp3Var.i0[1];
                                if (yp3Var6.I && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    zp3Var.D0.n(zp3Var.i0[1].h);
                                    an.i3(new rp3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                zp3Var.D0.j(abs2, yp3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.b0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.e0.computeCurrentVelocity(1000, zp3Var.q3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.e0.getXVelocity();
                                f2 = this.e0.getYVelocity();
                                if (!zp3Var.r3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (zp3Var.r3) {
                                float x4 = zp3Var.i0[0].getX();
                                zp3Var.l3 = new AnimatorSet();
                                if (zp3Var.i0[1].I) {
                                    zp3Var.p3 = true;
                                    z = true;
                                } else if (zp3Var.o3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = zp3Var.n3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        zp3Var.p3 = z;
                                    } else {
                                        yp3[] yp3VarArr5 = zp3Var.i0;
                                        if (z4) {
                                            z = yp3VarArr5[1].getX() > ((float) (zp3Var.i0[0].getMeasuredWidth() >> 1));
                                            zp3Var.p3 = z;
                                        } else {
                                            z = yp3VarArr5[0].getX() < ((float) (zp3Var.i0[0].getMeasuredWidth() >> 1));
                                            zp3Var.p3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) zp3Var.i0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    zp3Var.p3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = zp3Var.n3;
                                    AnimatorSet animatorSet = zp3Var.l3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(zp3Var.i0[0], (Property<yp3, Float>) property, 0.0f), ObjectAnimator.ofFloat(zp3Var.i0[1], (Property<yp3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(zp3Var.i0[0], (Property<yp3, Float>) property, 0.0f), ObjectAnimator.ofFloat(zp3Var.i0[1], (Property<yp3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = zp3Var.i0[0].getMeasuredWidth() - Math.abs(x4);
                                    zp3Var.N5(zp3Var.i0[1].h, true);
                                    boolean z6 = zp3Var.n3;
                                    AnimatorSet animatorSet2 = zp3Var.l3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zp3Var.i0[0], (Property<yp3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(zp3Var.i0[1], (Property<yp3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zp3Var.i0[0], (Property<yp3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(zp3Var.i0[1], (Property<yp3, Float>) property, 0.0f));
                                    }
                                }
                                zp3Var.l3.setInterpolator(zp3.K4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (an.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                zp3Var.l3.setDuration(Math.max(e38.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                zp3Var.l3.addListener(new qi2((Object) this, (byte) 14));
                                zp3Var.l3.start();
                                zp3Var.m3 = true;
                                zp3Var.r3 = false;
                            } else {
                                zp3Var.s3 = false;
                                aVar = ((e) zp3Var).actionBar;
                                aVar.setEnabled(true);
                                zp3Var.D0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.e0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.e0 = null;
                            }
                        }
                        return zp3Var.r3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        zp3 zp3Var = this.i0;
        if (zp3Var.s3 && !zp3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
