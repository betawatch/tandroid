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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fm3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ hm3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm3(hm3 hm3Var, Context context) {
        super(context);
        this.n = hm3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        hm3 hm3Var = this.n;
        gm3[] gm3VarArr = hm3Var.f;
        if (!hm3Var.n) {
            return false;
        }
        if (!hm3Var.s) {
            if (Math.abs(gm3VarArr[1].getTranslationX()) < 1.0f) {
                gm3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (hm3Var.r ? -1 : 1));
                gm3VarArr[1].setTranslationX(0.0f);
                animatorSet = hm3Var.h;
                if (animatorSet != null) {
                }
                hm3Var.n = false;
            }
            return hm3Var.n;
        }
        if (Math.abs(gm3VarArr[0].getTranslationX()) < 1.0f) {
            gm3VarArr[0].setTranslationX(0.0f);
            gm3VarArr[1].setTranslationX(gm3VarArr[0].getMeasuredWidth() * (hm3Var.r ? 1 : -1));
            animatorSet = hm3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                hm3Var.h = null;
            }
            hm3Var.n = false;
        }
        return hm3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        hm3 hm3Var = this.n;
        gm3[] gm3VarArr = hm3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = hm3Var.e;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) hm3Var).actionBar;
        aVar.setEnabled(false);
        hm3Var.e.setEnabled(false);
        gm3 gm3Var = gm3VarArr[1];
        gm3Var.f = i;
        gm3Var.setVisibility(0);
        hm3Var.r = z;
        hm3Var.z0(true);
        if (z) {
            gm3VarArr[1].setTranslationX(gm3VarArr[0].getMeasuredWidth());
            return true;
        }
        gm3VarArr[1].setTranslationX(-gm3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ww5 ww5Var;
        ww5 ww5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        hm3 hm3Var = this.n;
        ww5Var = ((e) hm3Var).parentLayout;
        if (ww5Var != null) {
            ww5Var2 = ((e) hm3Var).parentLayout;
            aVar = ((e) hm3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) hm3Var).actionBar;
            ((ActionBarLayout) ww5Var2).o(canvas, q28.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        hm3 hm3Var = this.n;
        Paint paint = hm3Var.d;
        paint.setColor(fqd.v0(null, fqd.X5, false));
        aVar = ((e) hm3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) hm3Var).actionBar;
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
        hm3 hm3Var = this.n;
        gm3[] gm3VarArr = hm3Var.f;
        aVar = ((e) hm3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) hm3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < gm3VarArr.length; i3++) {
            gm3 gm3Var = gm3VarArr[i3];
            if (gm3Var != null) {
                pn9 pn9Var = gm3Var.d;
                if (pn9Var != null) {
                    gm3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) pn9Var.getLayoutParams()).topMargin, 0, 0);
                }
                uca ucaVar = gm3VarArr[i3].e;
                if (ucaVar != null) {
                    ucaVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        yp3 yp3Var = hm3Var.a;
        yp3Var.t4 = measuredHeight;
        yp3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) hm3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ww5 ww5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        hm3 hm3Var = this.n;
        gm3[] gm3VarArr = hm3Var.f;
        ww5Var = ((e) hm3Var).parentLayout;
        if (((ActionBarLayout) ww5Var).i() || a()) {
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
            if (this.b && (!hm3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    gm3VarArr[0].setTranslationX(0.0f);
                    gm3VarArr[1].setTranslationX(hm3Var.r ? gm3VarArr[0].getMeasuredWidth() : -gm3VarArr[0].getMeasuredWidth());
                    hm3Var.e.j(0.0f, gm3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    gm3VarArr[0].setTranslationX(x);
                    if (hm3Var.r) {
                        gm3VarArr[1].setTranslationX(gm3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        gm3VarArr[1].setTranslationX(x - gm3VarArr[0].getMeasuredWidth());
                    }
                    hm3Var.e.j(Math.abs(x) / gm3VarArr[0].getMeasuredWidth(), gm3VarArr[1].f);
                }
            } else if (Math.abs(x) >= an.d1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, hm3Var.w);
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
                float x2 = gm3VarArr[0].getX();
                hm3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) gm3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                hm3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = hm3Var.r;
                    AnimatorSet animatorSet = hm3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(gm3VarArr[0], (Property<gm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(gm3VarArr[1], (Property<gm3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(gm3VarArr[0], (Property<gm3, Float>) property, 0.0f), ObjectAnimator.ofFloat(gm3VarArr[1], (Property<gm3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = gm3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = hm3Var.r;
                    AnimatorSet animatorSet2 = hm3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gm3VarArr[0], (Property<gm3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(gm3VarArr[1], (Property<gm3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gm3VarArr[0], (Property<gm3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(gm3VarArr[1], (Property<gm3, Float>) property, 0.0f));
                    }
                }
                hm3Var.h.setInterpolator(hm3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (an.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                hm3Var.h.setDuration(Math.max(q28.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                hm3Var.h.addListener(new pi2(this, (byte) 10));
                hm3Var.h.start();
                hm3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) hm3Var).actionBar;
                aVar.setEnabled(true);
                hm3Var.e.setEnabled(true);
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
