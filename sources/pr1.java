// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pr1 extends ChatActivityEnterView {
    public int A9;
    public int B9;
    public int C9;
    public final /* synthetic */ ku1 D9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr1(ku1 ku1Var, Activity activity, gla glaVar, ku1 ku1Var2, boolean z, ave aveVar) {
        super(activity, glaVar, ku1Var2, z, aveVar);
        this.D9 = ku1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean B1() {
        return this.D9.k6;
    }

    public final void C3() {
        a aVar;
        q33 q33Var;
        q33 q33Var2;
        ku1 ku1Var = this.D9;
        aVar = ((e) ku1Var).actionBar;
        final byte b = 0;
        if (aVar.D() || ku1Var.m8()) {
            ValueAnimator valueAnimator = ku1Var.W9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = ku1Var.V9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ku1Var.h0 = 0;
            this.f4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = ku1Var.h0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.A9 == ku1Var.q1.getMeasuredHeight()) {
            int i2 = (this.L2 + ku1Var.h0) - backgroundTop;
            setAnimatedTop(i2);
            this.q2.invalidate();
            ValueAnimator valueAnimator3 = ku1Var.V9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                ku1Var.V9.cancel();
            }
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                this.y2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + this.L2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            ku1Var.V9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: or1
                public final /* synthetic */ pr1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    pr1 pr1Var = this.b;
                    switch (b3) {
                        case 0:
                            ku1 ku1Var2 = pr1Var.D9;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            pr1Var.setAnimatedTop((int) floatValue);
                            View view2 = pr1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                ku1Var2.W7();
                                ku1Var2.Y7();
                            } else {
                                pr1Var.y2.setTranslationY(((1.0f - pr1Var.getTopViewEnterProgress()) * pr1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            pr1Var.q2.invalidate();
                            pr1Var.invalidate();
                            break;
                        default:
                            pr1Var.I0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ku1Var.V9.addListener(new cz0(this, (byte) 9));
            ku1Var.V9.setDuration(J0());
            ValueAnimator valueAnimator4 = ku1Var.V9;
            q33 q33Var3 = oa2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (q33Var2 = this.J1) != null) {
                q33Var3 = q33Var2;
            }
            valueAnimator4.setInterpolator(q33Var3);
            ku1Var.V9.setStartDelay(getLineAnimationDelay());
            if (!ku1Var.U9) {
                ku1Var.V9.start();
            }
            ku1Var.W7();
            ku1Var.Y7();
            ku1Var.h0 = 0;
        } else if (this.A9 != ku1Var.q1.getMeasuredHeight()) {
            ku1Var.h0 = 0;
        }
        if (this.f4) {
            float scrollY = (this.C9 - this.I0.getScrollY()) + (this.B9 - this.I0.getMeasuredHeight());
            hx1 hx1Var = this.I0;
            hx1Var.setOffsetY(hx1Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: or1
                public final /* synthetic */ pr1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    pr1 pr1Var = this.b;
                    switch (b3) {
                        case 0:
                            ku1 ku1Var2 = pr1Var.D9;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            pr1Var.setAnimatedTop((int) floatValue);
                            View view2 = pr1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                ku1Var2.W7();
                                ku1Var2.Y7();
                            } else {
                                pr1Var.y2.setTranslationY(((1.0f - pr1Var.getTopViewEnterProgress()) * pr1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            pr1Var.q2.invalidate();
                            pr1Var.invalidate();
                            break;
                        default:
                            pr1Var.I0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = ku1Var.W9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            ku1Var.W9 = ofFloat2;
            ofFloat2.setDuration(J0());
            q33 q33Var4 = oa2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (q33Var = this.J1) != null) {
                q33Var4 = q33Var;
            }
            ofFloat2.setInterpolator(q33Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.f4 = false;
        }
        this.A9 = ku1Var.q1.getMeasuredHeight();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void V0(boolean z) {
        super.V0(z);
        ku1 ku1Var = this.D9;
        hm1 hm1Var = ku1Var.vc;
        if (hm1Var != null) {
            pm.h3(hm1Var);
            ku1Var.vc = null;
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
    public final void m1(float f) {
        this.D9.J5();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void o1(int i, int i2) {
        a aVar;
        a aVar2;
        ku1 ku1Var = this.D9;
        if (ku1Var.e0 != null) {
            if (ku1Var.E0 != null) {
                if (ku1Var.nb > 0.0f) {
                    return;
                }
                aVar = ((e) ku1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) ku1Var).actionBar;
                    if (aVar2.D()) {
                        return;
                    }
                }
            }
            this.f4 = true;
            this.B9 = this.I0.getMeasuredHeight();
            this.C9 = this.I0.getScrollY();
            ku1Var.q1.invalidate();
            ku1Var.h0 = ku1Var.e0.getBackgroundTop();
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
        ku1 ku1Var = this.D9;
        gti gtiVar = ku1Var.Sd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !ku1Var.Id) {
            z = true;
        }
        gtiVar.s(1, z2, z);
        ku1Var.ld();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void v1() {
        if (this.D9.ob != null) {
            return;
        }
        super.v1();
    }
}
