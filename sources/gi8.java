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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gi8 extends nwa {
    public int U;
    public boolean V;
    public boolean W;
    public int a0;
    public int b0;
    public VelocityTracker c0;
    public boolean d0;
    public final /* synthetic */ ii8 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi8(ii8 ii8Var, Context context) {
        super(context, null);
        this.e0 = ii8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R() {
        AnimatorSet animatorSet;
        ii8 ii8Var = this.e0;
        hi8[] hi8VarArr = ii8Var.n;
        if (!ii8Var.s) {
            return false;
        }
        if (!ii8Var.x) {
            if (Math.abs(hi8VarArr[1].getTranslationX()) < 1.0f) {
                hi8VarArr[0].setTranslationX(r1.getMeasuredWidth() * (ii8Var.w ? -1 : 1));
                hi8VarArr[1].setTranslationX(0.0f);
                animatorSet = ii8Var.r;
                if (animatorSet != null) {
                }
                ii8Var.s = false;
            }
            return ii8Var.s;
        }
        if (Math.abs(hi8VarArr[0].getTranslationX()) < 1.0f) {
            hi8VarArr[0].setTranslationX(0.0f);
            hi8VarArr[1].setTranslationX(hi8VarArr[0].getMeasuredWidth() * (ii8Var.w ? 1 : -1));
            animatorSet = ii8Var.r;
            if (animatorSet != null) {
                animatorSet.cancel();
                ii8Var.r = null;
            }
            ii8Var.s = false;
        }
        return ii8Var.s;
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        a aVar;
        ii8 ii8Var = this.e0;
        hi8[] hi8VarArr = ii8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ii8Var.h;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.W = false;
        this.V = true;
        this.a0 = (int) motionEvent.getX();
        aVar = ((e) ii8Var).actionBar;
        aVar.setEnabled(false);
        ii8Var.h.setEnabled(false);
        hi8 hi8Var = hi8VarArr[1];
        hi8Var.e = i;
        hi8Var.setVisibility(0);
        ii8Var.w = z;
        ii8Var.p0(true);
        if (z) {
            hi8VarArr[1].setTranslationX(hi8VarArr[0].getMeasuredWidth());
            return true;
        }
        hi8VarArr[1].setTranslationX(-hi8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        ii8 ii8Var = this.e0;
        aVar = ((e) ii8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ii8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, eyb.h0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        ii8 ii8Var = this.e0;
        Paint paint = ii8Var.f;
        paint.setColor(eyb.v0(null, eyb.U6, false));
        aVar = ((e) ii8Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ii8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + measuredHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return R() || this.e0.h.I || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    @Override // nwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        mx3 mx3Var;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int M = bm.M(20.0f);
        ii8 ii8Var = this.e0;
        int emojiPadding = (M < 0 || bm.E || bm.R1()) ? 0 : ii8Var.d.getEmojiPadding();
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
                int i13 = i12 & sv7.w1;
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
                        mx3Var = ii8Var.d;
                        if (mx3Var != null && mx3Var.n(childAt)) {
                            if (bm.R1()) {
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
                    mx3Var = ii8Var.d;
                    if (mx3Var != null) {
                        if (bm.R1()) {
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
                mx3Var = ii8Var.d;
                if (mx3Var != null) {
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
        hi8[] hi8VarArr;
        int childCount;
        int i5;
        a aVar3;
        eg9 eg9Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        ii8 ii8Var = this.e0;
        aVar = ((e) ii8Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        if (bm.M(20.0f) < 0) {
            this.d0 = true;
            ii8Var.d.k();
            this.d0 = false;
        } else if (!bm.E) {
            size2 -= ii8Var.d.getEmojiPadding();
            i3 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
            aVar2 = ((e) ii8Var).actionBar;
            int measuredHeight = aVar2.getMeasuredHeight();
            this.d0 = true;
            i4 = 0;
            while (true) {
                hi8VarArr = ii8Var.n;
                if (i4 < hi8VarArr.length) {
                    break;
                }
                hi8 hi8Var = hi8VarArr[i4];
                if (hi8Var != null && (eg9Var = hi8Var.d) != null) {
                    eg9Var.setPadding(bm.M(4.0f), bm.M(4.0f) + measuredHeight, bm.M(4.0f), bm.M(4.0f));
                }
                i4++;
            }
            this.d0 = false;
            childCount = getChildCount();
            for (i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8) {
                    aVar3 = ((e) ii8Var).actionBar;
                    if (childAt != aVar3) {
                        mx3 mx3Var = ii8Var.d;
                        if (mx3Var == null || !mx3Var.n(childAt)) {
                            measureChildWithMargins(childAt, i, 0, i3, 0);
                        } else if (!bm.E && !bm.R1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (bm.R1()) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(bm.R1() ? 200.0f : 320.0f), getPaddingTop() + (size2 - bm.m)), TLObject.FLAG_30));
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - bm.m), TLObject.FLAG_30));
                        }
                    }
                }
            }
        }
        i3 = i2;
        aVar2 = ((e) ii8Var).actionBar;
        int measuredHeight2 = aVar2.getMeasuredHeight();
        this.d0 = true;
        i4 = 0;
        while (true) {
            hi8VarArr = ii8Var.n;
            if (i4 < hi8VarArr.length) {
            }
            i4++;
        }
        this.d0 = false;
        childCount = getChildCount();
        while (i5 < childCount) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gr5 gr5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        ii8 ii8Var = this.e0;
        hi8[] hi8VarArr = ii8Var.n;
        gr5Var = ((e) ii8Var).parentLayout;
        if (((ActionBarLayout) gr5Var).h() || R()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.c0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.c0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.V && !this.W) {
            this.U = motionEvent.getPointerId(0);
            this.W = true;
            this.a0 = (int) motionEvent.getX();
            this.b0 = (int) motionEvent.getY();
            this.c0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.U) {
            int x = (int) (motionEvent.getX() - this.a0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.b0);
            if (this.V && (!ii8Var.w ? x < 0 : x > 0)) {
                if (!S(motionEvent, x < 0)) {
                    this.W = true;
                    this.V = false;
                    hi8VarArr[0].setTranslationX(0.0f);
                    hi8VarArr[1].setTranslationX(ii8Var.w ? hi8VarArr[0].getMeasuredWidth() : -hi8VarArr[0].getMeasuredWidth());
                    ii8Var.h.j(0.0f, hi8VarArr[1].e);
                }
            }
            if (!this.W || this.V) {
                if (this.V) {
                    hi8VarArr[0].setTranslationX(x);
                    if (ii8Var.w) {
                        hi8VarArr[1].setTranslationX(hi8VarArr[0].getMeasuredWidth() + x);
                    } else {
                        hi8VarArr[1].setTranslationX(x - hi8VarArr[0].getMeasuredWidth());
                    }
                    ii8Var.h.j(Math.abs(x) / hi8VarArr[0].getMeasuredWidth(), hi8VarArr[1].e);
                }
            } else if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                S(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.U && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.c0.computeCurrentVelocity(1000, ii8Var.y);
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.c0.getXVelocity();
                f2 = this.c0.getYVelocity();
                if (!this.V && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    S(motionEvent, f < 0.0f);
                }
            }
            if (this.V) {
                float x2 = hi8VarArr[0].getX();
                ii8Var.r = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) hi8VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ii8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = ii8Var.w;
                    AnimatorSet animatorSet = ii8Var.r;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(hi8VarArr[0], (Property<hi8, Float>) property, 0.0f), ObjectAnimator.ofFloat(hi8VarArr[1], (Property<hi8, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(hi8VarArr[0], (Property<hi8, Float>) property, 0.0f), ObjectAnimator.ofFloat(hi8VarArr[1], (Property<hi8, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = hi8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = ii8Var.w;
                    AnimatorSet animatorSet2 = ii8Var.r;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hi8VarArr[0], (Property<hi8, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(hi8VarArr[1], (Property<hi8, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hi8VarArr[0], (Property<hi8, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(hi8VarArr[1], (Property<hi8, Float>) property, 0.0f));
                    }
                }
                ii8Var.r.setInterpolator(ii8.E);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                ii8Var.r.setDuration(Math.max(sv7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                ii8Var.r.addListener(new c48(this, (byte) 11));
                ii8Var.r.start();
                ii8Var.s = true;
                this.V = false;
            } else {
                this.W = false;
                aVar = ((e) ii8Var).actionBar;
                aVar.setEnabled(true);
                ii8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.c0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.c0 = null;
            }
        }
        return this.V;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d0) {
            return;
        }
        super.requestLayout();
    }
}
