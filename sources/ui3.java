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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ui3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ wi3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui3(wi3 wi3Var, Context context) {
        super(context);
        this.n = wi3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        wi3 wi3Var = this.n;
        vi3[] vi3VarArr = wi3Var.f;
        if (!wi3Var.n) {
            return false;
        }
        if (!wi3Var.s) {
            if (Math.abs(vi3VarArr[1].getTranslationX()) < 1.0f) {
                vi3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (wi3Var.r ? -1 : 1));
                vi3VarArr[1].setTranslationX(0.0f);
                animatorSet = wi3Var.h;
                if (animatorSet != null) {
                }
                wi3Var.n = false;
            }
            return wi3Var.n;
        }
        if (Math.abs(vi3VarArr[0].getTranslationX()) < 1.0f) {
            vi3VarArr[0].setTranslationX(0.0f);
            vi3VarArr[1].setTranslationX(vi3VarArr[0].getMeasuredWidth() * (wi3Var.r ? 1 : -1));
            animatorSet = wi3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                wi3Var.h = null;
            }
            wi3Var.n = false;
        }
        return wi3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        wi3 wi3Var = this.n;
        vi3[] vi3VarArr = wi3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = wi3Var.e;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) wi3Var).actionBar;
        aVar.setEnabled(false);
        wi3Var.e.setEnabled(false);
        vi3 vi3Var = vi3VarArr[1];
        vi3Var.f = i;
        vi3Var.setVisibility(0);
        wi3Var.r = z;
        wi3Var.s0(true);
        if (z) {
            vi3VarArr[1].setTranslationX(vi3VarArr[0].getMeasuredWidth());
            return true;
        }
        vi3VarArr[1].setTranslationX(-vi3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dr5 dr5Var;
        dr5 dr5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        wi3 wi3Var = this.n;
        dr5Var = ((e) wi3Var).parentLayout;
        if (dr5Var != null) {
            dr5Var2 = ((e) wi3Var).parentLayout;
            aVar = ((e) wi3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) wi3Var).actionBar;
            ((ActionBarLayout) dr5Var2).n(canvas, ov7.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        wi3 wi3Var = this.n;
        Paint paint = wi3Var.d;
        paint.setColor(vxb.v0(null, vxb.X5, false));
        aVar = ((e) wi3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) wi3Var).actionBar;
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
        wi3 wi3Var = this.n;
        vi3[] vi3VarArr = wi3Var.f;
        aVar = ((e) wi3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) wi3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < vi3VarArr.length; i3++) {
            vi3 vi3Var = vi3VarArr[i3];
            if (vi3Var != null) {
                ag9 ag9Var = vi3Var.d;
                if (ag9Var != null) {
                    vi3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) ag9Var.getLayoutParams()).topMargin, 0, 0);
                }
                tc9 tc9Var = vi3VarArr[i3].e;
                if (tc9Var != null) {
                    tc9Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        nm3 nm3Var = wi3Var.a;
        nm3Var.q4 = measuredHeight;
        nm3Var.c3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) wi3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dr5 dr5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        wi3 wi3Var = this.n;
        vi3[] vi3VarArr = wi3Var.f;
        dr5Var = ((e) wi3Var).parentLayout;
        if (((ActionBarLayout) dr5Var).h() || a()) {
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
            if (this.b && (!wi3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    vi3VarArr[0].setTranslationX(0.0f);
                    vi3VarArr[1].setTranslationX(wi3Var.r ? vi3VarArr[0].getMeasuredWidth() : -vi3VarArr[0].getMeasuredWidth());
                    wi3Var.e.j(0.0f, vi3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    vi3VarArr[0].setTranslationX(x);
                    if (wi3Var.r) {
                        vi3VarArr[1].setTranslationX(vi3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        vi3VarArr[1].setTranslationX(x - vi3VarArr[0].getMeasuredWidth());
                    }
                    wi3Var.e.j(Math.abs(x) / vi3VarArr[0].getMeasuredWidth(), vi3VarArr[1].f);
                }
            } else if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, wi3Var.w);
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
                float x2 = vi3VarArr[0].getX();
                wi3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) vi3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                wi3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = wi3Var.r;
                    AnimatorSet animatorSet = wi3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(vi3VarArr[0], (Property<vi3, Float>) property, 0.0f), ObjectAnimator.ofFloat(vi3VarArr[1], (Property<vi3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(vi3VarArr[0], (Property<vi3, Float>) property, 0.0f), ObjectAnimator.ofFloat(vi3VarArr[1], (Property<vi3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = vi3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = wi3Var.r;
                    AnimatorSet animatorSet2 = wi3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(vi3VarArr[0], (Property<vi3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(vi3VarArr[1], (Property<vi3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(vi3VarArr[0], (Property<vi3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(vi3VarArr[1], (Property<vi3, Float>) property, 0.0f));
                    }
                }
                wi3Var.h.setInterpolator(wi3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                wi3Var.h.setDuration(Math.max(ov7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                wi3Var.h.addListener(new zi2(this, (byte) 7));
                wi3Var.h.start();
                wi3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) wi3Var).actionBar;
                aVar.setEnabled(true);
                wi3Var.e.setEnabled(true);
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
