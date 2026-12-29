// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ts1 extends ChatActivityEnterView {
    public int A9;
    public int B9;
    public int C9;
    public final /* synthetic */ yv1 D9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(yv1 yv1Var, Activity activity, uwa uwaVar, yv1 yv1Var2, boolean z, ule uleVar) {
        super(activity, uwaVar, yv1Var2, z, uleVar);
        this.D9 = yv1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean A1() {
        return this.D9.k6;
    }

    public final void A3() {
        a aVar;
        i63 i63Var;
        i63 i63Var2;
        yv1 yv1Var = this.D9;
        aVar = ((e) yv1Var).actionBar;
        final byte b = 0;
        if (aVar.D() || yv1Var.m8()) {
            ValueAnimator valueAnimator = yv1Var.W9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = yv1Var.V9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            yv1Var.h0 = 0;
            this.f4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = yv1Var.h0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.A9 == yv1Var.q1.getMeasuredHeight()) {
            int i2 = (this.L2 + yv1Var.h0) - backgroundTop;
            setAnimatedTop(i2);
            this.q2.invalidate();
            ValueAnimator valueAnimator3 = yv1Var.V9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                yv1Var.V9.cancel();
            }
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                this.y2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + this.L2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            yv1Var.V9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ss1
                public final /* synthetic */ ts1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    ts1 ts1Var = this.b;
                    switch (b3) {
                        case 0:
                            yv1 yv1Var2 = ts1Var.D9;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            ts1Var.setAnimatedTop((int) floatValue);
                            View view2 = ts1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                yv1Var2.W7();
                                yv1Var2.Y7();
                            } else {
                                ts1Var.y2.setTranslationY(((1.0f - ts1Var.getTopViewEnterProgress()) * ts1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            ts1Var.q2.invalidate();
                            ts1Var.invalidate();
                            break;
                        default:
                            ts1Var.I0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            yv1Var.V9.addListener(new sz0(this, (byte) 9));
            yv1Var.V9.setDuration(J0());
            ValueAnimator valueAnimator4 = yv1Var.V9;
            i63 i63Var3 = rc2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (i63Var2 = this.J1) != null) {
                i63Var3 = i63Var2;
            }
            valueAnimator4.setInterpolator(i63Var3);
            yv1Var.V9.setStartDelay(getLineAnimationDelay());
            if (!yv1Var.U9) {
                yv1Var.V9.start();
            }
            yv1Var.W7();
            yv1Var.Y7();
            yv1Var.h0 = 0;
        } else if (this.A9 != yv1Var.q1.getMeasuredHeight()) {
            yv1Var.h0 = 0;
        }
        if (this.f4) {
            float scrollY = (this.C9 - this.I0.getScrollY()) + (this.B9 - this.I0.getMeasuredHeight());
            vy1 vy1Var = this.I0;
            vy1Var.setOffsetY(vy1Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ss1
                public final /* synthetic */ ts1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    ts1 ts1Var = this.b;
                    switch (b3) {
                        case 0:
                            yv1 yv1Var2 = ts1Var.D9;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            ts1Var.setAnimatedTop((int) floatValue);
                            View view2 = ts1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                yv1Var2.W7();
                                yv1Var2.Y7();
                            } else {
                                ts1Var.y2.setTranslationY(((1.0f - ts1Var.getTopViewEnterProgress()) * ts1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            ts1Var.q2.invalidate();
                            ts1Var.invalidate();
                            break;
                        default:
                            ts1Var.I0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = yv1Var.W9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            yv1Var.W9 = ofFloat2;
            ofFloat2.setDuration(J0());
            i63 i63Var4 = rc2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (i63Var = this.J1) != null) {
                i63Var4 = i63Var;
            }
            ofFloat2.setInterpolator(i63Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.f4 = false;
        }
        this.A9 = yv1Var.q1.getMeasuredHeight();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void U0(boolean z) {
        super.U0(z);
        yv1 yv1Var = this.D9;
        hn1 hn1Var = yv1Var.vc;
        if (hn1Var != null) {
            nm.h3(hn1Var);
            yv1Var.vc = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        this.D9.J5();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void n1(int i, int i2) {
        a aVar;
        a aVar2;
        yv1 yv1Var = this.D9;
        if (yv1Var.e0 != null) {
            if (yv1Var.E0 != null) {
                if (yv1Var.nb > 0.0f) {
                    return;
                }
                aVar = ((e) yv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) yv1Var).actionBar;
                    if (aVar2.D()) {
                        return;
                    }
                }
            }
            this.f4 = true;
            this.B9 = this.I0.getMeasuredHeight();
            this.C9 = this.I0.getScrollY();
            yv1Var.q1.invalidate();
            yv1Var.h0 = yv1Var.e0.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.D9.ld();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        yv1 yv1Var = this.D9;
        cmi cmiVar = yv1Var.Sd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !yv1Var.Id) {
            z = true;
        }
        cmiVar.s(1, z2, z);
        yv1Var.ld();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void u1() {
        if (this.D9.ob != null) {
            return;
        }
        super.u1();
    }
}
