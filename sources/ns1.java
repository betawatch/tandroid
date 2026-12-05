// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ns1 extends ChatActivityEnterView {
    public int Z7;
    public int a8;
    public int b8;
    public final /* synthetic */ bw1 c8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns1(bw1 bw1Var, Activity activity, bua buaVar, bw1 bw1Var2, boolean z, hvb hvbVar) {
        super(activity, buaVar, bw1Var2, z, hvbVar);
        this.c8 = bw1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Q0(boolean z) {
        super.Q0(z);
        bw1 bw1Var = this.c8;
        hn1 hn1Var = bw1Var.lc;
        if (hn1Var != null) {
            pl.e3(hn1Var);
            bw1Var.lc = null;
        }
    }

    public final void U2() {
        a aVar;
        j63 j63Var;
        j63 j63Var2;
        bw1 bw1Var = this.c8;
        aVar = ((e) bw1Var).actionBar;
        final byte b = 0;
        if (aVar.C() || bw1Var.b8()) {
            ValueAnimator valueAnimator = bw1Var.P9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = bw1Var.O9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            bw1Var.d0 = 0;
            this.c4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = bw1Var.d0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.Z7 == bw1Var.m1.getMeasuredHeight()) {
            int i2 = (this.I2 + bw1Var.d0) - backgroundTop;
            setAnimatedTop(i2);
            this.n2.invalidate();
            ValueAnimator valueAnimator3 = bw1Var.O9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                bw1Var.O9.cancel();
            }
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            bw1Var.O9 = ofFloat;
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
                            bw1 bw1Var2 = ns1Var.c8;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            ns1Var.setAnimatedTop((int) floatValue);
                            View view2 = ns1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                bw1Var2.N7();
                                bw1Var2.P7();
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
            bw1Var.O9.addListener(new a91((Object) this, (byte) 8));
            bw1Var.O9.setDuration(G0());
            ValueAnimator valueAnimator4 = bw1Var.O9;
            j63 j63Var3 = pc2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (j63Var2 = this.G1) != null) {
                j63Var3 = j63Var2;
            }
            valueAnimator4.setInterpolator(j63Var3);
            bw1Var.O9.setStartDelay(getLineAnimationDelay());
            if (!bw1Var.N9) {
                bw1Var.O9.start();
            }
            bw1Var.N7();
            bw1Var.P7();
            bw1Var.d0 = 0;
        } else if (this.Z7 != bw1Var.m1.getMeasuredHeight()) {
            bw1Var.d0 = 0;
        }
        if (this.c4) {
            float scrollY = (this.b8 - this.F0.getScrollY()) + (this.a8 - this.F0.getMeasuredHeight());
            vy1 vy1Var = this.F0;
            vy1Var.setOffsetY(vy1Var.getOffsetY() - scrollY);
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
                            bw1 bw1Var2 = ns1Var.c8;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            ns1Var.setAnimatedTop((int) floatValue);
                            View view2 = ns1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                bw1Var2.N7();
                                bw1Var2.P7();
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
            ValueAnimator valueAnimator5 = bw1Var.P9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            bw1Var.P9 = ofFloat2;
            ofFloat2.setDuration(G0());
            j63 j63Var4 = pc2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (j63Var = this.G1) != null) {
                j63Var4 = j63Var;
            }
            ofFloat2.setInterpolator(j63Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.c4 = false;
        }
        this.Z7 = bw1Var.m1.getMeasuredHeight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        this.c8.C5();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void g1(int i, int i2) {
        a aVar;
        a aVar2;
        bw1 bw1Var = this.c8;
        if (bw1Var.a0 != null) {
            if (bw1Var.A0 != null) {
                if (bw1Var.db > 0.0f) {
                    return;
                }
                aVar = ((e) bw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) bw1Var).actionBar;
                    if (aVar2.C()) {
                        return;
                    }
                }
            }
            this.c4 = true;
            this.a8 = this.F0.getMeasuredHeight();
            this.b8 = this.F0.getScrollY();
            bw1Var.m1.invalidate();
            bw1Var.d0 = bw1Var.a0.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void n1() {
        if (this.c8.eb != null) {
            return;
        }
        super.n1();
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
        this.c8.Sc();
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
        bw1 bw1Var = this.c8;
        etf etfVar = bw1Var.Gd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !bw1Var.wd) {
            z = true;
        }
        etfVar.s(1, z2, z);
        bw1Var.Sc();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean t1() {
        return this.c8.f6;
    }
}
