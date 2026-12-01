// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th3 b;

    public /* synthetic */ sh3(th3 th3Var, byte b) {
        this.a = b;
        this.b = th3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        th3 th3Var = this.b;
        switch (b) {
            case 0:
                nj3 nj3Var = th3Var.c0;
                ValueAnimator valueAnimator = nj3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                nj3Var.l0 = null;
                break;
            default:
                th3Var.x = false;
                th3Var.invalidate();
                break;
        }
    }
}
