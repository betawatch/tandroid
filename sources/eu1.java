// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eu1 extends ChatActivityEnterView {
    public int A9;
    public int B9;
    public int C9;
    public final /* synthetic */ rx1 D9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu1(rx1 rx1Var, Activity activity, b6b b6bVar, rx1 rx1Var2, boolean z, krd krdVar) {
        super(activity, b6bVar, rx1Var2, z, krdVar);
        this.D9 = rx1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean A1() {
        return this.D9.k6;
    }

    public final void A3() {
        a aVar;
        d93 d93Var;
        d93 d93Var2;
        rx1 rx1Var = this.D9;
        aVar = ((e) rx1Var).actionBar;
        final byte b = 0;
        if (aVar.D() || rx1Var.m8()) {
            ValueAnimator valueAnimator = rx1Var.W9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = rx1Var.V9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            rx1Var.h0 = 0;
            this.f4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = rx1Var.h0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.A9 == rx1Var.q1.getMeasuredHeight()) {
            int i2 = (this.L2 + rx1Var.h0) - backgroundTop;
            setAnimatedTop(i2);
            this.q2.invalidate();
            ValueAnimator valueAnimator3 = rx1Var.V9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                rx1Var.V9.cancel();
            }
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                this.y2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + this.L2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            rx1Var.V9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: du1
                public final /* synthetic */ eu1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    eu1 eu1Var = this.b;
                    switch (b3) {
                        case 0:
                            rx1 rx1Var2 = eu1Var.D9;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            eu1Var.setAnimatedTop((int) floatValue);
                            View view2 = eu1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                rx1Var2.W7();
                                rx1Var2.Y7();
                            } else {
                                eu1Var.y2.setTranslationY(((1.0f - eu1Var.getTopViewEnterProgress()) * eu1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            eu1Var.q2.invalidate();
                            eu1Var.invalidate();
                            break;
                        default:
                            eu1Var.I0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            rx1Var.V9.addListener(new k01(this, (byte) 10));
            rx1Var.V9.setDuration(J0());
            ValueAnimator valueAnimator4 = rx1Var.V9;
            d93 d93Var3 = ye2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (d93Var2 = this.J1) != null) {
                d93Var3 = d93Var2;
            }
            valueAnimator4.setInterpolator(d93Var3);
            rx1Var.V9.setStartDelay(getLineAnimationDelay());
            if (!rx1Var.U9) {
                rx1Var.V9.start();
            }
            rx1Var.W7();
            rx1Var.Y7();
            rx1Var.h0 = 0;
        } else if (this.A9 != rx1Var.q1.getMeasuredHeight()) {
            rx1Var.h0 = 0;
        }
        if (this.f4) {
            float scrollY = (this.C9 - this.I0.getScrollY()) + (this.B9 - this.I0.getMeasuredHeight());
            p02 p02Var = this.I0;
            p02Var.setOffsetY(p02Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: du1
                public final /* synthetic */ eu1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    eu1 eu1Var = this.b;
                    switch (b3) {
                        case 0:
                            rx1 rx1Var2 = eu1Var.D9;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            eu1Var.setAnimatedTop((int) floatValue);
                            View view2 = eu1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                rx1Var2.W7();
                                rx1Var2.Y7();
                            } else {
                                eu1Var.y2.setTranslationY(((1.0f - eu1Var.getTopViewEnterProgress()) * eu1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            eu1Var.q2.invalidate();
                            eu1Var.invalidate();
                            break;
                        default:
                            eu1Var.I0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = rx1Var.W9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            rx1Var.W9 = ofFloat2;
            ofFloat2.setDuration(J0());
            d93 d93Var4 = ye2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (d93Var = this.J1) != null) {
                d93Var4 = d93Var;
            }
            ofFloat2.setInterpolator(d93Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.f4 = false;
        }
        this.A9 = rx1Var.q1.getMeasuredHeight();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void U0(boolean z) {
        super.U0(z);
        rx1 rx1Var = this.D9;
        ro1 ro1Var = rx1Var.vc;
        if (ro1Var != null) {
            an.h3(ro1Var);
            rx1Var.vc = null;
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
        rx1 rx1Var = this.D9;
        if (rx1Var.e0 != null) {
            if (rx1Var.E0 != null) {
                if (rx1Var.nb > 0.0f) {
                    return;
                }
                aVar = ((e) rx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) rx1Var).actionBar;
                    if (aVar2.D()) {
                        return;
                    }
                }
            }
            this.f4 = true;
            this.B9 = this.I0.getMeasuredHeight();
            this.C9 = this.I0.getScrollY();
            rx1Var.q1.invalidate();
            rx1Var.h0 = rx1Var.e0.getBackgroundTop();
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
        this.D9.jd();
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
        rx1 rx1Var = this.D9;
        bsh bshVar = rx1Var.Sd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !rx1Var.Id) {
            z = true;
        }
        bshVar.s(1, z2, z);
        rx1Var.jd();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void u1() {
        if (this.D9.ob != null) {
            return;
        }
        super.u1();
    }
}
