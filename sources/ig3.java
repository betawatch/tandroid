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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ig3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ kg3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig3(kg3 kg3Var, Context context) {
        super(context);
        this.n = kg3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        kg3 kg3Var = this.n;
        jg3[] jg3VarArr = kg3Var.f;
        if (!kg3Var.n) {
            return false;
        }
        if (!kg3Var.s) {
            if (Math.abs(jg3VarArr[1].getTranslationX()) < 1.0f) {
                jg3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (kg3Var.r ? -1 : 1));
                jg3VarArr[1].setTranslationX(0.0f);
                animatorSet = kg3Var.h;
                if (animatorSet != null) {
                }
                kg3Var.n = false;
            }
            return kg3Var.n;
        }
        if (Math.abs(jg3VarArr[0].getTranslationX()) < 1.0f) {
            jg3VarArr[0].setTranslationX(0.0f);
            jg3VarArr[1].setTranslationX(jg3VarArr[0].getMeasuredWidth() * (kg3Var.r ? 1 : -1));
            animatorSet = kg3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                kg3Var.h = null;
            }
            kg3Var.n = false;
        }
        return kg3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        kg3 kg3Var = this.n;
        jg3[] jg3VarArr = kg3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = kg3Var.e;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) kg3Var).actionBar;
        aVar.setEnabled(false);
        kg3Var.e.setEnabled(false);
        jg3 jg3Var = jg3VarArr[1];
        jg3Var.f = i;
        jg3Var.setVisibility(0);
        kg3Var.r = z;
        kg3Var.p0(true);
        if (z) {
            jg3VarArr[1].setTranslationX(jg3VarArr[0].getMeasuredWidth());
            return true;
        }
        jg3VarArr[1].setTranslationX(-jg3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vl5 vl5Var;
        vl5 vl5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        kg3 kg3Var = this.n;
        vl5Var = ((e) kg3Var).parentLayout;
        if (vl5Var != null) {
            vl5Var2 = ((e) kg3Var).parentLayout;
            aVar = ((e) kg3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) kg3Var).actionBar;
            ((ActionBarLayout) vl5Var2).o(canvas, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        kg3 kg3Var = this.n;
        Paint paint = kg3Var.d;
        paint.setColor(pqb.w0(null, pqb.d6, false));
        aVar = ((e) kg3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) kg3Var).actionBar;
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
        kg3 kg3Var = this.n;
        jg3[] jg3VarArr = kg3Var.f;
        aVar = ((e) kg3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) kg3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < jg3VarArr.length; i3++) {
            jg3 jg3Var = jg3VarArr[i3];
            if (jg3Var != null) {
                l99 l99Var = jg3Var.d;
                if (l99Var != null) {
                    l99Var.setPadding(0, measuredHeight, 0, 0);
                }
                ry9 ry9Var = jg3VarArr[i3].e;
                if (ry9Var != null) {
                    ry9Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) kg3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vl5 vl5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        kg3 kg3Var = this.n;
        jg3[] jg3VarArr = kg3Var.f;
        vl5Var = ((e) kg3Var).parentLayout;
        if (((ActionBarLayout) vl5Var).h() || a()) {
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
            if (this.b && (!kg3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    jg3VarArr[0].setTranslationX(0.0f);
                    jg3VarArr[1].setTranslationX(kg3Var.r ? jg3VarArr[0].getMeasuredWidth() : -jg3VarArr[0].getMeasuredWidth());
                    kg3Var.e.i(0.0f, jg3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    jg3VarArr[0].setTranslationX(x);
                    if (kg3Var.r) {
                        jg3VarArr[1].setTranslationX(jg3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        jg3VarArr[1].setTranslationX(x - jg3VarArr[0].getMeasuredWidth());
                    }
                    kg3Var.e.i(Math.abs(x) / jg3VarArr[0].getMeasuredWidth(), jg3VarArr[1].f);
                }
            } else if (Math.abs(x) >= gl.a1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, kg3Var.w);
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
                float x2 = jg3VarArr[0].getX();
                kg3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) jg3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                kg3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = kg3Var.r;
                    AnimatorSet animatorSet = kg3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jg3VarArr[0], (Property<jg3, Float>) property, 0.0f), ObjectAnimator.ofFloat(jg3VarArr[1], (Property<jg3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jg3VarArr[0], (Property<jg3, Float>) property, 0.0f), ObjectAnimator.ofFloat(jg3VarArr[1], (Property<jg3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = jg3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = kg3Var.r;
                    AnimatorSet animatorSet2 = kg3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jg3VarArr[0], (Property<jg3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(jg3VarArr[1], (Property<jg3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jg3VarArr[0], (Property<jg3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(jg3VarArr[1], (Property<jg3, Float>) property, 0.0f));
                    }
                }
                kg3Var.h.setInterpolator(kg3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                kg3Var.h.setDuration(Math.max(ep7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                kg3Var.h.addListener(new ln2(this, (byte) 5));
                kg3Var.h.start();
                kg3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) kg3Var).actionBar;
                aVar.setEnabled(true);
                kg3Var.e.setEnabled(true);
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
