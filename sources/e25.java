// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e25(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                f25 f25Var = (f25) obj;
                k25 k25Var = f25Var.b;
                ValueAnimator valueAnimator = k25Var.g0;
                c25 c25Var = k25Var.l0;
                c25 c25Var2 = k25Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    k25Var.g0.cancel();
                    k25Var.g0 = null;
                }
                AnimatorSet animatorSet = k25Var.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    k25Var.h0.cancel();
                    k25Var.h0 = null;
                }
                if (Math.abs(k25Var.b.d) <= 10.0f) {
                    an.r(k25Var.i0);
                    k25Var.h0 = new AnimatorSet();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(k25Var.b.d, f2);
                    ofFloat.addUpdateListener(c25Var2);
                    ofFloat.setDuration(220L);
                    d93 d93Var = d93.h;
                    ofFloat.setInterpolator(d93Var);
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat2.addUpdateListener(c25Var2);
                    ofFloat2.setStartDelay(220L);
                    ofFloat2.setDuration(600L);
                    OvershootInterpolator overshootInterpolator = an.H;
                    ofFloat2.setInterpolator(overshootInterpolator);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(k25Var.b.i, f);
                    ofFloat3.addUpdateListener(c25Var);
                    ofFloat3.setDuration(220L);
                    ofFloat3.setInterpolator(d93Var);
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                    ofFloat4.addUpdateListener(c25Var);
                    ofFloat4.setStartDelay(220L);
                    ofFloat4.setDuration(600L);
                    ofFloat4.setInterpolator(overshootInterpolator);
                    k25Var.h0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                    k25Var.h0.addListener(new jo4((Object) f25Var, (byte) 2));
                    k25Var.h0.start();
                    break;
                } else {
                    k25Var.l();
                    break;
                }
            default:
                oo9 oo9Var = (oo9) ((z66) obj).b;
                if (oo9Var.g1 != null && (view = oo9Var.P1) != null) {
                    oo9Var.s1(view, f2, f, true);
                    oo9Var.g1 = null;
                    break;
                }
                break;
        }
    }
}
