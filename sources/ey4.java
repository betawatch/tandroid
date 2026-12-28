// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ey4(Object obj, float f, float f2, byte b) {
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
                fy4 fy4Var = (fy4) obj;
                ky4 ky4Var = fy4Var.b;
                ValueAnimator valueAnimator = ky4Var.g0;
                cy4 cy4Var = ky4Var.l0;
                cy4 cy4Var2 = ky4Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ky4Var.g0.cancel();
                    ky4Var.g0 = null;
                }
                AnimatorSet animatorSet = ky4Var.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    ky4Var.h0.cancel();
                    ky4Var.h0 = null;
                }
                if (Math.abs(ky4Var.b.d) <= 10.0f) {
                    nm.r(ky4Var.i0);
                    ky4Var.h0 = new AnimatorSet();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ky4Var.b.d, f2);
                    ofFloat.addUpdateListener(cy4Var2);
                    ofFloat.setDuration(220L);
                    h63 h63Var = h63.h;
                    ofFloat.setInterpolator(h63Var);
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat2.addUpdateListener(cy4Var2);
                    ofFloat2.setStartDelay(220L);
                    ofFloat2.setDuration(600L);
                    OvershootInterpolator overshootInterpolator = nm.H;
                    ofFloat2.setInterpolator(overshootInterpolator);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ky4Var.b.i, f);
                    ofFloat3.addUpdateListener(cy4Var);
                    ofFloat3.setDuration(220L);
                    ofFloat3.setInterpolator(h63Var);
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                    ofFloat4.addUpdateListener(cy4Var);
                    ofFloat4.setStartDelay(220L);
                    ofFloat4.setDuration(600L);
                    ofFloat4.setInterpolator(overshootInterpolator);
                    ky4Var.h0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                    ky4Var.h0.addListener(new ti4((Object) fy4Var, (byte) 3));
                    ky4Var.h0.start();
                    break;
                } else {
                    ky4Var.l();
                    break;
                }
            default:
                kf9 kf9Var = (kf9) ((h16) obj).b;
                if (kf9Var.g1 != null && (view = kf9Var.P1) != null) {
                    kf9Var.s1(view, f2, f, true);
                    kf9Var.g1 = null;
                    break;
                }
                break;
        }
    }
}
