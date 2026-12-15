// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z05 b;

    public /* synthetic */ p05(z05 z05Var, byte b) {
        this.a = b;
        this.b = z05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z05 z05Var = this.b;
        switch (b) {
            case 0:
                z05Var.m1 = false;
                break;
            default:
                Object obj = z05.N1;
                if (!z05Var.I && z05Var.I1 > 0) {
                    ValueAnimator valueAnimator = z05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    z05Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new f64((Object) z05Var, z05Var.I1, (Object) new int[1], (byte) 1));
                    z05Var.M1.setDuration(250L);
                    z05Var.M1.setInterpolator(kb.w);
                    z05Var.M1.start();
                    break;
                }
                break;
        }
    }
}
