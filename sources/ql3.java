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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ql3 extends kua {
    public final Paint T;
    public int U;
    public int V;
    public int W;
    public VelocityTracker a0;
    public final Rect b0;
    public boolean c0;
    public final xk2 d0;
    public final /* synthetic */ xl3 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql3(xl3 xl3Var, Context context) {
        super(context, null);
        this.e0 = xl3Var;
        this.T = new Paint(1);
        this.b0 = new Rect();
        this.d0 = new xk2(new bu9(this, (byte) 25));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        xl3 xl3Var = this.e0;
        if (!xl3Var.j3) {
            return false;
        }
        boolean z = xl3Var.m3;
        wl3[] wl3VarArr = xl3Var.f0;
        if (!z) {
            if (Math.abs(wl3VarArr[1].getTranslationX()) < 1.0f) {
                xl3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (xl3Var.k3 ? -1 : 1));
                xl3Var.f0[1].setTranslationX(0.0f);
                xl3Var.j5(true);
                animatorSet = xl3Var.i3;
                if (animatorSet != null) {
                }
                xl3Var.j3 = false;
            }
            return xl3Var.j3;
        }
        if (Math.abs(wl3VarArr[0].getTranslationX()) < 1.0f) {
            xl3Var.f0[0].setTranslationX(0.0f);
            xl3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (xl3Var.k3 ? 1 : -1));
            xl3Var.j5(true);
            animatorSet = xl3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                xl3Var.i3 = null;
            }
            xl3Var.j3 = false;
        }
        return xl3Var.j3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.b() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = yt7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = yt7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (svb.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        nvb nvbVar;
        nvb nvbVar2;
        int i2;
        nvb nvbVar3;
        if (fma.f()) {
            xl3 xl3Var = this.e0;
            if (xl3Var.s4 != null) {
                i = ((e) xl3Var).currentAccount;
                nvbVar = ((e) xl3Var).resourceProvider;
                if (c2e.d(i, nvbVar)) {
                    nvbVar2 = ((e) xl3Var).resourceProvider;
                    if (nvbVar2 != null) {
                        nvbVar3 = ((e) xl3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    xl3Var.s4.B(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        xl3 xl3Var = this.e0;
        aVar = ((e) xl3Var).actionBar;
        float height = aVar.getHeight();
        pk3 pk3Var = xl3Var.H3;
        float f = (pk3Var == null || !pk3Var.c()) ? 0.0f : xl3Var.H3.e;
        if (xl3Var.L) {
            height = xg4.A(1.0f, xl3Var.w3, (1.0f - f) * (1.0f - xl3Var.z1) * ul.M(81.0f), height);
        }
        return (int) xg4.A(1.0f, f, (1.0f - xl3Var.z1) * (1.0f - xl3Var.w3) * ul.M(48.0f), height + xl3Var.U);
    }

    public final int U() {
        xl3 xl3Var = this.e0;
        float f = xl3Var.O;
        pk3 pk3Var = xl3Var.H3;
        return (int) xg4.A(1.0f, xl3Var.z1, xg4.z(1.0f, (pk3Var == null || !pk3Var.c()) ? 0.0f : xl3Var.H3.e, 1.0f - xl3Var.w3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        xl3 xl3Var = this.e0;
        ll3 ll3Var = xl3Var.A0;
        int i = ll3Var.l0.get(ll3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        xl3Var.p3 = false;
        xl3Var.o3 = true;
        this.V = (int) (motionEvent.getX() + xl3Var.l3);
        aVar = ((e) xl3Var).actionBar;
        aVar.setEnabled(false);
        xl3Var.A0.setEnabled(false);
        wl3 wl3Var = xl3Var.f0[1];
        wl3Var.h = i;
        wl3Var.setVisibility(0);
        xl3Var.k3 = z;
        xl3Var.j5(false);
        xl3Var.n5(true);
        wl3[] wl3VarArr = xl3Var.f0;
        if (z) {
            wl3VarArr[1].setTranslationX(wl3VarArr[0].getMeasuredWidth());
            return true;
        }
        wl3VarArr[1].setTranslationX(-wl3VarArr[0].getMeasuredWidth());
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
        t25 t25Var;
        boolean z;
        boolean z2;
        float f;
        float f2;
        kl3 kl3Var;
        a aVar;
        pk3 pk3Var;
        xl3 xl3Var = this.e0;
        Paint paint = xl3Var.h1;
        t25Var = ((e) xl3Var).glassEngine;
        t25Var.g();
        if (xl3Var.R && (((pk3Var = xl3Var.H3) == null || !pk3Var.c()) && xl3Var.w3 == 0.0f)) {
            xl3Var.R = false;
            int i = (xl3Var.x3() && xl3Var.f0[0].s == 0) ? 1 : 0;
            tl3 tl3Var = xl3Var.f0[0].a;
            boolean z3 = xl3Var.S;
            if (z3) {
                if (!xl3Var.d1) {
                    if (i == 0) {
                        xl3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        ef9 M = tl3Var.M(0, false);
                        if (M == null) {
                            xl3Var.S = false;
                        } else {
                            View view = M.a;
                            if (view.getBottom() <= tl3Var.getPaddingTop() - ul.M(81.0f)) {
                                xl3Var.S = false;
                            } else if (view.getTop() >= tl3Var.getPaddingTop()) {
                                xl3Var.S = false;
                            }
                        }
                        if (xl3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            ef9 M2 = tl3Var.M(i, false);
            if (M2 != null) {
                float paddingTop = tl3Var.getPaddingTop() - M2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -xl3Var.p3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    xl3Var.W4(f3);
                } else {
                    xl3Var.W4(0.0f);
                }
            } else {
                xl3Var.W4(-xl3Var.p3());
            }
        }
        int T = T();
        z = ((e) xl3Var).inPreviewMode;
        int U = z ? ul.m : U();
        int i2 = T + U;
        xl3Var.H3.setCurrentTop(i2);
        boolean z4 = xl3Var.u3;
        Paint paint2 = this.T;
        Rect rect = this.b0;
        if (z4) {
            float f5 = xl3Var.z1;
            if (f5 == 1.0f) {
                paint2.setColor(xl3Var.getThemedColor(svb.d6));
            } else if (f5 == 0.0f && (kl3Var = xl3Var.Y) != null) {
                kl3Var.setTranslationY(xl3Var.t3() + xl3Var.O);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - ul.M(xl3Var.z1 * 2.0f));
            float f6 = xl3Var.z1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = xl3Var.z1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(xl3Var.getThemedColor(svb.d6));
                if (!xl3Var.s3 && xl3Var.t3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - ul.M(xl3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                kl3 kl3Var2 = xl3Var.Y;
                if (kl3Var2 != null) {
                    aVar = ((e) xl3Var).actionBar;
                    int height = aVar.getHeight();
                    kl3Var2.setTranslationY(xl3Var.t3() + (i2 - (height + (xl3Var.A0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) xl3Var).inPreviewMode;
            if (!z2) {
                if (xl3Var.w3 > 0.0f) {
                    paint2.setColor(xl3Var.getThemedColor(svb.d6));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - ul.M(xl3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - ul.M(xl3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        xl3Var.z3 = 0.0f;
        xl3Var.y3 = 0.0f;
        float min = 0.0f - Math.min((ul.M(48.0f) + ul.M(xl3Var.L ? 81.0f : 0.0f)) + xl3Var.O, xl3Var.w3 * (ul.M(48.0f) + ul.M(xl3Var.L ? 81.0f : 0.0f)));
        xl3Var.z3 = min;
        xl3Var.y3 = min;
        pk3 pk3Var2 = xl3Var.H3;
        if (pk3Var2 == null || !pk3Var2.c()) {
            kl3 kl3Var3 = xl3Var.Y;
            if (kl3Var3 != null) {
                kl3Var3.setTranslationY(ul.T1(((xl3Var.O + xl3Var.z3) + xl3Var.U) - ul.M(4.0f), -ul.M((xl3Var.L ? 81 : 0) + 48), xl3Var.z1));
            }
            f = 1.0f;
        } else {
            float f8 = xl3Var.H3.e;
            float p3 = xl3Var.z3 - ((xl3Var.p3() + xl3Var.O) * f8);
            xl3Var.z3 = p3;
            xl3Var.y3 = p3;
            f = xl3Var.H0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            ll3 ll3Var = xl3Var.A0;
            if (ll3Var != null && ll3Var.getVisibility() == 0) {
                xl3Var.z3 -= (1.0f - xl3Var.r.e) * xl3Var.A0.getMeasuredHeight();
            }
            kl3 kl3Var4 = xl3Var.Y;
            if (kl3Var4 != null) {
                kl3Var4.setTranslationY(xl3Var.t3() + ul.T1(xl3Var.O + xl3Var.z3, -ul.M(xl3Var.L ? 81.0f : 0.0f), f8));
            }
            if (xl3Var.E) {
                float f9 = xl3Var.F ? 0.0f : xl3Var.O;
                f2 = -ul.T1(-f9, f9, xl3Var.H3.e);
            } else {
                f2 = 0.0f;
            }
            xl3Var.f0[0].setTranslationY(f2 - (((xl3Var.L ? ul.M(81.0f) + 0.0f : 0.0f) + ul.M(48.0f)) * xl3Var.H3.e));
        }
        xl3Var.o5();
        xl3Var.D5(f);
        super.dispatchDraw(canvas);
        xl3Var.k3(canvas, i2);
        vb vbVar = xl3Var.L0;
        if (vbVar != null && vbVar.getVisibility() == 0) {
            float alpha = xl3Var.L0.getAlpha();
            vb vbVar2 = xl3Var.L0;
            if (alpha == 1.0f) {
                vbVar2.draw(canvas);
            } else if (vbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(xl3Var.L0.getLeft(), xl3Var.L0.getTop(), xl3Var.L0.getRight(), xl3Var.L0.getBottom(), (int) (xl3Var.L0.getAlpha() * 255.0f), 31);
                canvas.translate(xl3Var.L0.getLeft(), xl3Var.L0.getTop());
                xl3Var.L0.draw(canvas);
                canvas.restore();
            }
        }
        if (!xl3Var.X && xl3Var.a3 == 0) {
            ul.P(canvas, this, xl3Var.getThemedColor(svb.d6), xl3Var.m4, 1.0f);
        }
        xl3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.d0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        xl3 xl3Var = this.e0;
        if (view == xl3Var.L0) {
            return true;
        }
        wl3[] wl3VarArr = xl3Var.f0;
        if (view == wl3VarArr[0] || ((wl3VarArr.length > 1 && view == wl3VarArr[1]) || view == xl3Var.L1 || view == xl3Var.A0)) {
            canvas.save();
            if (view != xl3Var.L1 && view != xl3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = xl3Var.d4;
            if (f != 1.0f) {
                if (xl3Var.e4) {
                    canvas.translate((1.0f - xl3Var.d4) * ul.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = ez6.B(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - xl3Var.d4) * (-ul.M(4.0f)), 0.0f);
                    canvas.scale(B, B, 0.0f, (-getY()) + xl3Var.O + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) xl3Var).actionBar;
        if (view != aVar || xl3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (xl3Var.e4) {
            canvas.translate((1.0f - xl3Var.d4) * ul.M(40.0f) * (-1), 0.0f);
        } else {
            float B2 = ez6.B(1.0f, xl3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - xl3Var.d4) * (-ul.M(4.0f)), 0.0f);
            aVar2 = ((e) xl3Var).actionBar;
            canvas.scale(B2, B2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? ul.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hm hmVar = this.e0.F3;
        if (hmVar != null) {
            hmVar.a();
        }
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm hmVar = this.e0.F3;
        if (hmVar != null) {
            hmVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ll3 ll3Var;
        int actionMasked = motionEvent.getActionMasked();
        xl3 xl3Var = this.e0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) xl3Var).actionBar;
            if (aVar.C()) {
                xl3Var.a1 = true;
            }
        }
        return R() || ((ll3Var = xl3Var.A0) != null && ll3Var.Q) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xl3 xl3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        mk3 mk3Var;
        mk3 mk3Var2;
        a aVar2;
        a aVar3;
        ql3 ql3Var = this;
        int childCount = ql3Var.getChildCount();
        int J = ql3Var.J();
        int i11 = 0;
        ql3Var.setBottomClip(0);
        int measuredWidth = ql3Var.getMeasuredWidth();
        int measuredHeight = ql3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            xl3Var = ql3Var.e0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = ql3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & yt7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + ql3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != xl3Var.Y || childAt == xl3Var.a0 || childAt == (mk3Var2 = xl3Var.F0)) {
                            aVar = ((e) xl3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != xl3Var.Y && childAt != xl3Var.F0 && childAt != xl3Var.a0) {
                                i10 += ul.M(48.0f);
                            }
                            if (xl3Var.L && childAt == xl3Var.Y) {
                                i10 = ul.M(81.0f) + i10;
                            }
                            mk3Var = xl3Var.F0;
                            if (childAt == mk3Var && mk3Var.getPremiumHint() != null) {
                                xl3Var.F0.getPremiumHint().layout(i7, f10.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, xl3Var.F0.getPremiumHint().getMeasuredHeight() + f10.A(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == xl3Var.Y) {
                                i10 += ul.M(2.0f);
                            }
                        } else if (childAt == xl3Var.D0) {
                            i10 = -ul.M(xl3Var.a);
                        } else if (childAt instanceof hb3) {
                            aVar3 = ((e) xl3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof wl3) {
                            i10 = i11;
                        } else if (childAt == xl3Var.L1 || childAt == xl3Var.M1 || childAt == xl3Var.A0) {
                            aVar2 = ((e) xl3Var).actionBar;
                            i10 = ul.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (mk3Var2 != null && mk3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != xl3Var.Y) {
                    }
                    aVar = ((e) xl3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != xl3Var.Y) {
                        i10 += ul.M(48.0f);
                    }
                    if (xl3Var.L) {
                        i10 = ul.M(81.0f) + i10;
                    }
                    mk3Var = xl3Var.F0;
                    if (childAt == mk3Var) {
                        xl3Var.F0.getPremiumHint().layout(i7, f10.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, xl3Var.F0.getPremiumHint().getMeasuredHeight() + f10.A(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == xl3Var.Y) {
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
                if (childAt != xl3Var.Y) {
                }
                aVar = ((e) xl3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != xl3Var.Y) {
                }
                if (xl3Var.L) {
                }
                mk3Var = xl3Var.F0;
                if (childAt == mk3Var) {
                }
                if (childAt == xl3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            ql3Var = this;
        }
        el3 el3Var = xl3Var.D0;
        if (el3Var != null) {
            el3Var.setKeyboardHeight(J);
        }
        K();
        xl3Var.u5();
        xl3Var.o5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        xl3 xl3Var = this.e0;
        byte b = xl3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = xl3Var.n0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) xl3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? ul.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) xl3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) xl3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof hb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = ul.M(10.0f);
                        int M2 = ul.M(2.0f) + size3;
                        aVar4 = ((e) xl3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof wl3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = ul.M(2.0f) + size2;
                        if (xl3Var.H3.c()) {
                            if (xl3Var.x) {
                                M3 = ul.M(50.0f) + M3;
                            }
                            if (xl3Var.L) {
                                M3 = ul.M(81.0f) + M3;
                            }
                            M3 = ul.M(48.0f) + M3;
                        }
                        int i4 = M3 + xl3Var.Q;
                        if (xl3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = xl3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(ul.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        el3 el3Var = xl3Var.D0;
                        if (childAt == el3Var) {
                            el3Var.setTranslationY(xl3Var.J0);
                            xl3Var.D0.s0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(ul.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            xl3Var.b3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = ul.Q;
                            aVar3 = ((e) xl3Var).actionBar;
                            rect.set(0, (ul.M(b) + aVar3.getMeasuredHeight()) - ul.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            fk3 fk3Var = xl3Var.D1;
                            if (fk3Var == null || !fk3Var.U0(childAt)) {
                                if (childAt == xl3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = xl3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    xl3Var.H3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(ul.M(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!ul.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (ul.Q1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(320.0f), getPaddingTop() + (size2 - ul.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - ul.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.c0) {
            post(new pl3(this, (byte) 1));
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
        fp5 fp5Var;
        ll3 ll3Var;
        fp5 fp5Var2;
        fp5 fp5Var3;
        fp5 fp5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        tb2 tb2Var;
        xl3 xl3Var = this.e0;
        fp5Var = ((e) xl3Var).parentLayout;
        Object[] objArr = 0;
        if (fp5Var != null && (ll3Var = xl3Var.A0) != null && !ll3Var.n && !xl3Var.l2 && !xl3Var.H3.c()) {
            fp5Var2 = ((e) xl3Var).parentLayout;
            if (!((ActionBarLayout) fp5Var2).h()) {
                fp5Var3 = ((e) xl3Var).parentLayout;
                if (!((ActionBarLayout) fp5Var3).w()) {
                    fp5Var4 = ((e) xl3Var).parentLayout;
                    if (!((ActionBarLayout) fp5Var4).n && (motionEvent == null || xl3Var.o3 || (motionEvent.getY() > T() + U() && ((tb2Var = xl3Var.A1) == null || tb2Var.getVisibility() != 0 || motionEvent.getY() < xl3Var.A1.getY())))) {
                        if (xl3Var.T0 != 3) {
                            i = ((e) xl3Var).currentAccount;
                            if (fma.m(i) != 5) {
                                i2 = ((e) xl3Var).currentAccount;
                                if (fma.m(i2) == 2) {
                                    wl3 wl3Var = xl3Var.f0[0];
                                    if (wl3Var != null) {
                                        int i3 = wl3Var.d.h;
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
                            xl3Var.o3 = true;
                            this.U = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.V = x;
                            boolean z2 = xl3Var.k3;
                            wl3[] wl3VarArr = xl3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = xl3Var.f0[0].getTranslationX() + wl3VarArr[0].getMeasuredWidth();
                                wl3[] wl3VarArr2 = xl3Var.f0;
                                if (f3 < translationX) {
                                    xl3Var.l3 = wl3VarArr2[0].getTranslationX();
                                } else {
                                    wl3 wl3Var2 = wl3VarArr2[0];
                                    wl3 wl3Var3 = wl3VarArr2[1];
                                    wl3VarArr2[0] = wl3Var3;
                                    wl3VarArr2[1] = wl3Var2;
                                    xl3Var.k3 = false;
                                    xl3Var.l3 = wl3Var3.getTranslationX();
                                    xl3Var.A0.j(1.0f, xl3Var.f0[0].h);
                                    xl3Var.A0.j(xl3Var.l3 / r10[0].getMeasuredWidth(), xl3Var.f0[1].h);
                                    xl3Var.n5(true);
                                    xl3Var.f0[0].d.getClass();
                                    xl3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = xl3Var.f0[1].getTranslationX() + wl3VarArr[1].getMeasuredWidth();
                                wl3[] wl3VarArr3 = xl3Var.f0;
                                if (f3 < translationX2) {
                                    wl3 wl3Var4 = wl3VarArr3[0];
                                    wl3 wl3Var5 = wl3VarArr3[1];
                                    wl3VarArr3[0] = wl3Var5;
                                    wl3VarArr3[1] = wl3Var4;
                                    xl3Var.k3 = true;
                                    xl3Var.l3 = wl3Var5.getTranslationX();
                                    xl3Var.A0.j(1.0f, xl3Var.f0[0].h);
                                    xl3Var.A0.j((-xl3Var.l3) / r10[0].getMeasuredWidth(), xl3Var.f0[1].h);
                                    xl3Var.n5(true);
                                    xl3Var.f0[0].d.getClass();
                                    xl3Var.f0[1].d.getClass();
                                } else {
                                    xl3Var.l3 = wl3VarArr3[0].getTranslationX();
                                }
                            }
                            xl3Var.i3.removeAllListeners();
                            xl3Var.i3.cancel();
                            xl3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            xl3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !xl3Var.o3 && !xl3Var.p3 && xl3Var.A0.getVisibility() == 0) {
                            this.U = motionEvent.getPointerId(0);
                            xl3Var.p3 = true;
                            this.V = (int) motionEvent.getX();
                            this.W = (int) motionEvent.getY();
                            this.a0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.U) {
                            int x2 = (int) ((motionEvent.getX() - this.V) + xl3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.W);
                            if (xl3Var.o3 && (!xl3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    xl3Var.p3 = true;
                                    xl3Var.o3 = false;
                                    xl3Var.f0[0].setTranslationX(0.0f);
                                    xl3Var.f0[1].setTranslationX(xl3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    xl3Var.A0.j(0.0f, xl3Var.f0[1].h);
                                }
                            }
                            if (xl3Var.p3 && !xl3Var.o3) {
                                float b1 = ul.b1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.V);
                                if (Math.abs(x3) >= b1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (xl3Var.o3) {
                                xl3Var.f0[0].setTranslationX(x2);
                                boolean z3 = xl3Var.k3;
                                wl3[] wl3VarArr4 = xl3Var.f0;
                                if (z3) {
                                    wl3VarArr4[1].setTranslationX(wl3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    wl3VarArr4[1].setTranslationX(x2 - wl3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / xl3Var.f0[0].getMeasuredWidth();
                                wl3 wl3Var6 = xl3Var.f0[1];
                                if (wl3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    xl3Var.A0.n(xl3Var.f0[1].h);
                                    ul.f3(new pl3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                xl3Var.A0.j(abs2, wl3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.U && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.a0.computeCurrentVelocity(1000, xl3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.a0.getXVelocity();
                                f2 = this.a0.getYVelocity();
                                if (!xl3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (xl3Var.o3) {
                                float x4 = xl3Var.f0[0].getX();
                                xl3Var.i3 = new AnimatorSet();
                                if (xl3Var.f0[1].F) {
                                    xl3Var.m3 = true;
                                    z = true;
                                } else if (xl3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = xl3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        xl3Var.m3 = z;
                                    } else {
                                        wl3[] wl3VarArr5 = xl3Var.f0;
                                        if (z4) {
                                            z = wl3VarArr5[1].getX() > ((float) (xl3Var.f0[0].getMeasuredWidth() >> 1));
                                            xl3Var.m3 = z;
                                        } else {
                                            z = wl3VarArr5[0].getX() < ((float) (xl3Var.f0[0].getMeasuredWidth() >> 1));
                                            xl3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) xl3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    xl3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = xl3Var.k3;
                                    AnimatorSet animatorSet = xl3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(xl3Var.f0[0], (Property<wl3, Float>) property, 0.0f), ObjectAnimator.ofFloat(xl3Var.f0[1], (Property<wl3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(xl3Var.f0[0], (Property<wl3, Float>) property, 0.0f), ObjectAnimator.ofFloat(xl3Var.f0[1], (Property<wl3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = xl3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    xl3Var.F5(xl3Var.f0[1].h, true);
                                    boolean z6 = xl3Var.k3;
                                    AnimatorSet animatorSet2 = xl3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xl3Var.f0[0], (Property<wl3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(xl3Var.f0[1], (Property<wl3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xl3Var.f0[0], (Property<wl3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(xl3Var.f0[1], (Property<wl3, Float>) property, 0.0f));
                                    }
                                }
                                xl3Var.i3.setInterpolator(xl3.H4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (ul.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                xl3Var.i3.setDuration(Math.max(yt7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                xl3Var.i3.addListener(new ji2(this, (byte) 11));
                                xl3Var.i3.start();
                                xl3Var.j3 = true;
                                xl3Var.o3 = false;
                            } else {
                                xl3Var.p3 = false;
                                aVar = ((e) xl3Var).actionBar;
                                aVar.setEnabled(true);
                                xl3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.a0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.a0 = null;
                            }
                        }
                        return xl3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        xl3 xl3Var = this.e0;
        if (xl3Var.p3 && !xl3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
