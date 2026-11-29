// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ns1 extends ChatActivityEnterView {
    public int g8;
    public int h8;
    public int i8;
    public final /* synthetic */ zv1 j8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns1(zv1 zv1Var, Activity activity, rpa rpaVar, zv1 zv1Var2, boolean z, wqb wqbVar) {
        super(activity, rpaVar, zv1Var2, z, wqbVar);
        this.j8 = zv1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void R0(boolean z) {
        super.R0(z);
        zv1 zv1Var = this.j8;
        hn1 hn1Var = zv1Var.dc;
        if (hn1Var != null) {
            hm.c3(hn1Var);
            zv1Var.dc = null;
        }
    }

    public final void b3() {
        a aVar;
        r53 r53Var;
        r53 r53Var2;
        zv1 zv1Var = this.j8;
        aVar = ((e) zv1Var).actionBar;
        final byte b = 0;
        if (aVar.z() || zv1Var.c8()) {
            ValueAnimator valueAnimator = zv1Var.O9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = zv1Var.N9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            zv1Var.d0 = 0;
            this.c4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = zv1Var.d0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.g8 == zv1Var.m1.getMeasuredHeight()) {
            int i2 = (this.I2 + zv1Var.d0) - backgroundTop;
            setAnimatedTop(i2);
            this.n2.invalidate();
            ValueAnimator valueAnimator3 = zv1Var.N9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                zv1Var.N9.cancel();
            }
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            zv1Var.N9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ms1
                public final /* synthetic */ ns1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    ns1 ns1Var = this.b;
                    switch (b3) {
                        case 0:
                            zv1 zv1Var2 = ns1Var.j8;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            ns1Var.setAnimatedTop((int) floatValue);
                            View view2 = ns1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                zv1Var2.O7();
                                zv1Var2.Q7();
                            } else {
                                ns1Var.v2.setTranslationY(((1.0f - ns1Var.getTopViewEnterProgress()) * ns1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            ns1Var.n2.invalidate();
                            ns1Var.invalidate();
                            break;
                        default:
                            ns1Var.F0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            zv1Var.N9.addListener(new c91((Object) this, (byte) 8));
            zv1Var.N9.setDuration(H0());
            ValueAnimator valueAnimator4 = zv1Var.N9;
            r53 r53Var3 = fc2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (r53Var2 = this.G1) != null) {
                r53Var3 = r53Var2;
            }
            valueAnimator4.setInterpolator(r53Var3);
            zv1Var.N9.setStartDelay(getLineAnimationDelay());
            if (!zv1Var.M9) {
                zv1Var.N9.start();
            }
            zv1Var.O7();
            zv1Var.Q7();
            zv1Var.d0 = 0;
        } else if (this.g8 != zv1Var.m1.getMeasuredHeight()) {
            zv1Var.d0 = 0;
        }
        if (this.c4) {
            float scrollY = (this.i8 - this.F0.getScrollY()) + (this.h8 - this.F0.getMeasuredHeight());
            ty1 ty1Var = this.F0;
            ty1Var.setOffsetY(ty1Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ms1
                public final /* synthetic */ ns1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    ns1 ns1Var = this.b;
                    switch (b3) {
                        case 0:
                            zv1 zv1Var2 = ns1Var.j8;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            ns1Var.setAnimatedTop((int) floatValue);
                            View view2 = ns1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                zv1Var2.O7();
                                zv1Var2.Q7();
                            } else {
                                ns1Var.v2.setTranslationY(((1.0f - ns1Var.getTopViewEnterProgress()) * ns1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            ns1Var.n2.invalidate();
                            ns1Var.invalidate();
                            break;
                        default:
                            ns1Var.F0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = zv1Var.O9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            zv1Var.O9 = ofFloat2;
            ofFloat2.setDuration(H0());
            r53 r53Var4 = fc2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (r53Var = this.G1) != null) {
                r53Var4 = r53Var;
            }
            ofFloat2.setInterpolator(r53Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.c4 = false;
        }
        this.g8 = zv1Var.m1.getMeasuredHeight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(float f) {
        this.j8.C5();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void j1(int i, int i2) {
        a aVar;
        a aVar2;
        zv1 zv1Var = this.j8;
        if (zv1Var.a0 != null) {
            if (zv1Var.A0 != null) {
                if (zv1Var.cb > 0.0f) {
                    return;
                }
                aVar = ((e) zv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) zv1Var).actionBar;
                    if (aVar2.z()) {
                        return;
                    }
                }
            }
            this.c4 = true;
            this.h8 = this.F0.getMeasuredHeight();
            this.i8 = this.F0.getScrollY();
            zv1Var.m1.invalidate();
            zv1Var.d0 = zv1Var.a0.getBackgroundTop();
        }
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

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void q1() {
        if (this.j8.db != null) {
            return;
        }
        super.q1();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        zv1 zv1Var = this.j8;
        hof hofVar = zv1Var.Ad;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !zv1Var.qd) {
            z = true;
        }
        hofVar.s(1, z2, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean w1() {
        return this.j8.f6;
    }
}
