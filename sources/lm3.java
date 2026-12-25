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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lm3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ nm3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm3(nm3 nm3Var, Context context) {
        super(context);
        this.n = nm3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        nm3 nm3Var = this.n;
        mm3[] mm3VarArr = nm3Var.f;
        if (!nm3Var.n) {
            return false;
        }
        if (!nm3Var.s) {
            if (Math.abs(mm3VarArr[1].getTranslationX()) < 1.0f) {
                mm3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (nm3Var.r ? -1 : 1));
                mm3VarArr[1].setTranslationX(0.0f);
                animatorSet = nm3Var.h;
                if (animatorSet != null) {
                }
                nm3Var.n = false;
            }
            return nm3Var.n;
        }
        if (Math.abs(mm3VarArr[0].getTranslationX()) < 1.0f) {
            mm3VarArr[0].setTranslationX(0.0f);
            mm3VarArr[1].setTranslationX(mm3VarArr[0].getMeasuredWidth() * (nm3Var.r ? 1 : -1));
            animatorSet = nm3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                nm3Var.h = null;
            }
            nm3Var.n = false;
        }
        return nm3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        nm3 nm3Var = this.n;
        mm3[] mm3VarArr = nm3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = nm3Var.e;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) nm3Var).actionBar;
        aVar.setEnabled(false);
        nm3Var.e.setEnabled(false);
        mm3 mm3Var = mm3VarArr[1];
        mm3Var.f = i;
        mm3Var.setVisibility(0);
        nm3Var.r = z;
        nm3Var.z0(true);
        if (z) {
            mm3VarArr[1].setTranslationX(mm3VarArr[0].getMeasuredWidth());
            return true;
        }
        mm3VarArr[1].setTranslationX(-mm3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dx5 dx5Var;
        dx5 dx5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        nm3 nm3Var = this.n;
        dx5Var = ((e) nm3Var).parentLayout;
        if (dx5Var != null) {
            dx5Var2 = ((e) nm3Var).parentLayout;
            aVar = ((e) nm3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) nm3Var).actionBar;
            ((ActionBarLayout) dx5Var2).o(canvas, v28.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        nm3 nm3Var = this.n;
        Paint paint = nm3Var.d;
        paint.setColor(d7c.v0(null, d7c.X5, false));
        aVar = ((e) nm3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) nm3Var).actionBar;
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
        nm3 nm3Var = this.n;
        mm3[] mm3VarArr = nm3Var.f;
        aVar = ((e) nm3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) nm3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < mm3VarArr.length; i3++) {
            mm3 mm3Var = mm3VarArr[i3];
            if (mm3Var != null) {
                un9 un9Var = mm3Var.d;
                if (un9Var != null) {
                    mm3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) un9Var.getLayoutParams()).topMargin, 0, 0);
                }
                bda bdaVar = mm3VarArr[i3].e;
                if (bdaVar != null) {
                    bdaVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        eq3 eq3Var = nm3Var.a;
        eq3Var.t4 = measuredHeight;
        eq3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) nm3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dx5 dx5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        nm3 nm3Var = this.n;
        mm3[] mm3VarArr = nm3Var.f;
        dx5Var = ((e) nm3Var).parentLayout;
        if (((ActionBarLayout) dx5Var).i() || a()) {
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
            if (this.b && (!nm3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    mm3VarArr[0].setTranslationX(0.0f);
                    mm3VarArr[1].setTranslationX(nm3Var.r ? mm3VarArr[0].getMeasuredWidth() : -mm3VarArr[0].getMeasuredWidth());
                    nm3Var.e.j(0.0f, mm3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    mm3VarArr[0].setTranslationX(x);
                    if (nm3Var.r) {
                        mm3VarArr[1].setTranslationX(mm3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        mm3VarArr[1].setTranslationX(x - mm3VarArr[0].getMeasuredWidth());
                    }
                    nm3Var.e.j(Math.abs(x) / mm3VarArr[0].getMeasuredWidth(), mm3VarArr[1].f);
                }
            } else if (Math.abs(x) >= cn.d1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, nm3Var.w);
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
                float x2 = mm3VarArr[0].getX();
                nm3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) mm3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                nm3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = nm3Var.r;
                    AnimatorSet animatorSet = nm3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(mm3VarArr[0], (Property<mm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(mm3VarArr[1], (Property<mm3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(mm3VarArr[0], (Property<mm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(mm3VarArr[1], (Property<mm3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = mm3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = nm3Var.r;
                    AnimatorSet animatorSet2 = nm3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(mm3VarArr[0], (Property<mm3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(mm3VarArr[1], (Property<mm3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(mm3VarArr[0], (Property<mm3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(mm3VarArr[1], (Property<mm3, Float>) property, 0.0f));
                    }
                }
                nm3Var.h.setInterpolator(nm3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                nm3Var.h.setDuration(Math.max(v28.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                nm3Var.h.addListener(new xi2(this, (byte) 10));
                nm3Var.h.start();
                nm3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) nm3Var).actionBar;
                aVar.setEnabled(true);
                nm3Var.e.setEnabled(true);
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
