// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj3 b;

    public /* synthetic */ jj3(kj3 kj3Var, byte b) {
        this.a = b;
        this.b = kj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj3 kj3Var = this.b;
        switch (b) {
            case 0:
                dl3 dl3Var = kj3Var.c0;
                ValueAnimator valueAnimator = dl3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                dl3Var.l0 = null;
                break;
            default:
                kj3Var.x = false;
                kj3Var.invalidate();
                break;
        }
    }
}
