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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ul3 extends hva {
    public final Paint T;
    public int U;
    public int V;
    public int W;
    public VelocityTracker a0;
    public final Rect b0;
    public boolean c0;
    public final bl2 d0;
    public final /* synthetic */ bm3 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul3(bm3 bm3Var, Context context) {
        super(context, null);
        this.e0 = bm3Var;
        this.T = new Paint(1);
        this.b0 = new Rect();
        this.d0 = new bl2(new xu9(this, (byte) 27));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        bm3 bm3Var = this.e0;
        if (!bm3Var.j3) {
            return false;
        }
        boolean z = bm3Var.m3;
        am3[] am3VarArr = bm3Var.f0;
        if (!z) {
            if (Math.abs(am3VarArr[1].getTranslationX()) < 1.0f) {
                bm3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (bm3Var.k3 ? -1 : 1));
                bm3Var.f0[1].setTranslationX(0.0f);
                bm3Var.j5(true);
                animatorSet = bm3Var.i3;
                if (animatorSet != null) {
                }
                bm3Var.j3 = false;
            }
            return bm3Var.j3;
        }
        if (Math.abs(am3VarArr[0].getTranslationX()) < 1.0f) {
            bm3Var.f0[0].setTranslationX(0.0f);
            bm3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (bm3Var.k3 ? 1 : -1));
            bm3Var.j5(true);
            animatorSet = bm3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                bm3Var.i3 = null;
            }
            bm3Var.j3 = false;
        }
        return bm3Var.j3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.b() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r0 = dv7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r0 = dv7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (nwb.I.o() == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Canvas canvas, float f, Rect rect, Paint paint) {
        int i;
        iwb iwbVar;
        iwb iwbVar2;
        int i2;
        iwb iwbVar3;
        if (bna.f()) {
            bm3 bm3Var = this.e0;
            if (bm3Var.s4 != null) {
                i = ((e) bm3Var).currentAccount;
                iwbVar = ((e) bm3Var).resourceProvider;
                if (v2e.d(i, iwbVar)) {
                    iwbVar2 = ((e) bm3Var).resourceProvider;
                    if (iwbVar2 != null) {
                        iwbVar3 = ((e) bm3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    bm3Var.s4.J(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
        bm3 bm3Var = this.e0;
        aVar = ((e) bm3Var).actionBar;
        float height = aVar.getHeight();
        tk3 tk3Var = bm3Var.H3;
        float f = (tk3Var == null || !tk3Var.c()) ? 0.0f : bm3Var.H3.e;
        if (bm3Var.L) {
            height = bh4.A(1.0f, bm3Var.w3, (1.0f - f) * (1.0f - bm3Var.z1) * bm.M(81.0f), height);
        }
        return (int) bh4.A(1.0f, f, (1.0f - bm3Var.z1) * (1.0f - bm3Var.w3) * bm.M(48.0f), height + bm3Var.U);
    }

    public final int U() {
        bm3 bm3Var = this.e0;
        float f = bm3Var.O;
        tk3 tk3Var = bm3Var.H3;
        return (int) bh4.A(1.0f, bm3Var.z1, bh4.z(1.0f, (tk3Var == null || !tk3Var.c()) ? 0.0f : bm3Var.H3.e, 1.0f - bm3Var.w3, f), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        a aVar;
        bm3 bm3Var = this.e0;
        pl3 pl3Var = bm3Var.A0;
        int i = pl3Var.l0.get(pl3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        bm3Var.p3 = false;
        bm3Var.o3 = true;
        this.V = (int) (motionEvent.getX() + bm3Var.l3);
        aVar = ((e) bm3Var).actionBar;
        aVar.setEnabled(false);
        bm3Var.A0.setEnabled(false);
        am3 am3Var = bm3Var.f0[1];
        am3Var.h = i;
        am3Var.setVisibility(0);
        bm3Var.k3 = z;
        bm3Var.j5(false);
        bm3Var.n5(true);
        am3[] am3VarArr = bm3Var.f0;
        if (z) {
            am3VarArr[1].setTranslationX(am3VarArr[0].getMeasuredWidth());
            return true;
        }
        am3VarArr[1].setTranslationX(-am3VarArr[0].getMeasuredWidth());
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
        ol3 ol3Var;
        a aVar;
        tk3 tk3Var;
        bm3 bm3Var = this.e0;
        Paint paint = bm3Var.h1;
        y35Var = ((e) bm3Var).glassEngine;
        y35Var.g();
        if (bm3Var.R && (((tk3Var = bm3Var.H3) == null || !tk3Var.c()) && bm3Var.w3 == 0.0f)) {
            bm3Var.R = false;
            int i = (bm3Var.x3() && bm3Var.f0[0].s == 0) ? 1 : 0;
            xl3 xl3Var = bm3Var.f0[0].a;
            boolean z3 = bm3Var.S;
            if (z3) {
                if (!bm3Var.d1) {
                    if (i == 0) {
                        bm3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        ig9 M = xl3Var.M(0, false);
                        if (M == null) {
                            bm3Var.S = false;
                        } else {
                            View view = M.a;
                            if (view.getBottom() <= xl3Var.getPaddingTop() - bm.M(81.0f)) {
                                bm3Var.S = false;
                            } else if (view.getTop() >= xl3Var.getPaddingTop()) {
                                bm3Var.S = false;
                            }
                        }
                        if (bm3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            ig9 M2 = xl3Var.M(i, false);
            if (M2 != null) {
                float paddingTop = xl3Var.getPaddingTop() - M2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f3 = -paddingTop;
                    float f4 = -bm3Var.p3();
                    if (f3 < f4) {
                        f3 = f4;
                    } else if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    bm3Var.W4(f3);
                } else {
                    bm3Var.W4(0.0f);
                }
            } else {
                bm3Var.W4(-bm3Var.p3());
            }
        }
        int T = T();
        z = ((e) bm3Var).inPreviewMode;
        int U = z ? bm.m : U();
        int i2 = T + U;
        bm3Var.H3.setCurrentTop(i2);
        boolean z4 = bm3Var.u3;
        Paint paint2 = this.T;
        Rect rect = this.b0;
        if (z4) {
            float f5 = bm3Var.z1;
            if (f5 == 1.0f) {
                paint2.setColor(bm3Var.getThemedColor(nwb.d6));
            } else if (f5 == 0.0f && (ol3Var = bm3Var.Y) != null) {
                ol3Var.setTranslationY(bm3Var.t3() + bm3Var.O);
            }
            rect.set(0, U, getMeasuredWidth(), i2 - bm.M(bm3Var.z1 * 2.0f));
            float f6 = bm3Var.z1;
            if (f6 < 0.0f) {
                if (f6 == 1.0f) {
                    paint = paint2;
                }
                S(canvas, 0.0f, rect, paint);
            }
            float f7 = bm3Var.z1;
            if (f7 > 0.0f && f7 < 1.0f) {
                paint2.setColor(bm3Var.getThemedColor(nwb.d6));
                if (!bm3Var.s3 && bm3Var.t3) {
                    rect.set(0, U, getMeasuredWidth(), i2 - bm.M(bm3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                }
                ol3 ol3Var2 = bm3Var.Y;
                if (ol3Var2 != null) {
                    aVar = ((e) bm3Var).actionBar;
                    int height = aVar.getHeight();
                    ol3Var2.setTranslationY(bm3Var.t3() + (i2 - (height + (bm3Var.A0 != null ? r10.getMeasuredHeight() : 0))));
                }
            }
        } else {
            z2 = ((e) bm3Var).inPreviewMode;
            if (!z2) {
                if (bm3Var.w3 > 0.0f) {
                    paint2.setColor(bm3Var.getThemedColor(nwb.d6));
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - bm.M(bm3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint2);
                } else {
                    rect.set(0, Math.max(0, U), getMeasuredWidth(), i2 - bm.M(bm3Var.z1 * 2.0f));
                    S(canvas, 0.0f, rect, paint);
                }
            }
        }
        bm3Var.z3 = 0.0f;
        bm3Var.y3 = 0.0f;
        float min = 0.0f - Math.min((bm.M(48.0f) + bm.M(bm3Var.L ? 81.0f : 0.0f)) + bm3Var.O, bm3Var.w3 * (bm.M(48.0f) + bm.M(bm3Var.L ? 81.0f : 0.0f)));
        bm3Var.z3 = min;
        bm3Var.y3 = min;
        tk3 tk3Var2 = bm3Var.H3;
        if (tk3Var2 == null || !tk3Var2.c()) {
            ol3 ol3Var3 = bm3Var.Y;
            if (ol3Var3 != null) {
                ol3Var3.setTranslationY(bm.U1(((bm3Var.O + bm3Var.z3) + bm3Var.U) - bm.M(4.0f), -bm.M((bm3Var.L ? 81 : 0) + 48), bm3Var.z1));
            }
            f = 1.0f;
        } else {
            float f8 = bm3Var.H3.e;
            float p3 = bm3Var.z3 - ((bm3Var.p3() + bm3Var.O) * f8);
            bm3Var.z3 = p3;
            bm3Var.y3 = p3;
            f = bm3Var.H0 ? 1.0f - Utilities.i(f8 / 0.5f, 1.0f, 0.0f) : 1.0f;
            pl3 pl3Var = bm3Var.A0;
            if (pl3Var != null && pl3Var.getVisibility() == 0) {
                bm3Var.z3 -= (1.0f - bm3Var.r.e) * bm3Var.A0.getMeasuredHeight();
            }
            ol3 ol3Var4 = bm3Var.Y;
            if (ol3Var4 != null) {
                ol3Var4.setTranslationY(bm3Var.t3() + bm.U1(bm3Var.O + bm3Var.z3, -bm.M(bm3Var.L ? 81.0f : 0.0f), f8));
            }
            if (bm3Var.E) {
                float f9 = bm3Var.F ? 0.0f : bm3Var.O;
                f2 = -bm.U1(-f9, f9, bm3Var.H3.e);
            } else {
                f2 = 0.0f;
            }
            bm3Var.f0[0].setTranslationY(f2 - (((bm3Var.L ? bm.M(81.0f) + 0.0f : 0.0f) + bm.M(48.0f)) * bm3Var.H3.e));
        }
        bm3Var.o5();
        bm3Var.D5(f);
        super.dispatchDraw(canvas);
        bm3Var.k3(canvas, i2);
        wb wbVar = bm3Var.L0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            float alpha = bm3Var.L0.getAlpha();
            wb wbVar2 = bm3Var.L0;
            if (alpha == 1.0f) {
                wbVar2.draw(canvas);
            } else if (wbVar2.getAlpha() != 0.0f) {
                canvas.saveLayerAlpha(bm3Var.L0.getLeft(), bm3Var.L0.getTop(), bm3Var.L0.getRight(), bm3Var.L0.getBottom(), (int) (bm3Var.L0.getAlpha() * 255.0f), 31);
                canvas.translate(bm3Var.L0.getLeft(), bm3Var.L0.getTop());
                bm3Var.L0.draw(canvas);
                canvas.restore();
            }
        }
        if (!bm3Var.X && bm3Var.a3 == 0) {
            bm.P(canvas, this, bm3Var.getThemedColor(nwb.d6), bm3Var.m4, 1.0f);
        }
        bm3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.d0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        bm3 bm3Var = this.e0;
        if (view == bm3Var.L0) {
            return true;
        }
        am3[] am3VarArr = bm3Var.f0;
        if (view == am3VarArr[0] || ((am3VarArr.length > 1 && view == am3VarArr[1]) || view == bm3Var.L1 || view == bm3Var.A0)) {
            canvas.save();
            if (view != bm3Var.L1 && view != bm3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = bm3Var.d4;
            if (f != 1.0f) {
                if (bm3Var.e4) {
                    canvas.translate((1.0f - bm3Var.d4) * bm.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = j07.B(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - bm3Var.d4) * (-bm.M(4.0f)), 0.0f);
                    canvas.scale(B, B, 0.0f, (-getY()) + bm3Var.O + T());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) bm3Var).actionBar;
        if (view != aVar || bm3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (bm3Var.e4) {
            canvas.translate((1.0f - bm3Var.d4) * bm.M(40.0f) * (-1), 0.0f);
        } else {
            float B2 = j07.B(1.0f, bm3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - bm3Var.d4) * (-bm.M(4.0f)), 0.0f);
            aVar2 = ((e) bm3Var).actionBar;
            canvas.scale(B2, B2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? bm.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        om omVar = this.e0.F3;
        if (omVar != null) {
            omVar.a();
        }
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        om omVar = this.e0.F3;
        if (omVar != null) {
            omVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        pl3 pl3Var;
        int actionMasked = motionEvent.getActionMasked();
        bm3 bm3Var = this.e0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) bm3Var).actionBar;
            if (aVar.C()) {
                bm3Var.a1 = true;
            }
        }
        return R() || ((pl3Var = bm3Var.A0) != null && pl3Var.Q) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bm3 bm3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        qk3 qk3Var;
        qk3 qk3Var2;
        a aVar2;
        a aVar3;
        ul3 ul3Var = this;
        int childCount = ul3Var.getChildCount();
        int J = ul3Var.J();
        int i11 = 0;
        ul3Var.setBottomClip(0);
        int measuredWidth = ul3Var.getMeasuredWidth();
        int measuredHeight = ul3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            bm3Var = ul3Var.e0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = ul3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & dv7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + ul3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != bm3Var.Y || childAt == bm3Var.a0 || childAt == (qk3Var2 = bm3Var.F0)) {
                            aVar = ((e) bm3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != bm3Var.Y && childAt != bm3Var.F0 && childAt != bm3Var.a0) {
                                i10 += bm.M(48.0f);
                            }
                            if (bm3Var.L && childAt == bm3Var.Y) {
                                i10 = bm.M(81.0f) + i10;
                            }
                            qk3Var = bm3Var.F0;
                            if (childAt == qk3Var && qk3Var.getPremiumHint() != null) {
                                bm3Var.F0.getPremiumHint().layout(i7, k10.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, bm3Var.F0.getPremiumHint().getMeasuredHeight() + k10.A(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == bm3Var.Y) {
                                i10 += bm.M(2.0f);
                            }
                        } else if (childAt == bm3Var.D0) {
                            i10 = -bm.M(bm3Var.a);
                        } else if (childAt instanceof mb3) {
                            aVar3 = ((e) bm3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof am3) {
                            i10 = i11;
                        } else if (childAt == bm3Var.L1 || childAt == bm3Var.M1 || childAt == bm3Var.A0) {
                            aVar2 = ((e) bm3Var).actionBar;
                            i10 = bm.M(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (qk3Var2 != null && qk3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != bm3Var.Y) {
                    }
                    aVar = ((e) bm3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != bm3Var.Y) {
                        i10 += bm.M(48.0f);
                    }
                    if (bm3Var.L) {
                        i10 = bm.M(81.0f) + i10;
                    }
                    qk3Var = bm3Var.F0;
                    if (childAt == qk3Var) {
                        bm3Var.F0.getPremiumHint().layout(i7, k10.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, bm3Var.F0.getPremiumHint().getMeasuredHeight() + k10.A(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == bm3Var.Y) {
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
                if (childAt != bm3Var.Y) {
                }
                aVar = ((e) bm3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != bm3Var.Y) {
                }
                if (bm3Var.L) {
                }
                qk3Var = bm3Var.F0;
                if (childAt == qk3Var) {
                }
                if (childAt == bm3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            ul3Var = this;
        }
        il3 il3Var = bm3Var.D0;
        if (il3Var != null) {
            il3Var.setKeyboardHeight(J);
        }
        K();
        bm3Var.u5();
        bm3Var.o5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        bm3 bm3Var = this.e0;
        byte b = bm3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        t7 t7Var = bm3Var.n0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) bm3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? bm.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) bm3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) bm3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof mb3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = bm.M(10.0f);
                        int M2 = bm.M(2.0f) + size3;
                        aVar4 = ((e) bm3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof am3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int M3 = bm.M(2.0f) + size2;
                        if (bm3Var.H3.c()) {
                            if (bm3Var.x) {
                                M3 = bm.M(50.0f) + M3;
                            }
                            if (bm3Var.L) {
                                M3 = bm.M(81.0f) + M3;
                            }
                            M3 = bm.M(48.0f) + M3;
                        }
                        int i4 = M3 + bm3Var.Q;
                        if (bm3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = bm3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        il3 il3Var = bm3Var.D0;
                        if (childAt == il3Var) {
                            il3Var.setTranslationY(bm3Var.J0);
                            bm3Var.D0.s0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(bm.M(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            bm3Var.b3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = bm.Q;
                            aVar3 = ((e) bm3Var).actionBar;
                            rect.set(0, (bm.M(b) + aVar3.getMeasuredHeight()) - bm.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            jk3 jk3Var = bm3Var.D1;
                            if (jk3Var == null || !jk3Var.U0(childAt)) {
                                if (childAt == bm3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = bm3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    bm3Var.H3.setTransitionPaddingBottom(i6);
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
        if (z != this.c0) {
            post(new tl3(this, (byte) 1));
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
        jq5 jq5Var;
        pl3 pl3Var;
        jq5 jq5Var2;
        jq5 jq5Var3;
        jq5 jq5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        yb2 yb2Var;
        bm3 bm3Var = this.e0;
        jq5Var = ((e) bm3Var).parentLayout;
        Object[] objArr = 0;
        if (jq5Var != null && (pl3Var = bm3Var.A0) != null && !pl3Var.n && !bm3Var.l2 && !bm3Var.H3.c()) {
            jq5Var2 = ((e) bm3Var).parentLayout;
            if (!((ActionBarLayout) jq5Var2).h()) {
                jq5Var3 = ((e) bm3Var).parentLayout;
                if (!((ActionBarLayout) jq5Var3).w()) {
                    jq5Var4 = ((e) bm3Var).parentLayout;
                    if (!((ActionBarLayout) jq5Var4).n && (motionEvent == null || bm3Var.o3 || (motionEvent.getY() > T() + U() && ((yb2Var = bm3Var.A1) == null || yb2Var.getVisibility() != 0 || motionEvent.getY() < bm3Var.A1.getY())))) {
                        if (bm3Var.T0 != 3) {
                            i = ((e) bm3Var).currentAccount;
                            if (bna.m(i) != 5) {
                                i2 = ((e) bm3Var).currentAccount;
                                if (bna.m(i2) == 2) {
                                    am3 am3Var = bm3Var.f0[0];
                                    if (am3Var != null) {
                                        int i3 = am3Var.d.h;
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
                            bm3Var.o3 = true;
                            this.U = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.V = x;
                            boolean z2 = bm3Var.k3;
                            am3[] am3VarArr = bm3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = bm3Var.f0[0].getTranslationX() + am3VarArr[0].getMeasuredWidth();
                                am3[] am3VarArr2 = bm3Var.f0;
                                if (f3 < translationX) {
                                    bm3Var.l3 = am3VarArr2[0].getTranslationX();
                                } else {
                                    am3 am3Var2 = am3VarArr2[0];
                                    am3 am3Var3 = am3VarArr2[1];
                                    am3VarArr2[0] = am3Var3;
                                    am3VarArr2[1] = am3Var2;
                                    bm3Var.k3 = false;
                                    bm3Var.l3 = am3Var3.getTranslationX();
                                    bm3Var.A0.j(1.0f, bm3Var.f0[0].h);
                                    bm3Var.A0.j(bm3Var.l3 / r10[0].getMeasuredWidth(), bm3Var.f0[1].h);
                                    bm3Var.n5(true);
                                    bm3Var.f0[0].d.getClass();
                                    bm3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = bm3Var.f0[1].getTranslationX() + am3VarArr[1].getMeasuredWidth();
                                am3[] am3VarArr3 = bm3Var.f0;
                                if (f3 < translationX2) {
                                    am3 am3Var4 = am3VarArr3[0];
                                    am3 am3Var5 = am3VarArr3[1];
                                    am3VarArr3[0] = am3Var5;
                                    am3VarArr3[1] = am3Var4;
                                    bm3Var.k3 = true;
                                    bm3Var.l3 = am3Var5.getTranslationX();
                                    bm3Var.A0.j(1.0f, bm3Var.f0[0].h);
                                    bm3Var.A0.j((-bm3Var.l3) / r10[0].getMeasuredWidth(), bm3Var.f0[1].h);
                                    bm3Var.n5(true);
                                    bm3Var.f0[0].d.getClass();
                                    bm3Var.f0[1].d.getClass();
                                } else {
                                    bm3Var.l3 = am3VarArr3[0].getTranslationX();
                                }
                            }
                            bm3Var.i3.removeAllListeners();
                            bm3Var.i3.cancel();
                            bm3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            bm3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !bm3Var.o3 && !bm3Var.p3 && bm3Var.A0.getVisibility() == 0) {
                            this.U = motionEvent.getPointerId(0);
                            bm3Var.p3 = true;
                            this.V = (int) motionEvent.getX();
                            this.W = (int) motionEvent.getY();
                            this.a0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.U) {
                            int x2 = (int) ((motionEvent.getX() - this.V) + bm3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.W);
                            if (bm3Var.o3 && (!bm3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!V(motionEvent, x2 < 0)) {
                                    bm3Var.p3 = true;
                                    bm3Var.o3 = false;
                                    bm3Var.f0[0].setTranslationX(0.0f);
                                    bm3Var.f0[1].setTranslationX(bm3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    bm3Var.A0.j(0.0f, bm3Var.f0[1].h);
                                }
                            }
                            if (bm3Var.p3 && !bm3Var.o3) {
                                float c1 = bm.c1(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.V);
                                if (Math.abs(x3) >= c1 && Math.abs(x3) > abs) {
                                    V(motionEvent, x2 < 0);
                                }
                            } else if (bm3Var.o3) {
                                bm3Var.f0[0].setTranslationX(x2);
                                boolean z3 = bm3Var.k3;
                                am3[] am3VarArr4 = bm3Var.f0;
                                if (z3) {
                                    am3VarArr4[1].setTranslationX(am3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    am3VarArr4[1].setTranslationX(x2 - am3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / bm3Var.f0[0].getMeasuredWidth();
                                am3 am3Var6 = bm3Var.f0[1];
                                if (am3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    bm3Var.A0.n(bm3Var.f0[1].h);
                                    bm.g3(new tl3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                bm3Var.A0.j(abs2, am3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.U && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.a0.computeCurrentVelocity(1000, bm3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.a0.getXVelocity();
                                f2 = this.a0.getYVelocity();
                                if (!bm3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    V(motionEvent, f < 0.0f);
                                }
                            }
                            if (bm3Var.o3) {
                                float x4 = bm3Var.f0[0].getX();
                                bm3Var.i3 = new AnimatorSet();
                                if (bm3Var.f0[1].F) {
                                    bm3Var.m3 = true;
                                    z = true;
                                } else if (bm3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = bm3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        bm3Var.m3 = z;
                                    } else {
                                        am3[] am3VarArr5 = bm3Var.f0;
                                        if (z4) {
                                            z = am3VarArr5[1].getX() > ((float) (bm3Var.f0[0].getMeasuredWidth() >> 1));
                                            bm3Var.m3 = z;
                                        } else {
                                            z = am3VarArr5[0].getX() < ((float) (bm3Var.f0[0].getMeasuredWidth() >> 1));
                                            bm3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) bm3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    bm3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = bm3Var.k3;
                                    AnimatorSet animatorSet = bm3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(bm3Var.f0[0], (Property<am3, Float>) property, 0.0f), ObjectAnimator.ofFloat(bm3Var.f0[1], (Property<am3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(bm3Var.f0[0], (Property<am3, Float>) property, 0.0f), ObjectAnimator.ofFloat(bm3Var.f0[1], (Property<am3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = bm3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    bm3Var.F5(bm3Var.f0[1].h, true);
                                    boolean z6 = bm3Var.k3;
                                    AnimatorSet animatorSet2 = bm3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(bm3Var.f0[0], (Property<am3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(bm3Var.f0[1], (Property<am3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(bm3Var.f0[0], (Property<am3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(bm3Var.f0[1], (Property<am3, Float>) property, 0.0f));
                                    }
                                }
                                bm3Var.i3.setInterpolator(bm3.H4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                bm3Var.i3.setDuration(Math.max(dv7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                bm3Var.i3.addListener(new ni2(this, (byte) 11));
                                bm3Var.i3.start();
                                bm3Var.j3 = true;
                                bm3Var.o3 = false;
                            } else {
                                bm3Var.p3 = false;
                                aVar = ((e) bm3Var).actionBar;
                                aVar.setEnabled(true);
                                bm3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.a0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.a0 = null;
                            }
                        }
                        return bm3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        bm3 bm3Var = this.e0;
        if (bm3Var.p3 && !bm3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
