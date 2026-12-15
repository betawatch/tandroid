// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b15 b;

    public /* synthetic */ r05(b15 b15Var, byte b) {
        this.a = b;
        this.b = b15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b15 b15Var = this.b;
        switch (b) {
            case 0:
                b15Var.m1 = false;
                break;
            default:
                Object obj = b15.N1;
                if (!b15Var.I && b15Var.I1 > 0) {
                    ValueAnimator valueAnimator = b15Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    b15Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new f64((Object) b15Var, b15Var.I1, (Object) new int[1], (byte) 1));
                    b15Var.M1.setDuration(250L);
                    b15Var.M1.setInterpolator(kb.w);
                    b15Var.M1.start();
                    break;
                }
                break;
        }
    }
}
