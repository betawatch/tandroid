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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mp8 extends j5b {
    public int a0;
    public boolean b0;
    public boolean c0;
    public int d0;
    public int e0;
    public VelocityTracker f0;
    public boolean g0;
    public final /* synthetic */ op8 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp8(op8 op8Var, Context context) {
        super(context, null);
        this.h0 = op8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        op8 op8Var = this.h0;
        np8[] np8VarArr = op8Var.n;
        if (!op8Var.s) {
            return false;
        }
        if (!op8Var.x) {
            if (Math.abs(np8VarArr[1].getTranslationX()) < 1.0f) {
                np8VarArr[0].setTranslationX(r1.getMeasuredWidth() * (op8Var.w ? -1 : 1));
                np8VarArr[1].setTranslationX(0.0f);
                animatorSet = op8Var.r;
                if (animatorSet != null) {
                }
                op8Var.s = false;
            }
            return op8Var.s;
        }
        if (Math.abs(np8VarArr[0].getTranslationX()) < 1.0f) {
            np8VarArr[0].setTranslationX(0.0f);
            np8VarArr[1].setTranslationX(np8VarArr[0].getMeasuredWidth() * (op8Var.w ? 1 : -1));
            animatorSet = op8Var.r;
            if (animatorSet != null) {
                animatorSet.cancel();
                op8Var.r = null;
            }
            op8Var.s = false;
        }
        return op8Var.s;
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        a aVar;
        op8 op8Var = this.h0;
        np8[] np8VarArr = op8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = op8Var.h;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c0 = false;
        this.b0 = true;
        this.d0 = (int) motionEvent.getX();
        aVar = ((e) op8Var).actionBar;
        aVar.setEnabled(false);
        op8Var.h.setEnabled(false);
        np8 np8Var = np8VarArr[1];
        np8Var.e = i;
        np8Var.setVisibility(0);
        op8Var.w = z;
        op8Var.w0(true);
        if (z) {
            np8VarArr[1].setTranslationX(np8VarArr[0].getMeasuredWidth());
            return true;
        }
        np8VarArr[1].setTranslationX(-np8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        op8 op8Var = this.h0;
        aVar = ((e) op8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) op8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, d7c.h0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        op8 op8Var = this.h0;
        Paint paint = op8Var.f;
        paint.setColor(d7c.v0(null, d7c.U6, false));
        aVar = ((e) op8Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) op8Var).actionBar;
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
    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        e14 e14Var;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int M = cn.M(20.0f);
        op8 op8Var = this.h0;
        int emojiPadding = (M < 0 || cn.E || cn.S1()) ? 0 : op8Var.d.getEmojiPadding();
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
                int i13 = i12 & v28.w1;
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
                        e14Var = op8Var.d;
                        if (e14Var != null && e14Var.n(childAt)) {
                            if (cn.S1()) {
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
                    e14Var = op8Var.d;
                    if (e14Var != null) {
                        if (cn.S1()) {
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
                e14Var = op8Var.d;
                if (e14Var != null) {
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
        np8[] np8VarArr;
        int childCount;
        int i5;
        a aVar3;
        un9 un9Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        op8 op8Var = this.h0;
        aVar = ((e) op8Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        if (cn.M(20.0f) < 0) {
            this.g0 = true;
            op8Var.d.k();
            this.g0 = false;
        } else if (!cn.E) {
            size2 -= op8Var.d.getEmojiPadding();
            i3 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
            aVar2 = ((e) op8Var).actionBar;
            int measuredHeight = aVar2.getMeasuredHeight();
            this.g0 = true;
            i4 = 0;
            while (true) {
                np8VarArr = op8Var.n;
                if (i4 < np8VarArr.length) {
                    break;
                }
                np8 np8Var = np8VarArr[i4];
                if (np8Var != null && (un9Var = np8Var.d) != null) {
                    un9Var.setPadding(cn.M(4.0f), cn.M(4.0f) + measuredHeight, cn.M(4.0f), cn.M(4.0f));
                }
                i4++;
            }
            this.g0 = false;
            childCount = getChildCount();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8) {
                    aVar3 = ((e) op8Var).actionBar;
                    if (childAt != aVar3) {
                        e14 e14Var = op8Var.d;
                        if (e14Var == null || !e14Var.n(childAt)) {
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                        } else if (!cn.E && !cn.S1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (cn.S1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(cn.S1() ? 200.0f : 320.0f), getPaddingTop() + (size2 - cn.m)), TLObject.FLAG_30));
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - cn.m), TLObject.FLAG_30));
                        }
                    }
                }
            }
        }
        i3 = i2;
        aVar2 = ((e) op8Var).actionBar;
        int measuredHeight2 = aVar2.getMeasuredHeight();
        this.g0 = true;
        i4 = 0;
        while (true) {
            np8VarArr = op8Var.n;
            if (i4 < np8VarArr.length) {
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
        dx5 dx5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        op8 op8Var = this.h0;
        np8[] np8VarArr = op8Var.n;
        dx5Var = ((e) op8Var).parentLayout;
        if (((ActionBarLayout) dx5Var).i() || R()) {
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
            if (this.b0 && (!op8Var.w ? x < 0 : x > 0)) {
                if (!S(motionEvent, x < 0)) {
                    this.c0 = true;
                    this.b0 = false;
                    np8VarArr[0].setTranslationX(0.0f);
                    np8VarArr[1].setTranslationX(op8Var.w ? np8VarArr[0].getMeasuredWidth() : -np8VarArr[0].getMeasuredWidth());
                    op8Var.h.j(0.0f, np8VarArr[1].e);
                }
            }
            if (!this.c0 || this.b0) {
                if (this.b0) {
                    np8VarArr[0].setTranslationX(x);
                    if (op8Var.w) {
                        np8VarArr[1].setTranslationX(np8VarArr[0].getMeasuredWidth() + x);
                    } else {
                        np8VarArr[1].setTranslationX(x - np8VarArr[0].getMeasuredWidth());
                    }
                    op8Var.h.j(Math.abs(x) / np8VarArr[0].getMeasuredWidth(), np8VarArr[1].e);
                }
            } else if (Math.abs(x) >= cn.d1(true, 0.3f) && Math.abs(x) > abs) {
                S(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f0.computeCurrentVelocity(1000, op8Var.y);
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
                float x2 = np8VarArr[0].getX();
                op8Var.r = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) np8VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                op8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = op8Var.w;
                    AnimatorSet animatorSet = op8Var.r;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(np8VarArr[0], (Property<np8, Float>) property, 0.0f), ObjectAnimator.ofFloat(np8VarArr[1], (Property<np8, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(np8VarArr[0], (Property<np8, Float>) property, 0.0f), ObjectAnimator.ofFloat(np8VarArr[1], (Property<np8, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = np8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = op8Var.w;
                    AnimatorSet animatorSet2 = op8Var.r;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(np8VarArr[0], (Property<np8, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(np8VarArr[1], (Property<np8, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(np8VarArr[0], (Property<np8, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(np8VarArr[1], (Property<np8, Float>) property, 0.0f));
                    }
                }
                op8Var.r.setInterpolator(op8.H);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                op8Var.r.setDuration(Math.max(v28.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                op8Var.r.addListener(new a58(this, (byte) 13));
                op8Var.r.start();
                op8Var.s = true;
                this.b0 = false;
            } else {
                this.c0 = false;
                aVar = ((e) op8Var).actionBar;
                aVar.setEnabled(true);
                op8Var.h.setEnabled(true);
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
