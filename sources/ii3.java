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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ii3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ ki3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii3(ki3 ki3Var, Context context) {
        super(context);
        this.n = ki3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        ki3 ki3Var = this.n;
        ji3[] ji3VarArr = ki3Var.f;
        if (!ki3Var.n) {
            return false;
        }
        if (!ki3Var.s) {
            if (Math.abs(ji3VarArr[1].getTranslationX()) < 1.0f) {
                ji3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (ki3Var.r ? -1 : 1));
                ji3VarArr[1].setTranslationX(0.0f);
                animatorSet = ki3Var.h;
                if (animatorSet != null) {
                }
                ki3Var.n = false;
            }
            return ki3Var.n;
        }
        if (Math.abs(ji3VarArr[0].getTranslationX()) < 1.0f) {
            ji3VarArr[0].setTranslationX(0.0f);
            ji3VarArr[1].setTranslationX(ji3VarArr[0].getMeasuredWidth() * (ki3Var.r ? 1 : -1));
            animatorSet = ki3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                ki3Var.h = null;
            }
            ki3Var.n = false;
        }
        return ki3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        ki3 ki3Var = this.n;
        ji3[] ji3VarArr = ki3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ki3Var.e;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) ki3Var).actionBar;
        aVar.setEnabled(false);
        ki3Var.e.setEnabled(false);
        ji3 ji3Var = ji3VarArr[1];
        ji3Var.f = i;
        ji3Var.setVisibility(0);
        ki3Var.r = z;
        ki3Var.s0(true);
        if (z) {
            ji3VarArr[1].setTranslationX(ji3VarArr[0].getMeasuredWidth());
            return true;
        }
        ji3VarArr[1].setTranslationX(-ji3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        iq5 iq5Var;
        iq5 iq5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        ki3 ki3Var = this.n;
        iq5Var = ((e) ki3Var).parentLayout;
        if (iq5Var != null) {
            iq5Var2 = ((e) ki3Var).parentLayout;
            aVar = ((e) ki3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) ki3Var).actionBar;
            ((ActionBarLayout) iq5Var2).n(canvas, ru7.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        ki3 ki3Var = this.n;
        Paint paint = ki3Var.d;
        paint.setColor(jwb.x0(null, jwb.d6, false));
        aVar = ((e) ki3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ki3Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + measuredHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return a() || this.n.e.I || onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        ki3 ki3Var = this.n;
        ji3[] ji3VarArr = ki3Var.f;
        aVar = ((e) ki3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) ki3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < ji3VarArr.length; i3++) {
            ji3 ji3Var = ji3VarArr[i3];
            if (ji3Var != null) {
                ye9 ye9Var = ji3Var.d;
                if (ye9Var != null) {
                    ji3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) ye9Var.getLayoutParams()).topMargin, 0, 0);
                }
                k3a k3aVar = ji3VarArr[i3].e;
                if (k3aVar != null) {
                    k3aVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        am3 am3Var = ki3Var.a;
        am3Var.q4 = measuredHeight;
        am3Var.c3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) ki3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        iq5 iq5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        ki3 ki3Var = this.n;
        ji3[] ji3VarArr = ki3Var.f;
        iq5Var = ((e) ki3Var).parentLayout;
        if (((ActionBarLayout) iq5Var).h() || a()) {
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
            if (this.b && (!ki3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    ji3VarArr[0].setTranslationX(0.0f);
                    ji3VarArr[1].setTranslationX(ki3Var.r ? ji3VarArr[0].getMeasuredWidth() : -ji3VarArr[0].getMeasuredWidth());
                    ki3Var.e.j(0.0f, ji3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    ji3VarArr[0].setTranslationX(x);
                    if (ki3Var.r) {
                        ji3VarArr[1].setTranslationX(ji3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        ji3VarArr[1].setTranslationX(x - ji3VarArr[0].getMeasuredWidth());
                    }
                    ki3Var.e.j(Math.abs(x) / ji3VarArr[0].getMeasuredWidth(), ji3VarArr[1].f);
                }
            } else if (Math.abs(x) >= am.c1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, ki3Var.w);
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
                float x2 = ji3VarArr[0].getX();
                ki3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) ji3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                ki3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = ki3Var.r;
                    AnimatorSet animatorSet = ki3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ji3VarArr[0], (Property<ji3, Float>) property, 0.0f), ObjectAnimator.ofFloat(ji3VarArr[1], (Property<ji3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ji3VarArr[0], (Property<ji3, Float>) property, 0.0f), ObjectAnimator.ofFloat(ji3VarArr[1], (Property<ji3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = ji3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = ki3Var.r;
                    AnimatorSet animatorSet2 = ki3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ji3VarArr[0], (Property<ji3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(ji3VarArr[1], (Property<ji3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ji3VarArr[0], (Property<ji3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(ji3VarArr[1], (Property<ji3, Float>) property, 0.0f));
                    }
                }
                ki3Var.h.setInterpolator(ki3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (am.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                ki3Var.h.setDuration(Math.max(ru7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                ki3Var.h.addListener(new ni2(this, (byte) 7));
                ki3Var.h.start();
                ki3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) ki3Var).actionBar;
                aVar.setEnabled(true);
                ki3Var.e.setEnabled(true);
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
