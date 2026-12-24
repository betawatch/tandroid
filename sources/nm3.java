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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nm3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ pm3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm3(pm3 pm3Var, Context context) {
        super(context);
        this.n = pm3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        pm3 pm3Var = this.n;
        om3[] om3VarArr = pm3Var.f;
        if (!pm3Var.n) {
            return false;
        }
        if (!pm3Var.s) {
            if (Math.abs(om3VarArr[1].getTranslationX()) < 1.0f) {
                om3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (pm3Var.r ? -1 : 1));
                om3VarArr[1].setTranslationX(0.0f);
                animatorSet = pm3Var.h;
                if (animatorSet != null) {
                }
                pm3Var.n = false;
            }
            return pm3Var.n;
        }
        if (Math.abs(om3VarArr[0].getTranslationX()) < 1.0f) {
            om3VarArr[0].setTranslationX(0.0f);
            om3VarArr[1].setTranslationX(om3VarArr[0].getMeasuredWidth() * (pm3Var.r ? 1 : -1));
            animatorSet = pm3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                pm3Var.h = null;
            }
            pm3Var.n = false;
        }
        return pm3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        pm3 pm3Var = this.n;
        om3[] om3VarArr = pm3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = pm3Var.e;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) pm3Var).actionBar;
        aVar.setEnabled(false);
        pm3Var.e.setEnabled(false);
        om3 om3Var = om3VarArr[1];
        om3Var.f = i;
        om3Var.setVisibility(0);
        pm3Var.r = z;
        pm3Var.z0(true);
        if (z) {
            om3VarArr[1].setTranslationX(om3VarArr[0].getMeasuredWidth());
            return true;
        }
        om3VarArr[1].setTranslationX(-om3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hx5 hx5Var;
        hx5 hx5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        pm3 pm3Var = this.n;
        hx5Var = ((e) pm3Var).parentLayout;
        if (hx5Var != null) {
            hx5Var2 = ((e) pm3Var).parentLayout;
            aVar = ((e) pm3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) pm3Var).actionBar;
            ((ActionBarLayout) hx5Var2).o(canvas, j38.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        pm3 pm3Var = this.n;
        Paint paint = pm3Var.d;
        paint.setColor(l8c.v0(null, l8c.X5, false));
        aVar = ((e) pm3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) pm3Var).actionBar;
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
        pm3 pm3Var = this.n;
        om3[] om3VarArr = pm3Var.f;
        aVar = ((e) pm3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) pm3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < om3VarArr.length; i3++) {
            om3 om3Var = om3VarArr[i3];
            if (om3Var != null) {
                uo9 uo9Var = om3Var.d;
                if (uo9Var != null) {
                    om3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) uo9Var.getLayoutParams()).topMargin, 0, 0);
                }
                bea beaVar = om3VarArr[i3].e;
                if (beaVar != null) {
                    beaVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        gq3 gq3Var = pm3Var.a;
        gq3Var.t4 = measuredHeight;
        gq3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) pm3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hx5 hx5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        pm3 pm3Var = this.n;
        om3[] om3VarArr = pm3Var.f;
        hx5Var = ((e) pm3Var).parentLayout;
        if (((ActionBarLayout) hx5Var).i() || a()) {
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
            if (this.b && (!pm3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    om3VarArr[0].setTranslationX(0.0f);
                    om3VarArr[1].setTranslationX(pm3Var.r ? om3VarArr[0].getMeasuredWidth() : -om3VarArr[0].getMeasuredWidth());
                    pm3Var.e.j(0.0f, om3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    om3VarArr[0].setTranslationX(x);
                    if (pm3Var.r) {
                        om3VarArr[1].setTranslationX(om3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        om3VarArr[1].setTranslationX(x - om3VarArr[0].getMeasuredWidth());
                    }
                    pm3Var.e.j(Math.abs(x) / om3VarArr[0].getMeasuredWidth(), om3VarArr[1].f);
                }
            } else if (Math.abs(x) >= cn.d1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, pm3Var.w);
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
                float x2 = om3VarArr[0].getX();
                pm3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) om3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                pm3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = pm3Var.r;
                    AnimatorSet animatorSet = pm3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(om3VarArr[0], (Property<om3, Float>) property, 0.0f), ObjectAnimator.ofFloat(om3VarArr[1], (Property<om3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(om3VarArr[0], (Property<om3, Float>) property, 0.0f), ObjectAnimator.ofFloat(om3VarArr[1], (Property<om3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = om3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = pm3Var.r;
                    AnimatorSet animatorSet2 = pm3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(om3VarArr[0], (Property<om3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(om3VarArr[1], (Property<om3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(om3VarArr[0], (Property<om3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(om3VarArr[1], (Property<om3, Float>) property, 0.0f));
                    }
                }
                pm3Var.h.setInterpolator(pm3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                pm3Var.h.setDuration(Math.max(j38.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                pm3Var.h.addListener(new zi2(this, (byte) 10));
                pm3Var.h.start();
                pm3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) pm3Var).actionBar;
                aVar.setEnabled(true);
                pm3Var.e.setEnabled(true);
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
