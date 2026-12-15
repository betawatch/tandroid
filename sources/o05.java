// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y05 b;

    public /* synthetic */ o05(y05 y05Var, byte b) {
        this.a = b;
        this.b = y05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y05 y05Var = this.b;
        switch (b) {
            case 0:
                y05Var.m1 = false;
                break;
            default:
                Object obj = y05.N1;
                if (!y05Var.I && y05Var.I1 > 0) {
                    ValueAnimator valueAnimator = y05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    y05Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new e64((Object) y05Var, y05Var.I1, (Object) new int[1], (byte) 1));
                    y05Var.M1.setDuration(250L);
                    y05Var.M1.setInterpolator(kb.w);
                    y05Var.M1.start();
                    break;
                }
                break;
        }
    }
}
