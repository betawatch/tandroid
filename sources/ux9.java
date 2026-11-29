// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class ux9 extends HorizontalScrollView {
    public boolean a;
    public LinearLayout b;
    public ValueAnimator c;
    public boolean d;
    public int e;
    public ValueAnimator f;

    public ux9(Context context) {
        super(context);
        this.e = -1;
    }

    public final void a(int i) {
        if (this.e != i) {
            this.e = i;
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (getScrollX() == i) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(getScrollX(), i);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new o69(this, (byte) 13));
            this.f.setInterpolator(r53.h);
            this.f.setDuration(250L);
            this.f.addListener(new z89((Object) this, (byte) 4));
            this.f.start();
        }
    }

    public final void b(int i, int i2) {
        int measuredWidth;
        if (getChildCount() > 0) {
            int L = hm.L(50.0f);
            if (i < getScrollX() + L) {
                measuredWidth = i - L;
            } else {
                if (i2 <= (getMeasuredWidth() - L) + getScrollX()) {
                    return;
                } else {
                    measuredWidth = (i2 - getMeasuredWidth()) + L;
                }
            }
            a(owe.b(measuredWidth, 0, getChildAt(0).getMeasuredWidth() - getMeasuredWidth()));
        }
    }

    public final void c() {
        wm wmVar;
        nm nmVar;
        q49 q49Var;
        ValueAnimator valueAnimator;
        int childCount = this.b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof zz3) {
                zz3 zz3Var = (zz3) childAt;
                boolean z = childAt.getRight() - getScrollX() > 0 && childAt.getLeft() - getScrollX() < getMeasuredWidth();
                boolean z2 = this.d && ((valueAnimator = this.c) == null || !valueAnimator.isRunning());
                if (!zz3Var.E && z && (q49Var = zz3Var.e) != null && !q49Var.l0 && !z2) {
                    zz3Var.e.O(true, 0.0f);
                    zz3Var.e.start();
                }
                if (zz3Var.E != z) {
                    zz3Var.E = z;
                    if (z) {
                        zz3Var.invalidate();
                        on8 on8Var = zz3Var.f;
                        if (on8Var != null) {
                            on8Var.invalidate();
                        }
                        on8 on8Var2 = zz3Var.f;
                        if (on8Var2 != null && (wmVar = zz3Var.x) != null && (nmVar = wmVar.k) != null) {
                            on8Var2.setImageReceiver(nmVar);
                        }
                        df0 df0Var = zz3Var.d;
                        if (df0Var != null) {
                            df0Var.invalidate();
                        }
                    } else {
                        zz3Var.b();
                    }
                    zz3Var.c();
                }
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c();
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if ((Math.abs(i2 - i4) < 2 || i2 >= getMeasuredHeight() || i2 == 0) && !this.a) {
            requestDisallowInterceptTouchEvent(false);
        }
        c();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 1) {
            motionEvent.getAction();
        }
        return super.onTouchEvent(motionEvent);
    }
}
