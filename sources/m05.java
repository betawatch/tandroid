// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w05 b;

    public /* synthetic */ m05(w05 w05Var, byte b) {
        this.a = b;
        this.b = w05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w05 w05Var = this.b;
        switch (b) {
            case 0:
                w05Var.m1 = false;
                break;
            default:
                Object obj = w05.N1;
                if (!w05Var.I && w05Var.I1 > 0) {
                    ValueAnimator valueAnimator = w05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    w05Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new c64((Object) w05Var, w05Var.I1, (Object) new int[1], (byte) 1));
                    w05Var.M1.setDuration(250L);
                    w05Var.M1.setInterpolator(kb.w);
                    w05Var.M1.start();
                    break;
                }
                break;
        }
    }
}
