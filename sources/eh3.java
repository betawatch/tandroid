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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class eh3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ gh3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh3(gh3 gh3Var, Context context) {
        super(context);
        this.n = gh3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        gh3 gh3Var = this.n;
        fh3[] fh3VarArr = gh3Var.f;
        if (!gh3Var.n) {
            return false;
        }
        if (!gh3Var.s) {
            if (Math.abs(fh3VarArr[1].getTranslationX()) < 1.0f) {
                fh3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (gh3Var.r ? -1 : 1));
                fh3VarArr[1].setTranslationX(0.0f);
                animatorSet = gh3Var.h;
                if (animatorSet != null) {
                }
                gh3Var.n = false;
            }
            return gh3Var.n;
        }
        if (Math.abs(fh3VarArr[0].getTranslationX()) < 1.0f) {
            fh3VarArr[0].setTranslationX(0.0f);
            fh3VarArr[1].setTranslationX(fh3VarArr[0].getMeasuredWidth() * (gh3Var.r ? 1 : -1));
            animatorSet = gh3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                gh3Var.h = null;
            }
            gh3Var.n = false;
        }
        return gh3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        gh3 gh3Var = this.n;
        fh3[] fh3VarArr = gh3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = gh3Var.e;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) gh3Var).actionBar;
        aVar.setEnabled(false);
        gh3Var.e.setEnabled(false);
        fh3 fh3Var = fh3VarArr[1];
        fh3Var.f = i;
        fh3Var.setVisibility(0);
        gh3Var.r = z;
        gh3Var.q0(true);
        if (z) {
            fh3VarArr[1].setTranslationX(fh3VarArr[0].getMeasuredWidth());
            return true;
        }
        fh3VarArr[1].setTranslationX(-fh3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xn5 xn5Var;
        xn5 xn5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        gh3 gh3Var = this.n;
        xn5Var = ((e) gh3Var).parentLayout;
        if (xn5Var != null) {
            xn5Var2 = ((e) gh3Var).parentLayout;
            aVar = ((e) gh3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) gh3Var).actionBar;
            ((ActionBarLayout) xn5Var2).o(canvas, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        gh3 gh3Var = this.n;
        Paint paint = gh3Var.d;
        paint.setColor(ctb.w0(null, ctb.d6, false));
        aVar = ((e) gh3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) gh3Var).actionBar;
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
        gh3 gh3Var = this.n;
        fh3[] fh3VarArr = gh3Var.f;
        aVar = ((e) gh3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) gh3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < fh3VarArr.length; i3++) {
            fh3 fh3Var = fh3VarArr[i3];
            if (fh3Var != null) {
                tb9 tb9Var = fh3Var.d;
                if (tb9Var != null) {
                    tb9Var.setPadding(0, measuredHeight, 0, 0);
                }
                b1a b1aVar = fh3VarArr[i3].e;
                if (b1aVar != null) {
                    b1aVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) gh3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xn5 xn5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        gh3 gh3Var = this.n;
        fh3[] fh3VarArr = gh3Var.f;
        xn5Var = ((e) gh3Var).parentLayout;
        if (((ActionBarLayout) xn5Var).h() || a()) {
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
            if (this.b && (!gh3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    fh3VarArr[0].setTranslationX(0.0f);
                    fh3VarArr[1].setTranslationX(gh3Var.r ? fh3VarArr[0].getMeasuredWidth() : -fh3VarArr[0].getMeasuredWidth());
                    gh3Var.e.i(0.0f, fh3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    fh3VarArr[0].setTranslationX(x);
                    if (gh3Var.r) {
                        fh3VarArr[1].setTranslationX(fh3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        fh3VarArr[1].setTranslationX(x - fh3VarArr[0].getMeasuredWidth());
                    }
                    gh3Var.e.i(Math.abs(x) / fh3VarArr[0].getMeasuredWidth(), fh3VarArr[1].f);
                }
            } else if (Math.abs(x) >= gl.a1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, gh3Var.w);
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
                float x2 = fh3VarArr[0].getX();
                gh3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) fh3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                gh3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = gh3Var.r;
                    AnimatorSet animatorSet = gh3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(fh3VarArr[0], (Property<fh3, Float>) property, 0.0f), ObjectAnimator.ofFloat(fh3VarArr[1], (Property<fh3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(fh3VarArr[0], (Property<fh3, Float>) property, 0.0f), ObjectAnimator.ofFloat(fh3VarArr[1], (Property<fh3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = fh3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = gh3Var.r;
                    AnimatorSet animatorSet2 = gh3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(fh3VarArr[0], (Property<fh3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(fh3VarArr[1], (Property<fh3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(fh3VarArr[0], (Property<fh3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(fh3VarArr[1], (Property<fh3, Float>) property, 0.0f));
                    }
                }
                gh3Var.h.setInterpolator(gh3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                gh3Var.h.setDuration(Math.max(nr7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                gh3Var.h.addListener(new rh2(this, (byte) 7));
                gh3Var.h.start();
                gh3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) gh3Var).actionBar;
                aVar.setEnabled(true);
                gh3Var.e.setEnabled(true);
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
