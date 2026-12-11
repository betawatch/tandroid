// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bh8 extends bva {
    public int T;
    public boolean U;
    public boolean V;
    public int W;
    public int a0;
    public VelocityTracker b0;
    public boolean c0;
    public final /* synthetic */ dh8 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh8(dh8 dh8Var, Context context) {
        super(context, null);
        this.d0 = dh8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        dh8 dh8Var = this.d0;
        ch8[] ch8VarArr = dh8Var.n;
        if (!dh8Var.s) {
            return false;
        }
        if (!dh8Var.x) {
            if (Math.abs(ch8VarArr[1].getTranslationX()) < 1.0f) {
                ch8VarArr[0].setTranslationX(r1.getMeasuredWidth() * (dh8Var.w ? -1 : 1));
                ch8VarArr[1].setTranslationX(0.0f);
                animatorSet = dh8Var.r;
                if (animatorSet != null) {
                }
                dh8Var.s = false;
            }
            return dh8Var.s;
        }
        if (Math.abs(ch8VarArr[0].getTranslationX()) < 1.0f) {
            ch8VarArr[0].setTranslationX(0.0f);
            ch8VarArr[1].setTranslationX(ch8VarArr[0].getMeasuredWidth() * (dh8Var.w ? 1 : -1));
            animatorSet = dh8Var.r;
            if (animatorSet != null) {
                animatorSet.cancel();
                dh8Var.r = null;
            }
            dh8Var.s = false;
        }
        return dh8Var.s;
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        a aVar;
        dh8 dh8Var = this.d0;
        ch8[] ch8VarArr = dh8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = dh8Var.h;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.V = false;
        this.U = true;
        this.W = (int) motionEvent.getX();
        aVar = ((e) dh8Var).actionBar;
        aVar.setEnabled(false);
        dh8Var.h.setEnabled(false);
        ch8 ch8Var = ch8VarArr[1];
        ch8Var.e = i;
        ch8Var.setVisibility(0);
        dh8Var.w = z;
        dh8Var.p0(true);
        if (z) {
            ch8VarArr[1].setTranslationX(ch8VarArr[0].getMeasuredWidth());
            return true;
        }
        ch8VarArr[1].setTranslationX(-ch8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        dh8 dh8Var = this.d0;
        aVar = ((e) dh8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) dh8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, jwb.j0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        dh8 dh8Var = this.d0;
        Paint paint = dh8Var.f;
        paint.setColor(jwb.x0(null, jwb.a7, false));
        aVar = ((e) dh8Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) dh8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + measuredHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return R() || this.d0.h.I || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        vw3 vw3Var;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int M = am.M(20.0f);
        dh8 dh8Var = this.d0;
        int emojiPadding = (M < 0 || am.E || am.R1()) ? 0 : dh8Var.d.getEmojiPadding();
        setBottomClip(emojiPadding);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                int i12 = layoutParams.gravity;
                if (i12 == -1) {
                    i12 = 51;
                }
                int i13 = i12 & ru7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = ah4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        vw3Var = dh8Var.d;
                        if (vw3Var != null && vw3Var.n(childAt)) {
                            if (am.R1()) {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - emojiPadding) - i2) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    vw3Var = dh8Var.d;
                    if (vw3Var != null) {
                        if (am.R1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = ((i3 - i) - measuredWidth) - layoutParams.rightMargin;
                    i6 = getPaddingRight();
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                vw3Var = dh8Var.d;
                if (vw3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0073 A[EDGE_INSN: B:18:0x0073->B:19:0x0073 BREAK  A[LOOP:0: B:7:0x004d->B:15:0x0070], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0052  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        a aVar;
        int i3;
        a aVar2;
        int i4;
        ch8[] ch8VarArr;
        int childCount;
        int i5;
        a aVar3;
        ye9 ye9Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        dh8 dh8Var = this.d0;
        aVar = ((e) dh8Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        if (am.M(20.0f) < 0) {
            this.c0 = true;
            dh8Var.d.k();
            this.c0 = false;
        } else if (!am.E) {
            size2 -= dh8Var.d.getEmojiPadding();
            i3 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
            aVar2 = ((e) dh8Var).actionBar;
            int measuredHeight = aVar2.getMeasuredHeight();
            this.c0 = true;
            i4 = 0;
            while (true) {
                ch8VarArr = dh8Var.n;
                if (i4 < ch8VarArr.length) {
                    break;
                }
                ch8 ch8Var = ch8VarArr[i4];
                if (ch8Var != null && (ye9Var = ch8Var.d) != null) {
                    ye9Var.setPadding(am.M(4.0f), am.M(4.0f) + measuredHeight, am.M(4.0f), am.M(4.0f));
                }
                i4++;
            }
            this.c0 = false;
            childCount = getChildCount();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8) {
                    aVar3 = ((e) dh8Var).actionBar;
                    if (childAt != aVar3) {
                        vw3 vw3Var = dh8Var.d;
                        if (vw3Var == null || !vw3Var.n(childAt)) {
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                        } else if (!am.E && !am.R1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (am.R1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(am.M(am.R1() ? 200.0f : 320.0f), getPaddingTop() + (size2 - am.m)), TLObject.FLAG_30));
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - am.m), TLObject.FLAG_30));
                        }
                    }
                }
            }
        }
        i3 = i2;
        aVar2 = ((e) dh8Var).actionBar;
        int measuredHeight2 = aVar2.getMeasuredHeight();
        this.c0 = true;
        i4 = 0;
        while (true) {
            ch8VarArr = dh8Var.n;
            if (i4 < ch8VarArr.length) {
            }
            i4++;
        }
        this.c0 = false;
        childCount = getChildCount();
        while (i5 < childCount) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        iq5 iq5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        dh8 dh8Var = this.d0;
        ch8[] ch8VarArr = dh8Var.n;
        iq5Var = ((e) dh8Var).parentLayout;
        if (((ActionBarLayout) iq5Var).h() || R()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.b0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.b0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.U && !this.V) {
            this.T = motionEvent.getPointerId(0);
            this.V = true;
            this.W = (int) motionEvent.getX();
            this.a0 = (int) motionEvent.getY();
            this.b0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.T) {
            int x = (int) (motionEvent.getX() - this.W);
            int abs = Math.abs(((int) motionEvent.getY()) - this.a0);
            if (this.U && (!dh8Var.w ? x < 0 : x > 0)) {
                if (!S(motionEvent, x < 0)) {
                    this.V = true;
                    this.U = false;
                    ch8VarArr[0].setTranslationX(0.0f);
                    ch8VarArr[1].setTranslationX(dh8Var.w ? ch8VarArr[0].getMeasuredWidth() : -ch8VarArr[0].getMeasuredWidth());
                    dh8Var.h.j(0.0f, ch8VarArr[1].e);
                }
            }
            if (!this.V || this.U) {
                if (this.U) {
                    ch8VarArr[0].setTranslationX(x);
                    if (dh8Var.w) {
                        ch8VarArr[1].setTranslationX(ch8VarArr[0].getMeasuredWidth() + x);
                    } else {
                        ch8VarArr[1].setTranslationX(x - ch8VarArr[0].getMeasuredWidth());
                    }
                    dh8Var.h.j(Math.abs(x) / ch8VarArr[0].getMeasuredWidth(), ch8VarArr[1].e);
                }
            } else if (Math.abs(x) >= am.c1(true, 0.3f) && Math.abs(x) > abs) {
                S(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.T && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.b0.computeCurrentVelocity(1000, dh8Var.y);
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.b0.getXVelocity();
                f2 = this.b0.getYVelocity();
                if (!this.U && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    S(motionEvent, f < 0.0f);
                }
            }
            if (this.U) {
                float x2 = ch8VarArr[0].getX();
                dh8Var.r = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) ch8VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                dh8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = dh8Var.w;
                    AnimatorSet animatorSet = dh8Var.r;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ch8VarArr[0], (Property<ch8, Float>) property, 0.0f), ObjectAnimator.ofFloat(ch8VarArr[1], (Property<ch8, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ch8VarArr[0], (Property<ch8, Float>) property, 0.0f), ObjectAnimator.ofFloat(ch8VarArr[1], (Property<ch8, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = ch8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = dh8Var.w;
                    AnimatorSet animatorSet2 = dh8Var.r;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ch8VarArr[0], (Property<ch8, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(ch8VarArr[1], (Property<ch8, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ch8VarArr[0], (Property<ch8, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(ch8VarArr[1], (Property<ch8, Float>) property, 0.0f));
                    }
                }
                dh8Var.r.setInterpolator(dh8.E);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (am.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                dh8Var.r.setDuration(Math.max(ru7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                dh8Var.r.addListener(new j48(this, (byte) 10));
                dh8Var.r.start();
                dh8Var.s = true;
                this.U = false;
            } else {
                this.V = false;
                aVar = ((e) dh8Var).actionBar;
                aVar.setEnabled(true);
                dh8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.b0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.b0 = null;
            }
        }
        return this.U;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }
}
