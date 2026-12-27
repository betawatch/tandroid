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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hq8 extends b6b {
    public int a0;
    public boolean b0;
    public boolean c0;
    public int d0;
    public int e0;
    public VelocityTracker f0;
    public boolean g0;
    public final /* synthetic */ jq8 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq8(jq8 jq8Var, Context context) {
        super(context, null);
        this.h0 = jq8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        jq8 jq8Var = this.h0;
        iq8[] iq8VarArr = jq8Var.n;
        if (!jq8Var.s) {
            return false;
        }
        if (!jq8Var.x) {
            if (Math.abs(iq8VarArr[1].getTranslationX()) < 1.0f) {
                iq8VarArr[0].setTranslationX(r1.getMeasuredWidth() * (jq8Var.w ? -1 : 1));
                iq8VarArr[1].setTranslationX(0.0f);
                animatorSet = jq8Var.r;
                if (animatorSet != null) {
                }
                jq8Var.s = false;
            }
            return jq8Var.s;
        }
        if (Math.abs(iq8VarArr[0].getTranslationX()) < 1.0f) {
            iq8VarArr[0].setTranslationX(0.0f);
            iq8VarArr[1].setTranslationX(iq8VarArr[0].getMeasuredWidth() * (jq8Var.w ? 1 : -1));
            animatorSet = jq8Var.r;
            if (animatorSet != null) {
                animatorSet.cancel();
                jq8Var.r = null;
            }
            jq8Var.s = false;
        }
        return jq8Var.s;
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        a aVar;
        jq8 jq8Var = this.h0;
        iq8[] iq8VarArr = jq8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = jq8Var.h;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c0 = false;
        this.b0 = true;
        this.d0 = (int) motionEvent.getX();
        aVar = ((e) jq8Var).actionBar;
        aVar.setEnabled(false);
        jq8Var.h.setEnabled(false);
        iq8 iq8Var = iq8VarArr[1];
        iq8Var.e = i;
        iq8Var.setVisibility(0);
        jq8Var.w = z;
        jq8Var.w0(true);
        if (z) {
            iq8VarArr[1].setTranslationX(iq8VarArr[0].getMeasuredWidth());
            return true;
        }
        iq8VarArr[1].setTranslationX(-iq8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        jq8 jq8Var = this.h0;
        aVar = ((e) jq8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) jq8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, ord.h0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        jq8 jq8Var = this.h0;
        Paint paint = jq8Var.f;
        paint.setColor(ord.v0(null, ord.U6, false));
        aVar = ((e) jq8Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) jq8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + measuredHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return R() || this.h0.h.L || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        b14 b14Var;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int M = an.M(20.0f);
        jq8 jq8Var = this.h0;
        int emojiPadding = (M < 0 || an.E || an.S1()) ? 0 : jq8Var.d.getEmojiPadding();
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
                int i13 = i12 & e38.w1;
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
                            i8 = ((i4 - emojiPadding) - i2) - measuredHeight3;
                            i9 = layoutParams.bottomMargin;
                        }
                        b14Var = jq8Var.d;
                        if (b14Var != null && b14Var.n(childAt)) {
                            if (an.S1()) {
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
                    b14Var = jq8Var.d;
                    if (b14Var != null) {
                        if (an.S1()) {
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
                b14Var = jq8Var.d;
                if (b14Var != null) {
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
        iq8[] iq8VarArr;
        int childCount;
        int i5;
        a aVar3;
        oo9 oo9Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        jq8 jq8Var = this.h0;
        aVar = ((e) jq8Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        if (an.M(20.0f) < 0) {
            this.g0 = true;
            jq8Var.d.k();
            this.g0 = false;
        } else if (!an.E) {
            size2 -= jq8Var.d.getEmojiPadding();
            i3 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
            aVar2 = ((e) jq8Var).actionBar;
            int measuredHeight = aVar2.getMeasuredHeight();
            this.g0 = true;
            i4 = 0;
            while (true) {
                iq8VarArr = jq8Var.n;
                if (i4 < iq8VarArr.length) {
                    break;
                }
                iq8 iq8Var = iq8VarArr[i4];
                if (iq8Var != null && (oo9Var = iq8Var.d) != null) {
                    oo9Var.setPadding(an.M(4.0f), an.M(4.0f) + measuredHeight, an.M(4.0f), an.M(4.0f));
                }
                i4++;
            }
            this.g0 = false;
            childCount = getChildCount();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8) {
                    aVar3 = ((e) jq8Var).actionBar;
                    if (childAt != aVar3) {
                        b14 b14Var = jq8Var.d;
                        if (b14Var == null || !b14Var.n(childAt)) {
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                        } else if (!an.E && !an.S1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (an.S1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(an.M(an.S1() ? 200.0f : 320.0f), getPaddingTop() + (size2 - an.m)), TLObject.FLAG_30));
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - an.m), TLObject.FLAG_30));
                        }
                    }
                }
            }
        }
        i3 = i2;
        aVar2 = ((e) jq8Var).actionBar;
        int measuredHeight2 = aVar2.getMeasuredHeight();
        this.g0 = true;
        i4 = 0;
        while (true) {
            iq8VarArr = jq8Var.n;
            if (i4 < iq8VarArr.length) {
            }
            i4++;
        }
        this.g0 = false;
        childCount = getChildCount();
        while (i5 < childCount) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yw5 yw5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        jq8 jq8Var = this.h0;
        iq8[] iq8VarArr = jq8Var.n;
        yw5Var = ((e) jq8Var).parentLayout;
        if (((ActionBarLayout) yw5Var).i() || R()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.f0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.f0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.b0 && !this.c0) {
            this.a0 = motionEvent.getPointerId(0);
            this.c0 = true;
            this.d0 = (int) motionEvent.getX();
            this.e0 = (int) motionEvent.getY();
            this.f0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.a0) {
            int x = (int) (motionEvent.getX() - this.d0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.e0);
            if (this.b0 && (!jq8Var.w ? x < 0 : x > 0)) {
                if (!S(motionEvent, x < 0)) {
                    this.c0 = true;
                    this.b0 = false;
                    iq8VarArr[0].setTranslationX(0.0f);
                    iq8VarArr[1].setTranslationX(jq8Var.w ? iq8VarArr[0].getMeasuredWidth() : -iq8VarArr[0].getMeasuredWidth());
                    jq8Var.h.j(0.0f, iq8VarArr[1].e);
                }
            }
            if (!this.c0 || this.b0) {
                if (this.b0) {
                    iq8VarArr[0].setTranslationX(x);
                    if (jq8Var.w) {
                        iq8VarArr[1].setTranslationX(iq8VarArr[0].getMeasuredWidth() + x);
                    } else {
                        iq8VarArr[1].setTranslationX(x - iq8VarArr[0].getMeasuredWidth());
                    }
                    jq8Var.h.j(Math.abs(x) / iq8VarArr[0].getMeasuredWidth(), iq8VarArr[1].e);
                }
            } else if (Math.abs(x) >= an.d1(true, 0.3f) && Math.abs(x) > abs) {
                S(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f0.computeCurrentVelocity(1000, jq8Var.y);
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.f0.getXVelocity();
                f2 = this.f0.getYVelocity();
                if (!this.b0 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    S(motionEvent, f < 0.0f);
                }
            }
            if (this.b0) {
                float x2 = iq8VarArr[0].getX();
                jq8Var.r = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) iq8VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                jq8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = jq8Var.w;
                    AnimatorSet animatorSet = jq8Var.r;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(iq8VarArr[0], (Property<iq8, Float>) property, 0.0f), ObjectAnimator.ofFloat(iq8VarArr[1], (Property<iq8, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(iq8VarArr[0], (Property<iq8, Float>) property, 0.0f), ObjectAnimator.ofFloat(iq8VarArr[1], (Property<iq8, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = iq8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = jq8Var.w;
                    AnimatorSet animatorSet2 = jq8Var.r;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(iq8VarArr[0], (Property<iq8, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(iq8VarArr[1], (Property<iq8, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(iq8VarArr[0], (Property<iq8, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(iq8VarArr[1], (Property<iq8, Float>) property, 0.0f));
                    }
                }
                jq8Var.r.setInterpolator(jq8.H);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (an.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                jq8Var.r.setDuration(Math.max(e38.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                jq8Var.r.addListener(new j58(this, (byte) 13));
                jq8Var.r.start();
                jq8Var.s = true;
                this.b0 = false;
            } else {
                this.c0 = false;
                aVar = ((e) jq8Var).actionBar;
                aVar.setEnabled(true);
                jq8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.f0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f0 = null;
            }
        }
        return this.b0;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }
}
