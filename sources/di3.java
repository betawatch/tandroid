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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class di3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final /* synthetic */ fi3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di3(fi3 fi3Var, Context context) {
        super(context);
        this.n = fi3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        AnimatorSet animatorSet;
        fi3 fi3Var = this.n;
        ei3[] ei3VarArr = fi3Var.f;
        if (!fi3Var.n) {
            return false;
        }
        if (!fi3Var.s) {
            if (Math.abs(ei3VarArr[1].getTranslationX()) < 1.0f) {
                ei3VarArr[0].setTranslationX(r1.getMeasuredWidth() * (fi3Var.r ? -1 : 1));
                ei3VarArr[1].setTranslationX(0.0f);
                animatorSet = fi3Var.h;
                if (animatorSet != null) {
                }
                fi3Var.n = false;
            }
            return fi3Var.n;
        }
        if (Math.abs(ei3VarArr[0].getTranslationX()) < 1.0f) {
            ei3VarArr[0].setTranslationX(0.0f);
            ei3VarArr[1].setTranslationX(ei3VarArr[0].getMeasuredWidth() * (fi3Var.r ? 1 : -1));
            animatorSet = fi3Var.h;
            if (animatorSet != null) {
                animatorSet.cancel();
                fi3Var.h = null;
            }
            fi3Var.n = false;
        }
        return fi3Var.n;
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        a aVar;
        fi3 fi3Var = this.n;
        ei3[] ei3VarArr = fi3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = fi3Var.e;
        int i = scrollSlidingTextTabStrip.P.get(scrollSlidingTextTabStrip.n + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) fi3Var).actionBar;
        aVar.setEnabled(false);
        fi3Var.e.setEnabled(false);
        ei3 ei3Var = ei3VarArr[1];
        ei3Var.f = i;
        ei3Var.setVisibility(0);
        fi3Var.r = z;
        fi3Var.r0(true);
        if (z) {
            ei3VarArr[1].setTranslationX(ei3VarArr[0].getMeasuredWidth());
            return true;
        }
        ei3VarArr[1].setTranslationX(-ei3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fp5 fp5Var;
        fp5 fp5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        fi3 fi3Var = this.n;
        fp5Var = ((e) fi3Var).parentLayout;
        if (fp5Var != null) {
            fp5Var2 = ((e) fi3Var).parentLayout;
            aVar = ((e) fi3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) fi3Var).actionBar;
            ((ActionBarLayout) fp5Var2).o(canvas, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        fi3 fi3Var = this.n;
        Paint paint = fi3Var.d;
        paint.setColor(svb.x0(null, svb.d6, false));
        aVar = ((e) fi3Var).actionBar;
        float measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) fi3Var).actionBar;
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
        fi3 fi3Var = this.n;
        ei3[] ei3VarArr = fi3Var.f;
        aVar = ((e) fi3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) fi3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < ei3VarArr.length; i3++) {
            ei3 ei3Var = ei3VarArr[i3];
            if (ei3Var != null) {
                ce9 ce9Var = ei3Var.d;
                if (ce9Var != null) {
                    ei3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) ce9Var.getLayoutParams()).topMargin, 0, 0);
                }
                j3a j3aVar = ei3VarArr[i3].e;
                if (j3aVar != null) {
                    j3aVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        xl3 xl3Var = fi3Var.a;
        xl3Var.q4 = measuredHeight;
        xl3Var.b3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) fi3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fp5 fp5Var;
        float f;
        float f2;
        a aVar;
        float measuredWidth;
        fi3 fi3Var = this.n;
        ei3[] ei3VarArr = fi3Var.f;
        fp5Var = ((e) fi3Var).parentLayout;
        if (((ActionBarLayout) fp5Var).h() || a()) {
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
            if (this.b && (!fi3Var.r ? x < 0 : x > 0)) {
                if (!b(motionEvent, x < 0)) {
                    this.c = true;
                    this.b = false;
                    ei3VarArr[0].setTranslationX(0.0f);
                    ei3VarArr[1].setTranslationX(fi3Var.r ? ei3VarArr[0].getMeasuredWidth() : -ei3VarArr[0].getMeasuredWidth());
                    fi3Var.e.i(0.0f, ei3VarArr[1].f);
                }
            }
            if (!this.c || this.b) {
                if (this.b) {
                    ei3VarArr[0].setTranslationX(x);
                    if (fi3Var.r) {
                        ei3VarArr[1].setTranslationX(ei3VarArr[0].getMeasuredWidth() + x);
                    } else {
                        ei3VarArr[1].setTranslationX(x - ei3VarArr[0].getMeasuredWidth());
                    }
                    fi3Var.e.i(Math.abs(x) / ei3VarArr[0].getMeasuredWidth(), ei3VarArr[1].f);
                }
            } else if (Math.abs(x) >= ul.b1(true, 0.3f) && Math.abs(x) > abs) {
                b(motionEvent, x < 0);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, fi3Var.w);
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
                float x2 = ei3VarArr[0].getX();
                fi3Var.h = new AnimatorSet();
                boolean z = Math.abs(x2) < ((float) ei3VarArr[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                fi3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z2 = fi3Var.r;
                    AnimatorSet animatorSet = fi3Var.h;
                    if (z2) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ei3VarArr[0], (Property<ei3, Float>) property, 0.0f), ObjectAnimator.ofFloat(ei3VarArr[1], (Property<ei3, Float>) property, r1.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ei3VarArr[0], (Property<ei3, Float>) property, 0.0f), ObjectAnimator.ofFloat(ei3VarArr[1], (Property<ei3, Float>) property, -r1.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = ei3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z3 = fi3Var.r;
                    AnimatorSet animatorSet2 = fi3Var.h;
                    if (z3) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ei3VarArr[0], (Property<ei3, Float>) property, -r7.getMeasuredWidth()), ObjectAnimator.ofFloat(ei3VarArr[1], (Property<ei3, Float>) property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ei3VarArr[0], (Property<ei3, Float>) property, r7.getMeasuredWidth()), ObjectAnimator.ofFloat(ei3VarArr[1], (Property<ei3, Float>) property, 0.0f));
                    }
                }
                fi3Var.h.setInterpolator(fi3.y);
                int measuredWidth2 = getMeasuredWidth();
                float f3 = measuredWidth2 / 2;
                float J = (ul.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f3) + f3;
                fi3Var.h.setDuration(Math.max(yt7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(J / r6) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                fi3Var.h.addListener(new ji2(this, (byte) 7));
                fi3Var.h.start();
                fi3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) fi3Var).actionBar;
                aVar.setEnabled(true);
                fi3Var.e.setEnabled(true);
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
