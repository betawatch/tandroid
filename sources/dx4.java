// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dx4(Object obj, float f, float f2, byte b) {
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
                ex4 ex4Var = (ex4) obj;
                jx4 jx4Var = ex4Var.b;
                ValueAnimator valueAnimator = jx4Var.d0;
                bx4 bx4Var = jx4Var.i0;
                bx4 bx4Var2 = jx4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    jx4Var.d0.cancel();
                    jx4Var.d0 = null;
                }
                AnimatorSet animatorSet = jx4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    jx4Var.e0.cancel();
                    jx4Var.e0 = null;
                }
                if (Math.abs(jx4Var.b.d) <= 10.0f) {
                    bm.r(jx4Var.f0);
                    jx4Var.e0 = new AnimatorSet();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(jx4Var.b.d, f2);
                    ofFloat.addUpdateListener(bx4Var2);
                    ofFloat.setDuration(220L);
                    f73 f73Var = f73.h;
                    ofFloat.setInterpolator(f73Var);
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat2.addUpdateListener(bx4Var2);
                    ofFloat2.setStartDelay(220L);
                    ofFloat2.setDuration(600L);
                    OvershootInterpolator overshootInterpolator = bm.H;
                    ofFloat2.setInterpolator(overshootInterpolator);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(jx4Var.b.i, f);
                    ofFloat3.addUpdateListener(bx4Var);
                    ofFloat3.setDuration(220L);
                    ofFloat3.setInterpolator(f73Var);
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                    ofFloat4.addUpdateListener(bx4Var);
                    ofFloat4.setStartDelay(220L);
                    ofFloat4.setDuration(600L);
                    ofFloat4.setInterpolator(overshootInterpolator);
                    jx4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                    jx4Var.e0.addListener(new zi2(ex4Var, (byte) 29));
                    jx4Var.e0.start();
                    break;
                } else {
                    jx4Var.l();
                    break;
                }
            default:
                gg9 gg9Var = (gg9) ((w06) obj).b;
                if (gg9Var.d1 != null && (view = gg9Var.M1) != null) {
                    gg9Var.r1(view, f2, f, true);
                    gg9Var.d1 = null;
                    break;
                }
                break;
        }
    }
}
