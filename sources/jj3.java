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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jj3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ lj3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj3(lj3 lj3Var, Context context) {
        super(context);
        this.n = lj3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        lj3 lj3Var = this.n;
        kj3[] kj3VarArr = lj3Var.f;
        if (!lj3Var.n) {
            return false;
        }
        if (!lj3Var.s) {
            if (Math.abs(kj3VarArr[1].getTranslationX()) < 1.0f) {
                kj3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (lj3Var.r ? -1 : 1));
                kj3VarArr[1].setTranslationX(0.0f);
                animatorSet = lj3Var.h;
                if (animatorSet != null) {
                }
                lj3Var.n = false;
            }
            return lj3Var.n;
        }
        if (Math.abs(kj3VarArr[0].getTranslationX()) < 1.0f) {
            kj3VarArr[0].setTranslationX(0.0f);
            kj3VarArr[1].setTranslationX(kj3VarArr[0].getMeasuredWidth() * (lj3Var.r ? 1 : -1));
            animatorSet = lj3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                lj3Var.h = null;
            }
            lj3Var.n = false;
        }
        return lj3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        lj3 lj3Var = this.n;
        kj3[] kj3VarArr = lj3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = lj3Var.e;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) lj3Var).actionBar;
        aVar.setEnabled(false);
        lj3Var.e.setEnabled(false);
        kj3 kj3Var = kj3VarArr[1];
        kj3Var.f = i;
        kj3Var.setVisibility(0);
        lj3Var.r = z;
        lj3Var.z0(true);
        if (z) {
            kj3VarArr[1].setTranslationX(kj3VarArr[0].getMeasuredWidth());
            return true;
        }
        kj3VarArr[1].setTranslationX(-kj3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lr5 lr5Var;
        lr5 lr5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        lj3 lj3Var = this.n;
        lr5Var = ((e) lj3Var).parentLayout;
        if (lr5Var != null) {
            lr5Var2 = ((e) lj3Var).parentLayout;
            aVar = ((e) lj3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) lj3Var).actionBar;
            ((ActionBarLayout) lr5Var2).o(canvas, ex7.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        lj3 lj3Var = this.n;
        Paint paint = lj3Var.d;
        paint.setColor(yle.v0(null, yle.X5, false));
        aVar = ((e) lj3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) lj3Var).actionBar;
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
        lj3 lj3Var = this.n;
        kj3[] kj3VarArr = lj3Var.f;
        aVar = ((e) lj3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) lj3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < kj3VarArr.length; i3++) {
            kj3 kj3Var = kj3VarArr[i3];
            if (kj3Var != null) {
                ch9 ch9Var = kj3Var.d;
                if (ch9Var != null) {
                    kj3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) ch9Var.getLayoutParams()).topMargin, 0, 0);
                }
                le8 le8Var = kj3VarArr[i3].e;
                if (le8Var != null) {
                    le8Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        an3 an3Var = lj3Var.a;
        an3Var.t4 = measuredHeight;
        an3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) lj3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        lr5 lr5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        lj3 lj3Var = this.n;
        kj3[] kj3VarArr = lj3Var.f;
        lr5Var = ((e) lj3Var).parentLayout;
        if (((ActionBarLayout) lr5Var).i() || a()) {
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
            if (this.b && (!lj3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    kj3VarArr[0].setTranslationX(0.0f);
                    kj3VarArr[1].setTranslationX(lj3Var.r ? kj3VarArr[0].getMeasuredWidth() : -kj3VarArr[0].getMeasuredWidth());
                    lj3Var.e.j(0.0f, kj3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    kj3VarArr[0].setTranslationX(x);
                    if (lj3Var.r) {
                        kj3VarArr[1].setTranslationX(kj3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        kj3VarArr[1].setTranslationX(x - kj3VarArr[0].getMeasuredWidth());
                    }
                    lj3Var.e.j(Math.abs(x) / kj3VarArr[0].getMeasuredWidth(), kj3VarArr[1].f);
                }
            } else if (Math.abs(x) >= nm.d1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, lj3Var.w);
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
                float x2 = kj3VarArr[0].getX();
                lj3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) kj3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                lj3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = lj3Var.r;
                    AnimatorSet animatorSet = lj3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(kj3VarArr[0], (Property<kj3, Float>) property, 0.0f), ObjectAnimator.ofFloat(kj3VarArr[1], (Property<kj3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(kj3VarArr[0], (Property<kj3, Float>) property, 0.0f), ObjectAnimator.ofFloat(kj3VarArr[1], (Property<kj3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = kj3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = lj3Var.r;
                    AnimatorSet animatorSet2 = lj3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kj3VarArr[0], (Property<kj3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(kj3VarArr[1], (Property<kj3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kj3VarArr[0], (Property<kj3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(kj3VarArr[1], (Property<kj3, Float>) property, 0.0f));
                    }
                }
                lj3Var.h.setInterpolator(lj3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (nm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                lj3Var.h.setDuration(Math.max(ex7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                lj3Var.h.addListener(new dh2(this, (byte) 9));
                lj3Var.h.start();
                lj3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) lj3Var).actionBar;
                aVar.setEnabled(true);
                lj3Var.e.setEnabled(true);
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
