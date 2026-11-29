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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ih3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ kh3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih3(kh3 kh3Var, Context context) {
        super(context);
        this.n = kh3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        kh3 kh3Var = this.n;
        jh3[] jh3VarArr = kh3Var.f;
        if (!kh3Var.n) {
            return false;
        }
        if (!kh3Var.s) {
            if (Math.abs(jh3VarArr[1].getTranslationX()) < 1.0f) {
                jh3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (kh3Var.r ? -1 : 1));
                jh3VarArr[1].setTranslationX(0.0f);
                animatorSet = kh3Var.h;
                if (animatorSet != null) {
                }
                kh3Var.n = false;
            }
            return kh3Var.n;
        }
        if (Math.abs(jh3VarArr[0].getTranslationX()) < 1.0f) {
            jh3VarArr[0].setTranslationX(0.0f);
            jh3VarArr[1].setTranslationX(jh3VarArr[0].getMeasuredWidth() * (kh3Var.r ? 1 : -1));
            animatorSet = kh3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                kh3Var.h = null;
            }
            kh3Var.n = false;
        }
        return kh3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        kh3 kh3Var = this.n;
        jh3[] jh3VarArr = kh3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = kh3Var.e;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) kh3Var).actionBar;
        aVar.setEnabled(false);
        kh3Var.e.setEnabled(false);
        jh3 jh3Var = jh3VarArr[1];
        jh3Var.f = i;
        jh3Var.setVisibility(0);
        kh3Var.r = z;
        kh3Var.r0(true);
        if (z) {
            jh3VarArr[1].setTranslationX(jh3VarArr[0].getMeasuredWidth());
            return true;
        }
        jh3VarArr[1].setTranslationX(-jh3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qm5 qm5Var;
        qm5 qm5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        kh3 kh3Var = this.n;
        qm5Var = ((e) kh3Var).parentLayout;
        if (qm5Var != null) {
            qm5Var2 = ((e) kh3Var).parentLayout;
            aVar = ((e) kh3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) kh3Var).actionBar;
            ((ActionBarLayout) qm5Var2).o(canvas, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        kh3 kh3Var = this.n;
        Paint paint = kh3Var.d;
        paint.setColor(brb.w0(null, brb.d6, false));
        aVar = ((e) kh3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) kh3Var).actionBar;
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
        kh3 kh3Var = this.n;
        jh3[] jh3VarArr = kh3Var.f;
        aVar = ((e) kh3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) kh3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < jh3VarArr.length; i3++) {
            jh3 jh3Var = jh3VarArr[i3];
            if (jh3Var != null) {
                u99 u99Var = jh3Var.d;
                if (u99Var != null) {
                    u99Var.setPadding(0, measuredHeight, 0, 0);
                }
                az9 az9Var = jh3VarArr[i3].e;
                if (az9Var != null) {
                    az9Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) kh3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qm5 qm5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        kh3 kh3Var = this.n;
        jh3[] jh3VarArr = kh3Var.f;
        qm5Var = ((e) kh3Var).parentLayout;
        if (((ActionBarLayout) qm5Var).h() || a()) {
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
            if (this.b && (!kh3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    jh3VarArr[0].setTranslationX(0.0f);
                    jh3VarArr[1].setTranslationX(kh3Var.r ? jh3VarArr[0].getMeasuredWidth() : -jh3VarArr[0].getMeasuredWidth());
                    kh3Var.e.i(0.0f, jh3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    jh3VarArr[0].setTranslationX(x);
                    if (kh3Var.r) {
                        jh3VarArr[1].setTranslationX(jh3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        jh3VarArr[1].setTranslationX(x - jh3VarArr[0].getMeasuredWidth());
                    }
                    kh3Var.e.i(Math.abs(x) / jh3VarArr[0].getMeasuredWidth(), jh3VarArr[1].f);
                }
            } else if (Math.abs(x) >= hm.Z0(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, kh3Var.w);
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
                float x2 = jh3VarArr[0].getX();
                kh3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) jh3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                kh3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = kh3Var.r;
                    AnimatorSet animatorSet = kh3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jh3VarArr[0], (Property<jh3, Float>) property, 0.0f), ObjectAnimator.ofFloat(jh3VarArr[1], (Property<jh3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jh3VarArr[0], (Property<jh3, Float>) property, 0.0f), ObjectAnimator.ofFloat(jh3VarArr[1], (Property<jh3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = jh3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = kh3Var.r;
                    AnimatorSet animatorSet2 = kh3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jh3VarArr[0], (Property<jh3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(jh3VarArr[1], (Property<jh3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jh3VarArr[0], (Property<jh3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(jh3VarArr[1], (Property<jh3, Float>) property, 0.0f));
                    }
                }
                kh3Var.h.setInterpolator(kh3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float I = (hm.I(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                kh3Var.h.setDuration(Math.max(op7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(I / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                kh3Var.h.addListener(new wh2(this, (byte) 7));
                kh3Var.h.start();
                kh3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) kh3Var).actionBar;
                aVar.setEnabled(true);
                kh3Var.e.setEnabled(true);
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
