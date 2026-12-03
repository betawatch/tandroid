// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class os1 extends ChatActivityEnterView {
    public int Z7;
    public int a8;
    public int b8;
    public final /* synthetic */ cw1 c8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os1(cw1 cw1Var, Activity activity, psa psaVar, cw1 cw1Var2, boolean z, stb stbVar) {
        super(activity, psaVar, cw1Var2, z, stbVar);
        this.c8 = cw1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Q0(boolean z) {
        super.Q0(z);
        cw1 cw1Var = this.c8;
        jn1 jn1Var = cw1Var.gc;
        if (jn1Var != null) {
            pl.e3(jn1Var);
            cw1Var.gc = null;
        }
    }

    public final void V2() {
        a aVar;
        k63 k63Var;
        k63 k63Var2;
        cw1 cw1Var = this.c8;
        aVar = ((e) cw1Var).actionBar;
        final byte b = 0;
        if (aVar.B() || cw1Var.b8()) {
            ValueAnimator valueAnimator = cw1Var.P9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = cw1Var.O9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            cw1Var.d0 = 0;
            this.c4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = cw1Var.d0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.Z7 == cw1Var.m1.getMeasuredHeight()) {
            int i2 = (this.I2 + cw1Var.d0) - backgroundTop;
            setAnimatedTop(i2);
            this.n2.invalidate();
            ValueAnimator valueAnimator3 = cw1Var.O9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                cw1Var.O9.cancel();
            }
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            cw1Var.O9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ns1
                public final /* synthetic */ os1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    os1 os1Var = this.b;
                    switch (b3) {
                        case 0:
                            cw1 cw1Var2 = os1Var.c8;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            os1Var.setAnimatedTop((int) floatValue);
                            View view2 = os1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                cw1Var2.N7();
                                cw1Var2.P7();
                            } else {
                                os1Var.v2.setTranslationY(((1.0f - os1Var.getTopViewEnterProgress()) * os1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            os1Var.n2.invalidate();
                            os1Var.invalidate();
                            break;
                        default:
                            os1Var.F0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            cw1Var.O9.addListener(new a91((Object) this, (byte) 8));
            cw1Var.O9.setDuration(G0());
            ValueAnimator valueAnimator4 = cw1Var.O9;
            k63 k63Var3 = qc2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (k63Var2 = this.G1) != null) {
                k63Var3 = k63Var2;
            }
            valueAnimator4.setInterpolator(k63Var3);
            cw1Var.O9.setStartDelay(getLineAnimationDelay());
            if (!cw1Var.N9) {
                cw1Var.O9.start();
            }
            cw1Var.N7();
            cw1Var.P7();
            cw1Var.d0 = 0;
        } else if (this.Z7 != cw1Var.m1.getMeasuredHeight()) {
            cw1Var.d0 = 0;
        }
        if (this.c4) {
            float scrollY = (this.b8 - this.F0.getScrollY()) + (this.a8 - this.F0.getMeasuredHeight());
            wy1 wy1Var = this.F0;
            wy1Var.setOffsetY(wy1Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ns1
                public final /* synthetic */ os1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    os1 os1Var = this.b;
                    switch (b3) {
                        case 0:
                            cw1 cw1Var2 = os1Var.c8;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            os1Var.setAnimatedTop((int) floatValue);
                            View view2 = os1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                cw1Var2.N7();
                                cw1Var2.P7();
                            } else {
                                os1Var.v2.setTranslationY(((1.0f - os1Var.getTopViewEnterProgress()) * os1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            os1Var.n2.invalidate();
                            os1Var.invalidate();
                            break;
                        default:
                            os1Var.F0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = cw1Var.P9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            cw1Var.P9 = ofFloat2;
            ofFloat2.setDuration(G0());
            k63 k63Var4 = qc2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (k63Var = this.G1) != null) {
                k63Var4 = k63Var;
            }
            ofFloat2.setInterpolator(k63Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.c4 = false;
        }
        this.Z7 = cw1Var.m1.getMeasuredHeight();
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
        cw1 cw1Var = this.c8;
        if (cw1Var.a0 != null) {
            if (cw1Var.A0 != null) {
                if (cw1Var.db > 0.0f) {
                    return;
                }
                aVar = ((e) cw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) cw1Var).actionBar;
                    if (aVar2.B()) {
                        return;
                    }
                }
            }
            this.c4 = true;
            this.a8 = this.F0.getMeasuredHeight();
            this.b8 = this.F0.getScrollY();
            cw1Var.m1.invalidate();
            cw1Var.d0 = cw1Var.a0.getBackgroundTop();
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
        this.c8.Rc();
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
        cw1 cw1Var = this.c8;
        prf prfVar = cw1Var.Bd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !cw1Var.rd) {
            z = true;
        }
        prfVar.s(1, z2, z);
        cw1Var.Rc();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean t1() {
        return this.c8.f6;
    }
}
