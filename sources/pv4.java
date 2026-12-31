// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pv4(Object obj, float f, float f2, byte b) {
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
                qv4 qv4Var = (qv4) obj;
                vv4 vv4Var = qv4Var.b;
                ValueAnimator valueAnimator = vv4Var.g0;
                nv4 nv4Var = vv4Var.l0;
                nv4 nv4Var2 = vv4Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    vv4Var.g0.cancel();
                    vv4Var.g0 = null;
                }
                AnimatorSet animatorSet = vv4Var.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    vv4Var.h0.cancel();
                    vv4Var.h0 = null;
                }
                if (Math.abs(vv4Var.b.d) <= 10.0f) {
                    pm.r(vv4Var.i0);
                    vv4Var.h0 = new AnimatorSet();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(vv4Var.b.d, f2);
                    ofFloat.addUpdateListener(nv4Var2);
                    ofFloat.setDuration(220L);
                    t43 t43Var = t43.h;
                    ofFloat.setInterpolator(t43Var);
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat2.addUpdateListener(nv4Var2);
                    ofFloat2.setStartDelay(220L);
                    ofFloat2.setDuration(600L);
                    OvershootInterpolator overshootInterpolator = pm.H;
                    ofFloat2.setInterpolator(overshootInterpolator);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(vv4Var.b.i, f);
                    ofFloat3.addUpdateListener(nv4Var);
                    ofFloat3.setDuration(220L);
                    ofFloat3.setInterpolator(t43Var);
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                    ofFloat4.addUpdateListener(nv4Var);
                    ofFloat4.setStartDelay(220L);
                    ofFloat4.setDuration(600L);
                    ofFloat4.setInterpolator(overshootInterpolator);
                    vv4Var.h0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                    vv4Var.h0.addListener(new qg4((Object) qv4Var, (byte) 3));
                    vv4Var.h0.start();
                    break;
                } else {
                    vv4Var.l();
                    break;
                }
            default:
                rb9 rb9Var = (rb9) ((xx5) obj).b;
                if (rb9Var.g1 != null && (view = rb9Var.P1) != null) {
                    rb9Var.s1(view, f2, f, true);
                    rb9Var.g1 = null;
                    break;
                }
                break;
        }
    }
}
