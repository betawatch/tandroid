// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d25(Object obj, float f, float f2, byte b) {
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
                e25 e25Var = (e25) obj;
                j25 j25Var = e25Var.b;
                ValueAnimator valueAnimator = j25Var.g0;
                b25 b25Var = j25Var.l0;
                b25 b25Var2 = j25Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    j25Var.g0.cancel();
                    j25Var.g0 = null;
                }
                AnimatorSet animatorSet = j25Var.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    j25Var.h0.cancel();
                    j25Var.h0 = null;
                }
                if (Math.abs(j25Var.b.d) <= 10.0f) {
                    an.r(j25Var.i0);
                    j25Var.h0 = new AnimatorSet();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(j25Var.b.d, f2);
                    ofFloat.addUpdateListener(b25Var2);
                    ofFloat.setDuration(220L);
                    c93 c93Var = c93.h;
                    ofFloat.setInterpolator(c93Var);
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat2.addUpdateListener(b25Var2);
                    ofFloat2.setStartDelay(220L);
                    ofFloat2.setDuration(600L);
                    OvershootInterpolator overshootInterpolator = an.H;
                    ofFloat2.setInterpolator(overshootInterpolator);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(j25Var.b.i, f);
                    ofFloat3.addUpdateListener(b25Var);
                    ofFloat3.setDuration(220L);
                    ofFloat3.setInterpolator(c93Var);
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                    ofFloat4.addUpdateListener(b25Var);
                    ofFloat4.setStartDelay(220L);
                    ofFloat4.setDuration(600L);
                    ofFloat4.setInterpolator(overshootInterpolator);
                    j25Var.h0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                    j25Var.h0.addListener(new io4((Object) e25Var, (byte) 2));
                    j25Var.h0.start();
                    break;
                } else {
                    j25Var.l();
                    break;
                }
            default:
                pn9 pn9Var = (pn9) ((x66) obj).b;
                if (pn9Var.g1 != null && (view = pn9Var.P1) != null) {
                    pn9Var.s1(view, f2, f, true);
                    pn9Var.g1 = null;
                    break;
                }
                break;
        }
    }
}
