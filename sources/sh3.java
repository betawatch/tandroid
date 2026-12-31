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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sh3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ uh3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh3(uh3 uh3Var, Context context) {
        super(context);
        this.n = uh3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        uh3 uh3Var = this.n;
        th3[] th3VarArr = uh3Var.f;
        if (!uh3Var.n) {
            return false;
        }
        if (!uh3Var.s) {
            if (Math.abs(th3VarArr[1].getTranslationX()) < 1.0f) {
                th3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (uh3Var.r ? -1 : 1));
                th3VarArr[1].setTranslationX(0.0f);
                animatorSet = uh3Var.h;
                if (animatorSet != null) {
                }
                uh3Var.n = false;
            }
            return uh3Var.n;
        }
        if (Math.abs(th3VarArr[0].getTranslationX()) < 1.0f) {
            th3VarArr[0].setTranslationX(0.0f);
            th3VarArr[1].setTranslationX(th3VarArr[0].getMeasuredWidth() * (uh3Var.r ? 1 : -1));
            animatorSet = uh3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                uh3Var.h = null;
            }
            uh3Var.n = false;
        }
        return uh3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        uh3 uh3Var = this.n;
        th3[] th3VarArr = uh3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = uh3Var.e;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) uh3Var).actionBar;
        aVar.setEnabled(false);
        uh3Var.e.setEnabled(false);
        th3 th3Var = th3VarArr[1];
        th3Var.f = i;
        th3Var.setVisibility(0);
        uh3Var.r = z;
        uh3Var.y0(true);
        if (z) {
            th3VarArr[1].setTranslationX(th3VarArr[0].getMeasuredWidth());
            return true;
        }
        th3VarArr[1].setTranslationX(-th3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fo5 fo5Var;
        fo5 fo5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        uh3 uh3Var = this.n;
        fo5Var = ((e) uh3Var).parentLayout;
        if (fo5Var != null) {
            fo5Var2 = ((e) uh3Var).parentLayout;
            aVar = ((e) uh3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) uh3Var).actionBar;
            ((ActionBarLayout) fo5Var2).o(canvas, ws7.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        uh3 uh3Var = this.n;
        Paint paint = uh3Var.d;
        paint.setColor(ave.v0(null, ave.X5, false));
        aVar = ((e) uh3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) uh3Var).actionBar;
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
        uh3 uh3Var = this.n;
        th3[] th3VarArr = uh3Var.f;
        aVar = ((e) uh3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) uh3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < th3VarArr.length; i3++) {
            th3 th3Var = th3VarArr[i3];
            if (th3Var != null) {
                rb9 rb9Var = th3Var.d;
                if (rb9Var != null) {
                    th3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) rb9Var.getLayoutParams()).topMargin, 0, 0);
                }
                u98 u98Var = th3VarArr[i3].e;
                if (u98Var != null) {
                    u98Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        jl3 jl3Var = uh3Var.a;
        jl3Var.t4 = measuredHeight;
        jl3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) uh3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fo5 fo5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        uh3 uh3Var = this.n;
        th3[] th3VarArr = uh3Var.f;
        fo5Var = ((e) uh3Var).parentLayout;
        if (((ActionBarLayout) fo5Var).i() || a()) {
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
            if (this.b && (!uh3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    th3VarArr[0].setTranslationX(0.0f);
                    th3VarArr[1].setTranslationX(uh3Var.r ? th3VarArr[0].getMeasuredWidth() : -th3VarArr[0].getMeasuredWidth());
                    uh3Var.e.j(0.0f, th3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    th3VarArr[0].setTranslationX(x);
                    if (uh3Var.r) {
                        th3VarArr[1].setTranslationX(th3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        th3VarArr[1].setTranslationX(x - th3VarArr[0].getMeasuredWidth());
                    }
                    uh3Var.e.j(Math.abs(x) / th3VarArr[0].getMeasuredWidth(), th3VarArr[1].f);
                }
            } else if (Math.abs(x) >= pm.d1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, uh3Var.w);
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
                float x2 = th3VarArr[0].getX();
                uh3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) th3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                uh3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = uh3Var.r;
                    AnimatorSet animatorSet = uh3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(th3VarArr[0], (Property<th3, Float>) property, 0.0f), ObjectAnimator.ofFloat(th3VarArr[1], (Property<th3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(th3VarArr[0], (Property<th3, Float>) property, 0.0f), ObjectAnimator.ofFloat(th3VarArr[1], (Property<th3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = th3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = uh3Var.r;
                    AnimatorSet animatorSet2 = uh3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(th3VarArr[0], (Property<th3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(th3VarArr[1], (Property<th3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(th3VarArr[0], (Property<th3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(th3VarArr[1], (Property<th3, Float>) property, 0.0f));
                    }
                }
                uh3Var.h.setInterpolator(uh3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (pm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                uh3Var.h.setDuration(Math.max(ws7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                uh3Var.h.addListener(new qf2(this, (byte) 9));
                uh3Var.h.start();
                uh3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) uh3Var).actionBar;
                aVar.setEnabled(true);
                uh3Var.e.setEnabled(true);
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
