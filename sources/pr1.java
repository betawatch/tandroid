// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pr1 extends ChatActivityEnterView {
    public int Y7;
    public int Z7;
    public int a8;
    public final /* synthetic */ cv1 b8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr1(cv1 cv1Var, Activity activity, rqa rqaVar, cv1 cv1Var2, boolean z, trb trbVar) {
        super(activity, rqaVar, cv1Var2, z, trbVar);
        this.b8 = cv1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void R0(boolean z) {
        super.R0(z);
        cv1 cv1Var = this.b8;
        jm1 jm1Var = cv1Var.gc;
        if (jm1Var != null) {
            hl.d3(jm1Var);
            cv1Var.gc = null;
        }
    }

    public final void X2() {
        a aVar;
        v43 v43Var;
        v43 v43Var2;
        cv1 cv1Var = this.b8;
        aVar = ((e) cv1Var).actionBar;
        final byte b = 0;
        if (aVar.y() || cv1Var.a8()) {
            ValueAnimator valueAnimator = cv1Var.P9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = cv1Var.O9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            cv1Var.d0 = 0;
            this.c4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = cv1Var.d0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.Y7 == cv1Var.m1.getMeasuredHeight()) {
            int i2 = (this.I2 + cv1Var.d0) - backgroundTop;
            setAnimatedTop(i2);
            this.n2.invalidate();
            ValueAnimator valueAnimator3 = cv1Var.O9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                cv1Var.O9.cancel();
            }
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            cv1Var.O9 = ofFloat;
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
                            cv1 cv1Var2 = pr1Var.b8;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            pr1Var.setAnimatedTop((int) floatValue);
                            View view2 = pr1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                cv1Var2.M7();
                                cv1Var2.O7();
                            } else {
                                pr1Var.v2.setTranslationY(((1.0f - pr1Var.getTopViewEnterProgress()) * pr1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            pr1Var.n2.invalidate();
                            pr1Var.invalidate();
                            break;
                        default:
                            pr1Var.F0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            cv1Var.O9.addListener(new lb1((Object) this, (byte) 6));
            cv1Var.O9.setDuration(H0());
            ValueAnimator valueAnimator4 = cv1Var.O9;
            v43 v43Var3 = jb2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (v43Var2 = this.G1) != null) {
                v43Var3 = v43Var2;
            }
            valueAnimator4.setInterpolator(v43Var3);
            cv1Var.O9.setStartDelay(getLineAnimationDelay());
            if (!cv1Var.N9) {
                cv1Var.O9.start();
            }
            cv1Var.M7();
            cv1Var.O7();
            cv1Var.d0 = 0;
        } else if (this.Y7 != cv1Var.m1.getMeasuredHeight()) {
            cv1Var.d0 = 0;
        }
        if (this.c4) {
            float scrollY = (this.a8 - this.F0.getScrollY()) + (this.Z7 - this.F0.getMeasuredHeight());
            wx1 wx1Var = this.F0;
            wx1Var.setOffsetY(wx1Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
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
                            cv1 cv1Var2 = pr1Var.b8;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            pr1Var.setAnimatedTop((int) floatValue);
                            View view2 = pr1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                cv1Var2.M7();
                                cv1Var2.O7();
                            } else {
                                pr1Var.v2.setTranslationY(((1.0f - pr1Var.getTopViewEnterProgress()) * pr1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            pr1Var.n2.invalidate();
                            pr1Var.invalidate();
                            break;
                        default:
                            pr1Var.F0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = cv1Var.P9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            cv1Var.P9 = ofFloat2;
            ofFloat2.setDuration(H0());
            v43 v43Var4 = jb2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (v43Var = this.G1) != null) {
                v43Var4 = v43Var;
            }
            ofFloat2.setInterpolator(v43Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.c4 = false;
        }
        this.Y7 = cv1Var.m1.getMeasuredHeight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        this.b8.B5();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(int i, int i2) {
        a aVar;
        a aVar2;
        cv1 cv1Var = this.b8;
        if (cv1Var.a0 != null) {
            if (cv1Var.A0 != null) {
                if (cv1Var.db > 0.0f) {
                    return;
                }
                aVar = ((e) cv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) cv1Var).actionBar;
                    if (aVar2.y()) {
                        return;
                    }
                }
            }
            this.c4 = true;
            this.Z7 = this.F0.getMeasuredHeight();
            this.a8 = this.F0.getScrollY();
            cv1Var.m1.invalidate();
            cv1Var.d0 = cv1Var.a0.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void o1() {
        if (this.b8.eb != null) {
            return;
        }
        super.o1();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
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
        cv1 cv1Var = this.b8;
        npf npfVar = cv1Var.Bd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !cv1Var.rd) {
            z = true;
        }
        npfVar.s(1, z2, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean u1() {
        return this.b8.f6;
    }
}
