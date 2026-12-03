// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tv4(Object obj, float f, float f2, byte b) {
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
                uv4 uv4Var = (uv4) obj;
                zv4 zv4Var = uv4Var.b;
                ValueAnimator valueAnimator = zv4Var.d0;
                rv4 rv4Var = zv4Var.i0;
                rv4 rv4Var2 = zv4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    zv4Var.d0.cancel();
                    zv4Var.d0 = null;
                }
                AnimatorSet animatorSet = zv4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    zv4Var.e0.cancel();
                    zv4Var.e0 = null;
                }
                if (Math.abs(zv4Var.b.d) <= 10.0f) {
                    ol.r(zv4Var.f0);
                    zv4Var.e0 = new AnimatorSet();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(zv4Var.b.d, f2);
                    ofFloat.addUpdateListener(rv4Var2);
                    ofFloat.setDuration(220L);
                    j63 j63Var = j63.h;
                    ofFloat.setInterpolator(j63Var);
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat2.addUpdateListener(rv4Var2);
                    ofFloat2.setStartDelay(220L);
                    ofFloat2.setDuration(600L);
                    OvershootInterpolator overshootInterpolator = ol.H;
                    ofFloat2.setInterpolator(overshootInterpolator);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(zv4Var.b.i, f);
                    ofFloat3.addUpdateListener(rv4Var);
                    ofFloat3.setDuration(220L);
                    ofFloat3.setInterpolator(j63Var);
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                    ofFloat4.addUpdateListener(rv4Var);
                    ofFloat4.setStartDelay(220L);
                    ofFloat4.setDuration(600L);
                    ofFloat4.setInterpolator(overshootInterpolator);
                    zv4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                    zv4Var.e0.addListener(new ei2(uv4Var, (byte) 25));
                    zv4Var.e0.start();
                    break;
                } else {
                    zv4Var.l();
                    break;
                }
            default:
                lc9 lc9Var = (lc9) ((cy5) obj).b;
                if (lc9Var.d1 != null && (view = lc9Var.M1) != null) {
                    lc9Var.r1(view, f2, f, true);
                    lc9Var.d1 = null;
                    break;
                }
                break;
        }
    }
}
