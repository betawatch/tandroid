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
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gm3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ im3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm3(im3 im3Var, Context context) {
        super(context);
        this.n = im3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        im3 im3Var = this.n;
        hm3[] hm3VarArr = im3Var.f;
        if (!im3Var.n) {
            return false;
        }
        if (!im3Var.s) {
            if (Math.abs(hm3VarArr[1].getTranslationX()) < 1.0f) {
                hm3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (im3Var.r ? -1 : 1));
                hm3VarArr[1].setTranslationX(0.0f);
                animatorSet = im3Var.h;
                if (animatorSet != null) {
                }
                im3Var.n = false;
            }
            return im3Var.n;
        }
        if (Math.abs(hm3VarArr[0].getTranslationX()) < 1.0f) {
            hm3VarArr[0].setTranslationX(0.0f);
            hm3VarArr[1].setTranslationX(hm3VarArr[0].getMeasuredWidth() * (im3Var.r ? 1 : -1));
            animatorSet = im3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                im3Var.h = null;
            }
            im3Var.n = false;
        }
        return im3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        im3 im3Var = this.n;
        hm3[] hm3VarArr = im3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = im3Var.e;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) im3Var).actionBar;
        aVar.setEnabled(false);
        im3Var.e.setEnabled(false);
        hm3 hm3Var = hm3VarArr[1];
        hm3Var.f = i;
        hm3Var.setVisibility(0);
        im3Var.r = z;
        im3Var.z0(true);
        if (z) {
            hm3VarArr[1].setTranslationX(hm3VarArr[0].getMeasuredWidth());
            return true;
        }
        hm3VarArr[1].setTranslationX(-hm3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yw5 yw5Var;
        yw5 yw5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        im3 im3Var = this.n;
        yw5Var = ((e) im3Var).parentLayout;
        if (yw5Var != null) {
            yw5Var2 = ((e) im3Var).parentLayout;
            aVar = ((e) im3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) im3Var).actionBar;
            ((ActionBarLayout) yw5Var2).o(canvas, e38.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        im3 im3Var = this.n;
        Paint paint = im3Var.d;
        paint.setColor(ord.v0(null, ord.X5, false));
        aVar = ((e) im3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) im3Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + measuredHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return a() || this.n.e.L || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        im3 im3Var = this.n;
        hm3[] hm3VarArr = im3Var.f;
        aVar = ((e) im3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) im3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < hm3VarArr.length; i3++) {
            hm3 hm3Var = hm3VarArr[i3];
            if (hm3Var != null) {
                oo9 oo9Var = hm3Var.d;
                if (oo9Var != null) {
                    hm3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) oo9Var.getLayoutParams()).topMargin, 0, 0);
                }
                tda tdaVar = hm3VarArr[i3].e;
                if (tdaVar != null) {
                    tdaVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        zp3 zp3Var = im3Var.a;
        zp3Var.t4 = measuredHeight;
        zp3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) im3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yw5 yw5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        im3 im3Var = this.n;
        hm3[] hm3VarArr = im3Var.f;
        yw5Var = ((e) im3Var).parentLayout;
        if (((ActionBarLayout) yw5Var).i() || a()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.f;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.f = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.b && !this.c) {
            this.a = motionEvent.getPointerId(0);
            this.c = true;
            this.d = (int) motionEvent.getX();
            this.e = (int) motionEvent.getY();
            this.f.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.a) {
            int x = (int) (motionEvent.getX() - this.d);
            int abs = Math.abs(((int) motionEvent.getY()) - this.e);
            if (this.b && (!im3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    hm3VarArr[0].setTranslationX(0.0f);
                    hm3VarArr[1].setTranslationX(im3Var.r ? hm3VarArr[0].getMeasuredWidth() : -hm3VarArr[0].getMeasuredWidth());
                    im3Var.e.j(0.0f, hm3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    hm3VarArr[0].setTranslationX(x);
                    if (im3Var.r) {
                        hm3VarArr[1].setTranslationX(hm3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        hm3VarArr[1].setTranslationX(x - hm3VarArr[0].getMeasuredWidth());
                    }
                    im3Var.e.j(Math.abs(x) / hm3VarArr[0].getMeasuredWidth(), hm3VarArr[1].f);
                }
            } else if (Math.abs(x) >= an.d1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, im3Var.w);
            if (motionEvent == null || motionEvent.getAction() == 3) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = this.f.getXVelocity();
                f2 = this.f.getYVelocity();
                if (!this.b && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    b(motionEvent, f < 0.0f);
                }
            }
            if (this.b) {
                float x2 = hm3VarArr[0].getX();
                im3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) hm3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                im3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = im3Var.r;
                    AnimatorSet animatorSet = im3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(hm3VarArr[0], (Property<hm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(hm3VarArr[1], (Property<hm3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(hm3VarArr[0], (Property<hm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(hm3VarArr[1], (Property<hm3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = hm3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = im3Var.r;
                    AnimatorSet animatorSet2 = im3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hm3VarArr[0], (Property<hm3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(hm3VarArr[1], (Property<hm3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hm3VarArr[0], (Property<hm3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(hm3VarArr[1], (Property<hm3, Float>) property, 0.0f));
                    }
                }
                im3Var.h.setInterpolator(im3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (an.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                im3Var.h.setDuration(Math.max(e38.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                im3Var.h.addListener(new qi2(this, (byte) 10));
                im3Var.h.start();
                im3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) im3Var).actionBar;
                aVar.setEnabled(true);
                im3Var.e.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.f;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f = null;
            }
        }
        return this.b;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }
}
