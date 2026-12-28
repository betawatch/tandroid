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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ij3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ kj3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij3(kj3 kj3Var, Context context) {
        super(context);
        this.n = kj3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        kj3 kj3Var = this.n;
        jj3[] jj3VarArr = kj3Var.f;
        if (!kj3Var.n) {
            return false;
        }
        if (!kj3Var.s) {
            if (Math.abs(jj3VarArr[1].getTranslationX()) < 1.0f) {
                jj3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (kj3Var.r ? -1 : 1));
                jj3VarArr[1].setTranslationX(0.0f);
                animatorSet = kj3Var.h;
                if (animatorSet != null) {
                }
                kj3Var.n = false;
            }
            return kj3Var.n;
        }
        if (Math.abs(jj3VarArr[0].getTranslationX()) < 1.0f) {
            jj3VarArr[0].setTranslationX(0.0f);
            jj3VarArr[1].setTranslationX(jj3VarArr[0].getMeasuredWidth() * (kj3Var.r ? 1 : -1));
            animatorSet = kj3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                kj3Var.h = null;
            }
            kj3Var.n = false;
        }
        return kj3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        kj3 kj3Var = this.n;
        jj3[] jj3VarArr = kj3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = kj3Var.e;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) kj3Var).actionBar;
        aVar.setEnabled(false);
        kj3Var.e.setEnabled(false);
        jj3 jj3Var = jj3VarArr[1];
        jj3Var.f = i;
        jj3Var.setVisibility(0);
        kj3Var.r = z;
        kj3Var.z0(true);
        if (z) {
            jj3VarArr[1].setTranslationX(jj3VarArr[0].getMeasuredWidth());
            return true;
        }
        jj3VarArr[1].setTranslationX(-jj3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jr5 jr5Var;
        jr5 jr5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        kj3 kj3Var = this.n;
        jr5Var = ((e) kj3Var).parentLayout;
        if (jr5Var != null) {
            jr5Var2 = ((e) kj3Var).parentLayout;
            aVar = ((e) kj3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) kj3Var).actionBar;
            ((ActionBarLayout) jr5Var2).o(canvas, yv7.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        kj3 kj3Var = this.n;
        Paint paint = kj3Var.d;
        paint.setColor(aje.v0(null, aje.X5, false));
        aVar = ((e) kj3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) kj3Var).actionBar;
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
        kj3 kj3Var = this.n;
        jj3[] jj3VarArr = kj3Var.f;
        aVar = ((e) kj3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) kj3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < jj3VarArr.length; i3++) {
            jj3 jj3Var = jj3VarArr[i3];
            if (jj3Var != null) {
                kf9 kf9Var = jj3Var.d;
                if (kf9Var != null) {
                    jj3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) kf9Var.getLayoutParams()).topMargin, 0, 0);
                }
                sc8 sc8Var = jj3VarArr[i3].e;
                if (sc8Var != null) {
                    sc8Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        zm3 zm3Var = kj3Var.a;
        zm3Var.t4 = measuredHeight;
        zm3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) kj3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jr5 jr5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        kj3 kj3Var = this.n;
        jj3[] jj3VarArr = kj3Var.f;
        jr5Var = ((e) kj3Var).parentLayout;
        if (((ActionBarLayout) jr5Var).i() || a()) {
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
            if (this.b && (!kj3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    jj3VarArr[0].setTranslationX(0.0f);
                    jj3VarArr[1].setTranslationX(kj3Var.r ? jj3VarArr[0].getMeasuredWidth() : -jj3VarArr[0].getMeasuredWidth());
                    kj3Var.e.j(0.0f, jj3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    jj3VarArr[0].setTranslationX(x);
                    if (kj3Var.r) {
                        jj3VarArr[1].setTranslationX(jj3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        jj3VarArr[1].setTranslationX(x - jj3VarArr[0].getMeasuredWidth());
                    }
                    kj3Var.e.j(Math.abs(x) / jj3VarArr[0].getMeasuredWidth(), jj3VarArr[1].f);
                }
            } else if (Math.abs(x) >= nm.d1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, kj3Var.w);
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
                float x2 = jj3VarArr[0].getX();
                kj3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) jj3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                kj3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = kj3Var.r;
                    AnimatorSet animatorSet = kj3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jj3VarArr[0], (Property<jj3, Float>) property, 0.0f), ObjectAnimator.ofFloat(jj3VarArr[1], (Property<jj3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jj3VarArr[0], (Property<jj3, Float>) property, 0.0f), ObjectAnimator.ofFloat(jj3VarArr[1], (Property<jj3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = jj3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = kj3Var.r;
                    AnimatorSet animatorSet2 = kj3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jj3VarArr[0], (Property<jj3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(jj3VarArr[1], (Property<jj3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jj3VarArr[0], (Property<jj3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(jj3VarArr[1], (Property<jj3, Float>) property, 0.0f));
                    }
                }
                kj3Var.h.setInterpolator(kj3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (nm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                kj3Var.h.setDuration(Math.max(yv7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                kj3Var.h.addListener(new ch2(this, (byte) 9));
                kj3Var.h.start();
                kj3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) kj3Var).actionBar;
                aVar.setEnabled(true);
                kj3Var.e.setEnabled(true);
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
