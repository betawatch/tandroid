// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class li3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi3 b;

    public /* synthetic */ li3(mi3 mi3Var, byte b) {
        this.a = b;
        this.b = mi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mi3 mi3Var = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var = mi3Var.c0;
                ValueAnimator valueAnimator = gk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                gk3Var.l0 = null;
                break;
            default:
                mi3Var.x = false;
                mi3Var.invalidate();
                break;
        }
    }
}
