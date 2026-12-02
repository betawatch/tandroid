// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class as1 extends ChatActivityEnterView {
    public int Y7;
    public int Z7;
    public int a8;
    public final /* synthetic */ ov1 b8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as1(ov1 ov1Var, Activity activity, wra wraVar, ov1 ov1Var2, boolean z, atb atbVar) {
        super(activity, wraVar, ov1Var2, z, atbVar);
        this.b8 = ov1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void R0(boolean z) {
        super.R0(z);
        ov1 ov1Var = this.b8;
        vm1 vm1Var = ov1Var.gc;
        if (vm1Var != null) {
            gl.d3(vm1Var);
            ov1Var.gc = null;
        }
    }

    public final void X2() {
        a aVar;
        q53 q53Var;
        q53 q53Var2;
        ov1 ov1Var = this.b8;
        aVar = ((e) ov1Var).actionBar;
        final byte b = 0;
        if (aVar.C() || ov1Var.b8()) {
            ValueAnimator valueAnimator = ov1Var.P9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = ov1Var.O9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ov1Var.d0 = 0;
            this.c4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = ov1Var.d0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.Y7 == ov1Var.m1.getMeasuredHeight()) {
            int i2 = (this.I2 + ov1Var.d0) - backgroundTop;
            setAnimatedTop(i2);
            this.n2.invalidate();
            ValueAnimator valueAnimator3 = ov1Var.O9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                ov1Var.O9.cancel();
            }
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            ov1Var.O9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: zr1
                public final /* synthetic */ as1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    as1 as1Var = this.b;
                    switch (b3) {
                        case 0:
                            ov1 ov1Var2 = as1Var.b8;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            as1Var.setAnimatedTop((int) floatValue);
                            View view2 = as1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                ov1Var2.N7();
                                ov1Var2.P7();
                            } else {
                                as1Var.v2.setTranslationY(((1.0f - as1Var.getTopViewEnterProgress()) * as1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            as1Var.n2.invalidate();
                            as1Var.invalidate();
                            break;
                        default:
                            as1Var.F0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ov1Var.O9.addListener(new n81((Object) this, (byte) 8));
            ov1Var.O9.setDuration(H0());
            ValueAnimator valueAnimator4 = ov1Var.O9;
            q53 q53Var3 = cc2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (q53Var2 = this.G1) != null) {
                q53Var3 = q53Var2;
            }
            valueAnimator4.setInterpolator(q53Var3);
            ov1Var.O9.setStartDelay(getLineAnimationDelay());
            if (!ov1Var.N9) {
                ov1Var.O9.start();
            }
            ov1Var.N7();
            ov1Var.P7();
            ov1Var.d0 = 0;
        } else if (this.Y7 != ov1Var.m1.getMeasuredHeight()) {
            ov1Var.d0 = 0;
        }
        if (this.c4) {
            float scrollY = (this.a8 - this.F0.getScrollY()) + (this.Z7 - this.F0.getMeasuredHeight());
            iy1 iy1Var = this.F0;
            iy1Var.setOffsetY(iy1Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: zr1
                public final /* synthetic */ as1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    as1 as1Var = this.b;
                    switch (b3) {
                        case 0:
                            ov1 ov1Var2 = as1Var.b8;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            as1Var.setAnimatedTop((int) floatValue);
                            View view2 = as1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                ov1Var2.N7();
                                ov1Var2.P7();
                            } else {
                                as1Var.v2.setTranslationY(((1.0f - as1Var.getTopViewEnterProgress()) * as1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            as1Var.n2.invalidate();
                            as1Var.invalidate();
                            break;
                        default:
                            as1Var.F0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = ov1Var.P9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            ov1Var.P9 = ofFloat2;
            ofFloat2.setDuration(H0());
            q53 q53Var4 = cc2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (q53Var = this.G1) != null) {
                q53Var4 = q53Var;
            }
            ofFloat2.setInterpolator(q53Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.c4 = false;
        }
        this.Y7 = ov1Var.m1.getMeasuredHeight();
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
        this.b8.C5();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(int i, int i2) {
        a aVar;
        a aVar2;
        ov1 ov1Var = this.b8;
        if (ov1Var.a0 != null) {
            if (ov1Var.A0 != null) {
                if (ov1Var.db > 0.0f) {
                    return;
                }
                aVar = ((e) ov1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) ov1Var).actionBar;
                    if (aVar2.C()) {
                        return;
                    }
                }
            }
            this.c4 = true;
            this.Z7 = this.F0.getMeasuredHeight();
            this.a8 = this.F0.getScrollY();
            ov1Var.m1.invalidate();
            ov1Var.d0 = ov1Var.a0.getBackgroundTop();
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
        ov1 ov1Var = this.b8;
        qqf qqfVar = ov1Var.Bd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !ov1Var.rd) {
            z = true;
        }
        qqfVar.s(1, z2, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean u1() {
        return this.b8.f6;
    }
}
