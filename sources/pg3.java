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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pg3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ rg3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg3(rg3 rg3Var, Context context) {
        super(context);
        this.n = rg3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        rg3 rg3Var = this.n;
        qg3[] qg3VarArr = rg3Var.f;
        if (!rg3Var.n) {
            return false;
        }
        if (!rg3Var.s) {
            if (Math.abs(qg3VarArr[1].getTranslationX()) < 1.0f) {
                qg3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (rg3Var.r ? -1 : 1));
                qg3VarArr[1].setTranslationX(0.0f);
                animatorSet = rg3Var.h;
                if (animatorSet != null) {
                }
                rg3Var.n = false;
            }
            return rg3Var.n;
        }
        if (Math.abs(qg3VarArr[0].getTranslationX()) < 1.0f) {
            qg3VarArr[0].setTranslationX(0.0f);
            qg3VarArr[1].setTranslationX(qg3VarArr[0].getMeasuredWidth() * (rg3Var.r ? 1 : -1));
            animatorSet = rg3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                rg3Var.h = null;
            }
            rg3Var.n = false;
        }
        return rg3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        rg3 rg3Var = this.n;
        qg3[] qg3VarArr = rg3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = rg3Var.e;
        int i = scrollSlidingTextTabStrip.S.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) rg3Var).actionBar;
        aVar.setEnabled(false);
        rg3Var.e.setEnabled(false);
        qg3 qg3Var = qg3VarArr[1];
        qg3Var.f = i;
        qg3Var.setVisibility(0);
        rg3Var.r = z;
        rg3Var.z0(true);
        if (z) {
            qg3VarArr[1].setTranslationX(qg3VarArr[0].getMeasuredWidth());
            return true;
        }
        qg3VarArr[1].setTranslationX(-qg3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hm5 hm5Var;
        hm5 hm5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        rg3 rg3Var = this.n;
        hm5Var = ((e) rg3Var).parentLayout;
        if (hm5Var != null) {
            hm5Var2 = ((e) rg3Var).parentLayout;
            aVar = ((e) rg3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) rg3Var).actionBar;
            ((ActionBarLayout) hm5Var2).o(canvas, jq7.d4, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        rg3 rg3Var = this.n;
        Paint paint = rg3Var.d;
        paint.setColor(eve.v0(null, eve.X5, false));
        aVar = ((e) rg3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) rg3Var).actionBar;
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
        rg3 rg3Var = this.n;
        qg3[] qg3VarArr = rg3Var.f;
        aVar = ((e) rg3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) rg3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < qg3VarArr.length; i3++) {
            qg3 qg3Var = qg3VarArr[i3];
            if (qg3Var != null) {
                a89 a89Var = qg3Var.d;
                if (a89Var != null) {
                    qg3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) a89Var.getLayoutParams()).topMargin, 0, 0);
                }
                b78 b78Var = qg3VarArr[i3].e;
                if (b78Var != null) {
                    b78Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        dk3 dk3Var = rg3Var.a;
        dk3Var.t4 = measuredHeight;
        dk3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) rg3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hm5 hm5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        rg3 rg3Var = this.n;
        qg3[] qg3VarArr = rg3Var.f;
        hm5Var = ((e) rg3Var).parentLayout;
        if (((ActionBarLayout) hm5Var).i() || a()) {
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
            if (this.b && (!rg3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    qg3VarArr[0].setTranslationX(0.0f);
                    qg3VarArr[1].setTranslationX(rg3Var.r ? qg3VarArr[0].getMeasuredWidth() : -qg3VarArr[0].getMeasuredWidth());
                    rg3Var.e.j(0.0f, qg3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    qg3VarArr[0].setTranslationX(x);
                    if (rg3Var.r) {
                        qg3VarArr[1].setTranslationX(qg3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        qg3VarArr[1].setTranslationX(x - qg3VarArr[0].getMeasuredWidth());
                    }
                    rg3Var.e.j(Math.abs(x) / qg3VarArr[0].getMeasuredWidth(), qg3VarArr[1].f);
                }
            } else if (Math.abs(x) >= pm.d1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, rg3Var.w);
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
                float x2 = qg3VarArr[0].getX();
                rg3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) qg3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                rg3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = rg3Var.r;
                    AnimatorSet animatorSet = rg3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(qg3VarArr[0], (Property<qg3, Float>) property, 0.0f), ObjectAnimator.ofFloat(qg3VarArr[1], (Property<qg3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(qg3VarArr[0], (Property<qg3, Float>) property, 0.0f), ObjectAnimator.ofFloat(qg3VarArr[1], (Property<qg3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = qg3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = rg3Var.r;
                    AnimatorSet animatorSet2 = rg3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(qg3VarArr[0], (Property<qg3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(qg3VarArr[1], (Property<qg3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(qg3VarArr[0], (Property<qg3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(qg3VarArr[1], (Property<qg3, Float>) property, 0.0f));
                    }
                }
                rg3Var.h.setInterpolator(rg3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (pm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                rg3Var.h.setDuration(Math.max(jq7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                rg3Var.h.addListener(new ve2(this, (byte) 9));
                rg3Var.h.start();
                rg3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) rg3Var).actionBar;
                aVar.setEnabled(true);
                rg3Var.e.setEnabled(true);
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
