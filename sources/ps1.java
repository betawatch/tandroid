// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ps1 extends ChatActivityEnterView {
    public int W7;
    public int X7;
    public int Y7;
    public final /* synthetic */ zv1 Z7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(zv1 zv1Var, Activity activity, oya oyaVar, zv1 zv1Var2, boolean z, k0c k0cVar) {
        super(activity, oyaVar, zv1Var2, z, k0cVar);
        this.Z7 = zv1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void R0(boolean z) {
        super.R0(z);
        zv1 zv1Var = this.Z7;
        an1 an1Var = zv1Var.rc;
        if (an1Var != null) {
            bm.g3(an1Var);
            zv1Var.rc = null;
        }
    }

    public final void W2() {
        a aVar;
        a73 a73Var;
        a73 a73Var2;
        zv1 zv1Var = this.Z7;
        aVar = ((e) zv1Var).actionBar;
        final byte b = 0;
        if (aVar.C() || zv1Var.a8()) {
            ValueAnimator valueAnimator = zv1Var.R9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = zv1Var.Q9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            zv1Var.e0 = 0;
            this.c4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = zv1Var.e0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.W7 == zv1Var.n1.getMeasuredHeight()) {
            int i2 = (this.I2 + zv1Var.e0) - backgroundTop;
            setAnimatedTop(i2);
            this.n2.invalidate();
            ValueAnimator valueAnimator3 = zv1Var.Q9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                zv1Var.Q9.cancel();
            }
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            zv1Var.Q9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: os1
                public final /* synthetic */ ps1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    ps1 ps1Var = this.b;
                    switch (b3) {
                        case 0:
                            zv1 zv1Var2 = ps1Var.Z7;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            ps1Var.setAnimatedTop((int) floatValue);
                            View view2 = ps1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                zv1Var2.L7();
                                zv1Var2.N7();
                            } else {
                                ps1Var.v2.setTranslationY(((1.0f - ps1Var.getTopViewEnterProgress()) * ps1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            ps1Var.n2.invalidate();
                            ps1Var.invalidate();
                            break;
                        default:
                            ps1Var.F0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            zv1Var.Q9.addListener(new l91((Object) this, (byte) 8));
            zv1Var.Q9.setDuration(H0());
            ValueAnimator valueAnimator4 = zv1Var.Q9;
            a73 a73Var3 = bd2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (a73Var2 = this.G1) != null) {
                a73Var3 = a73Var2;
            }
            valueAnimator4.setInterpolator(a73Var3);
            zv1Var.Q9.setStartDelay(getLineAnimationDelay());
            if (!zv1Var.P9) {
                zv1Var.Q9.start();
            }
            zv1Var.L7();
            zv1Var.N7();
            zv1Var.e0 = 0;
        } else if (this.W7 != zv1Var.n1.getMeasuredHeight()) {
            zv1Var.e0 = 0;
        }
        if (this.c4) {
            float scrollY = (this.Y7 - this.F0.getScrollY()) + (this.X7 - this.F0.getMeasuredHeight());
            ty1 ty1Var = this.F0;
            ty1Var.setOffsetY(ty1Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: os1
                public final /* synthetic */ ps1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    ps1 ps1Var = this.b;
                    switch (b3) {
                        case 0:
                            zv1 zv1Var2 = ps1Var.Z7;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            ps1Var.setAnimatedTop((int) floatValue);
                            View view2 = ps1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                zv1Var2.L7();
                                zv1Var2.N7();
                            } else {
                                ps1Var.v2.setTranslationY(((1.0f - ps1Var.getTopViewEnterProgress()) * ps1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            ps1Var.n2.invalidate();
                            ps1Var.invalidate();
                            break;
                        default:
                            ps1Var.F0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = zv1Var.R9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            zv1Var.R9 = ofFloat2;
            ofFloat2.setDuration(H0());
            a73 a73Var4 = bd2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (a73Var = this.G1) != null) {
                a73Var4 = a73Var;
            }
            ofFloat2.setInterpolator(a73Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.c4 = false;
        }
        this.W7 = zv1Var.n1.getMeasuredHeight();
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
        this.Z7.B5();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(int i, int i2) {
        a aVar;
        a aVar2;
        zv1 zv1Var = this.Z7;
        if (zv1Var.b0 != null) {
            if (zv1Var.B0 != null) {
                if (zv1Var.ib > 0.0f) {
                    return;
                }
                aVar = ((e) zv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) zv1Var).actionBar;
                    if (aVar2.C()) {
                        return;
                    }
                }
            }
            this.c4 = true;
            this.X7 = this.F0.getMeasuredHeight();
            this.Y7 = this.F0.getScrollY();
            zv1Var.n1.invalidate();
            zv1Var.e0 = zv1Var.b0.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void o1() {
        if (this.Z7.jb != null) {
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

    @Override // org.telegram.ui.Components.ChatActivityEnterView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.Z7.Vc();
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
        zv1 zv1Var = this.Z7;
        kzf kzfVar = zv1Var.Md;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !zv1Var.Cd) {
            z = true;
        }
        kzfVar.s(1, z2, z);
        zv1Var.Vc();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean u1() {
        return this.Z7.g6;
    }
}
