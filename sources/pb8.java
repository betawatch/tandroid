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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pb8 extends jpa {
    public int g0;
    public boolean h0;
    public boolean i0;
    public int j0;
    public int k0;
    public VelocityTracker l0;
    public boolean m0;
    public final /* synthetic */ rb8 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb8(rb8 rb8Var, Context context) {
        super(context, null);
        this.n0 = rb8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X() {
        AnimatorSet animatorSet;
        rb8 rb8Var = this.n0;
        qb8[] qb8VarArr = rb8Var.n;
        if (!rb8Var.s) {
            return false;
        }
        if (!rb8Var.x) {
            if (Math.abs(qb8VarArr[1].getTranslationX()) < 1.0f) {
                qb8VarArr[0].setTranslationX(r1.getMeasuredWidth() * (rb8Var.w ? -1 : 1));
                qb8VarArr[1].setTranslationX(0.0f);
                animatorSet = rb8Var.r;
                if (animatorSet != null) {
                }
                rb8Var.s = false;
            }
            return rb8Var.s;
        }
        if (Math.abs(qb8VarArr[0].getTranslationX()) < 1.0f) {
            qb8VarArr[0].setTranslationX(0.0f);
            qb8VarArr[1].setTranslationX(qb8VarArr[0].getMeasuredWidth() * (rb8Var.w ? 1 : -1));
            animatorSet = rb8Var.r;
            if (animatorSet != null) {
                animatorSet.cancel();
                rb8Var.r = null;
            }
            rb8Var.s = false;
        }
        return rb8Var.s;
    }

    public final boolean Y(MotionEvent motionEvent, boolean z) {
        a aVar;
        rb8 rb8Var = this.n0;
        qb8[] qb8VarArr = rb8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = rb8Var.h;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.i0 = false;
        this.h0 = true;
        this.j0 = (int) motionEvent.getX();
        aVar = ((e) rb8Var).actionBar;
        aVar.setEnabled(false);
        rb8Var.h.setEnabled(false);
        qb8 qb8Var = qb8VarArr[1];
        qb8Var.b = i;
        qb8Var.setVisibility(0);
        rb8Var.w = z;
        rb8Var.m0(true);
        if (z) {
            qb8VarArr[1].setTranslationX(qb8VarArr[0].getMeasuredWidth());
            return true;
        }
        qb8VarArr[1].setTranslationX(-qb8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        rb8 rb8Var = this.n0;
        aVar = ((e) rb8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) rb8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, pqb.j0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        rb8 rb8Var = this.n0;
        Paint paint = rb8Var.f;
        paint.setColor(pqb.w0(null, pqb.a7, false));
        aVar = ((e) rb8Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) rb8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + measuredHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return X() || this.n0.h.I || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        su3 su3Var;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int M = gl.M(20.0f);
        rb8 rb8Var = this.n0;
        int emojiPadding = (M < 0 || gl.E || gl.P1()) ? 0 : rb8Var.d.getEmojiPadding();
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
                int i13 = i12 & ep7.w1;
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
                            i8 = me4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        su3Var = rb8Var.d;
                        if (su3Var != null && su3Var.l(childAt)) {
                            if (gl.P1()) {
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
                    su3Var = rb8Var.d;
                    if (su3Var != null) {
                        if (gl.P1()) {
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
                su3Var = rb8Var.d;
                if (su3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        R();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0075 A[EDGE_INSN: B:18:0x0075->B:19:0x0075 BREAK  A[LOOP:0: B:7:0x004d->B:15:0x0072], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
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
        qb8[] qb8VarArr;
        int childCount;
        int i5;
        a aVar3;
        l99 l99Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        rb8 rb8Var = this.n0;
        aVar = ((e) rb8Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        if (gl.M(20.0f) < 0) {
            this.m0 = true;
            rb8Var.d.j();
            this.m0 = false;
        } else if (!gl.E) {
            size2 -= rb8Var.d.getEmojiPadding();
            i3 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
            aVar2 = ((e) rb8Var).actionBar;
            int measuredHeight = aVar2.getMeasuredHeight();
            this.m0 = true;
            i4 = 0;
            while (true) {
                qb8VarArr = rb8Var.n;
                if (i4 < qb8VarArr.length) {
                    break;
                }
                qb8 qb8Var = qb8VarArr[i4];
                if (qb8Var != null && (l99Var = (l99) qb8Var.f) != null) {
                    l99Var.setPadding(gl.M(4.0f), gl.M(4.0f) + measuredHeight, gl.M(4.0f), gl.M(4.0f));
                }
                i4++;
            }
            this.m0 = false;
            childCount = getChildCount();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8) {
                    aVar3 = ((e) rb8Var).actionBar;
                    if (childAt != aVar3) {
                        su3 su3Var = rb8Var.d;
                        if (su3Var == null || !su3Var.l(childAt)) {
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                        } else if (!gl.E && !gl.P1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (gl.P1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(gl.P1() ? 200.0f : 320.0f), getPaddingTop() + (size2 - gl.m)), TLObject.FLAG_30));
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - gl.m), TLObject.FLAG_30));
                        }
                    }
                }
            }
        }
        i3 = i2;
        aVar2 = ((e) rb8Var).actionBar;
        int measuredHeight2 = aVar2.getMeasuredHeight();
        this.m0 = true;
        i4 = 0;
        while (true) {
            qb8VarArr = rb8Var.n;
            if (i4 < qb8VarArr.length) {
            }
            i4++;
        }
        this.m0 = false;
        childCount = getChildCount();
        while (i5 < childCount) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vl5 vl5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        rb8 rb8Var = this.n0;
        qb8[] qb8VarArr = rb8Var.n;
        vl5Var = ((e) rb8Var).parentLayout;
        if (((ActionBarLayout) vl5Var).h() || X()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.l0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.l0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.h0 && !this.i0) {
            this.g0 = motionEvent.getPointerId(0);
            this.i0 = true;
            this.j0 = (int) motionEvent.getX();
            this.k0 = (int) motionEvent.getY();
            this.l0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.g0) {
            int x = (int) (motionEvent.getX() - this.j0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.k0);
            if (this.h0 && (!rb8Var.w ? x < 0 : x > 0)) {
                if (!Y(motionEvent, x < 0)) {
                    this.i0 = true;
                    this.h0 = false;
                    qb8VarArr[0].setTranslationX(0.0f);
                    qb8VarArr[1].setTranslationX(rb8Var.w ? qb8VarArr[0].getMeasuredWidth() : -qb8VarArr[0].getMeasuredWidth());
                    rb8Var.h.i(0.0f, qb8VarArr[1].b);
                }
            }
            if (!this.i0 || this.h0) {
                if (this.h0) {
                    qb8VarArr[0].setTranslationX(x);
                    if (rb8Var.w) {
                        qb8VarArr[1].setTranslationX(qb8VarArr[0].getMeasuredWidth() + x);
                    } else {
                        qb8VarArr[1].setTranslationX(x - qb8VarArr[0].getMeasuredWidth());
                    }
                    rb8Var.h.i(Math.abs(x) / qb8VarArr[0].getMeasuredWidth(), qb8VarArr[1].b);
                }
            } else if (Math.abs(x) >= gl.a1(true, 0.3f) && Math.abs(x) > abs) {
                Y(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.g0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.l0.computeCurrentVelocity(1000, rb8Var.y);
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.l0.getXVelocity();
                f2 = this.l0.getYVelocity();
                if (!this.h0 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    Y(motionEvent, f < 0.0f);
                }
            }
            if (this.h0) {
                float x2 = qb8VarArr[0].getX();
                rb8Var.r = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) qb8VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                rb8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = rb8Var.w;
                    AnimatorSet animatorSet = rb8Var.r;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(qb8VarArr[0], (Property<qb8, Float>) property, 0.0f), ObjectAnimator.ofFloat(qb8VarArr[1], (Property<qb8, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(qb8VarArr[0], (Property<qb8, Float>) property, 0.0f), ObjectAnimator.ofFloat(qb8VarArr[1], (Property<qb8, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = qb8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = rb8Var.w;
                    AnimatorSet animatorSet2 = rb8Var.r;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(qb8VarArr[0], (Property<qb8, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(qb8VarArr[1], (Property<qb8, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(qb8VarArr[0], (Property<qb8, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(qb8VarArr[1], (Property<qb8, Float>) property, 0.0f));
                    }
                }
                rb8Var.r.setInterpolator(rb8.E);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                rb8Var.r.setDuration(Math.max(ep7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                rb8Var.r.addListener(new la8(this, (byte) 2));
                rb8Var.r.start();
                rb8Var.s = true;
                this.h0 = false;
            } else {
                this.i0 = false;
                aVar = ((e) rb8Var).actionBar;
                aVar.setEnabled(true);
                rb8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.l0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.l0 = null;
            }
        }
        return this.h0;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }
}
