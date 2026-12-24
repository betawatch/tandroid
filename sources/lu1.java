// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lu1 extends ChatActivityEnterView {
    public int A9;
    public int B9;
    public int C9;
    public final /* synthetic */ yx1 D9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu1(yx1 yx1Var, Activity activity, i6b i6bVar, yx1 yx1Var2, boolean z, h8c h8cVar) {
        super(activity, i6bVar, yx1Var2, z, h8cVar);
        this.D9 = yx1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean A1() {
        return this.D9.j6;
    }

    public final void A3() {
        a aVar;
        m93 m93Var;
        m93 m93Var2;
        yx1 yx1Var = this.D9;
        aVar = ((e) yx1Var).actionBar;
        final byte b = 0;
        if (aVar.D() || yx1Var.i8()) {
            ValueAnimator valueAnimator = yx1Var.V9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = yx1Var.U9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            yx1Var.h0 = 0;
            this.f4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = yx1Var.h0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.A9 == yx1Var.q1.getMeasuredHeight()) {
            int i2 = (this.L2 + yx1Var.h0) - backgroundTop;
            setAnimatedTop(i2);
            this.q2.invalidate();
            ValueAnimator valueAnimator3 = yx1Var.U9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                yx1Var.U9.cancel();
            }
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                this.y2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + this.L2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            yx1Var.U9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ku1
                public final /* synthetic */ lu1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    lu1 lu1Var = this.b;
                    switch (b3) {
                        case 0:
                            yx1 yx1Var2 = lu1Var.D9;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            lu1Var.setAnimatedTop((int) floatValue);
                            View view2 = lu1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                yx1Var2.T7();
                                yx1Var2.V7();
                            } else {
                                lu1Var.y2.setTranslationY(((1.0f - lu1Var.getTopViewEnterProgress()) * lu1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            lu1Var.q2.invalidate();
                            lu1Var.invalidate();
                            break;
                        default:
                            lu1Var.I0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            yx1Var.U9.addListener(new q01(this, (byte) 10));
            yx1Var.U9.setDuration(J0());
            ValueAnimator valueAnimator4 = yx1Var.U9;
            m93 m93Var3 = gf2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (m93Var2 = this.J1) != null) {
                m93Var3 = m93Var2;
            }
            valueAnimator4.setInterpolator(m93Var3);
            yx1Var.U9.setStartDelay(getLineAnimationDelay());
            if (!yx1Var.T9) {
                yx1Var.U9.start();
            }
            yx1Var.T7();
            yx1Var.V7();
            yx1Var.h0 = 0;
        } else if (this.A9 != yx1Var.q1.getMeasuredHeight()) {
            yx1Var.h0 = 0;
        }
        if (this.f4) {
            float scrollY = (this.C9 - this.I0.getScrollY()) + (this.B9 - this.I0.getMeasuredHeight());
            w02 w02Var = this.I0;
            w02Var.setOffsetY(w02Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ku1
                public final /* synthetic */ lu1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    lu1 lu1Var = this.b;
                    switch (b3) {
                        case 0:
                            yx1 yx1Var2 = lu1Var.D9;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            lu1Var.setAnimatedTop((int) floatValue);
                            View view2 = lu1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                yx1Var2.T7();
                                yx1Var2.V7();
                            } else {
                                lu1Var.y2.setTranslationY(((1.0f - lu1Var.getTopViewEnterProgress()) * lu1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            lu1Var.q2.invalidate();
                            lu1Var.invalidate();
                            break;
                        default:
                            lu1Var.I0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = yx1Var.V9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            yx1Var.V9 = ofFloat2;
            ofFloat2.setDuration(J0());
            m93 m93Var4 = gf2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (m93Var = this.J1) != null) {
                m93Var4 = m93Var;
            }
            ofFloat2.setInterpolator(m93Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.f4 = false;
        }
        this.A9 = yx1Var.q1.getMeasuredHeight();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void U0(boolean z) {
        super.U0(z);
        yx1 yx1Var = this.D9;
        xo1 xo1Var = yx1Var.uc;
        if (xo1Var != null) {
            cn.g3(xo1Var);
            yx1Var.uc = null;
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
        this.D9.I5();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void n1(int i, int i2) {
        a aVar;
        a aVar2;
        yx1 yx1Var = this.D9;
        if (yx1Var.e0 != null) {
            if (yx1Var.E0 != null) {
                if (yx1Var.mb > 0.0f) {
                    return;
                }
                aVar = ((e) yx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) yx1Var).actionBar;
                    if (aVar2.D()) {
                        return;
                    }
                }
            }
            this.f4 = true;
            this.B9 = this.I0.getMeasuredHeight();
            this.C9 = this.I0.getScrollY();
            yx1Var.q1.invalidate();
            yx1Var.h0 = yx1Var.e0.getBackgroundTop();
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
        this.D9.ed();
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
        yx1 yx1Var = this.D9;
        u8g u8gVar = yx1Var.Rd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !yx1Var.Hd) {
            z = true;
        }
        u8gVar.s(1, z2, z);
        yx1Var.ed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void u1() {
        if (this.D9.nb != null) {
            return;
        }
        super.u1();
    }
}
