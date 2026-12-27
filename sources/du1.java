// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class du1 extends ChatActivityEnterView {
    public int A9;
    public int B9;
    public int C9;
    public final /* synthetic */ qx1 D9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du1(qx1 qx1Var, Activity activity, c5b c5bVar, qx1 qx1Var2, boolean z, bqd bqdVar) {
        super(activity, c5bVar, qx1Var2, z, bqdVar);
        this.D9 = qx1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean A1() {
        return this.D9.k6;
    }

    public final void A3() {
        a aVar;
        c93 c93Var;
        c93 c93Var2;
        qx1 qx1Var = this.D9;
        aVar = ((e) qx1Var).actionBar;
        final byte b = 0;
        if (aVar.D() || qx1Var.m8()) {
            ValueAnimator valueAnimator = qx1Var.W9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = qx1Var.V9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            qx1Var.h0 = 0;
            this.f4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = qx1Var.h0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.A9 == qx1Var.q1.getMeasuredHeight()) {
            int i2 = (this.L2 + qx1Var.h0) - backgroundTop;
            setAnimatedTop(i2);
            this.q2.invalidate();
            ValueAnimator valueAnimator3 = qx1Var.V9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                qx1Var.V9.cancel();
            }
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                this.y2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + this.L2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            qx1Var.V9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: cu1
                public final /* synthetic */ du1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    du1 du1Var = this.b;
                    switch (b3) {
                        case 0:
                            qx1 qx1Var2 = du1Var.D9;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            du1Var.setAnimatedTop((int) floatValue);
                            View view2 = du1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                qx1Var2.W7();
                                qx1Var2.Y7();
                            } else {
                                du1Var.y2.setTranslationY(((1.0f - du1Var.getTopViewEnterProgress()) * du1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            du1Var.q2.invalidate();
                            du1Var.invalidate();
                            break;
                        default:
                            du1Var.I0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            qx1Var.V9.addListener(new k01(this, (byte) 10));
            qx1Var.V9.setDuration(J0());
            ValueAnimator valueAnimator4 = qx1Var.V9;
            c93 c93Var3 = xe2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (c93Var2 = this.J1) != null) {
                c93Var3 = c93Var2;
            }
            valueAnimator4.setInterpolator(c93Var3);
            qx1Var.V9.setStartDelay(getLineAnimationDelay());
            if (!qx1Var.U9) {
                qx1Var.V9.start();
            }
            qx1Var.W7();
            qx1Var.Y7();
            qx1Var.h0 = 0;
        } else if (this.A9 != qx1Var.q1.getMeasuredHeight()) {
            qx1Var.h0 = 0;
        }
        if (this.f4) {
            float scrollY = (this.C9 - this.I0.getScrollY()) + (this.B9 - this.I0.getMeasuredHeight());
            o02 o02Var = this.I0;
            o02Var.setOffsetY(o02Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: cu1
                public final /* synthetic */ du1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    du1 du1Var = this.b;
                    switch (b3) {
                        case 0:
                            qx1 qx1Var2 = du1Var.D9;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            du1Var.setAnimatedTop((int) floatValue);
                            View view2 = du1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                qx1Var2.W7();
                                qx1Var2.Y7();
                            } else {
                                du1Var.y2.setTranslationY(((1.0f - du1Var.getTopViewEnterProgress()) * du1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            du1Var.q2.invalidate();
                            du1Var.invalidate();
                            break;
                        default:
                            du1Var.I0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = qx1Var.W9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            qx1Var.W9 = ofFloat2;
            ofFloat2.setDuration(J0());
            c93 c93Var4 = xe2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (c93Var = this.J1) != null) {
                c93Var4 = c93Var;
            }
            ofFloat2.setInterpolator(c93Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.f4 = false;
        }
        this.A9 = qx1Var.q1.getMeasuredHeight();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void U0(boolean z) {
        super.U0(z);
        qx1 qx1Var = this.D9;
        qo1 qo1Var = qx1Var.vc;
        if (qo1Var != null) {
            an.h3(qo1Var);
            qx1Var.vc = null;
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
        qx1 qx1Var = this.D9;
        if (qx1Var.e0 != null) {
            if (qx1Var.E0 != null) {
                if (qx1Var.nb > 0.0f) {
                    return;
                }
                aVar = ((e) qx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) qx1Var).actionBar;
                    if (aVar2.D()) {
                        return;
                    }
                }
            }
            this.f4 = true;
            this.B9 = this.I0.getMeasuredHeight();
            this.C9 = this.I0.getScrollY();
            qx1Var.q1.invalidate();
            qx1Var.h0 = qx1Var.e0.getBackgroundTop();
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
        qx1 qx1Var = this.D9;
        mqh mqhVar = qx1Var.Sd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !qx1Var.Id) {
            z = true;
        }
        mqhVar.s(1, z2, z);
        qx1Var.jd();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void u1() {
        if (this.D9.ob != null) {
            return;
        }
        super.u1();
    }
}
