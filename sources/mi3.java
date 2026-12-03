// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni3 b;

    public /* synthetic */ mi3(ni3 ni3Var, byte b) {
        this.a = b;
        this.b = ni3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni3 ni3Var = this.b;
        switch (b) {
            case 0:
                hk3 hk3Var = ni3Var.c0;
                ValueAnimator valueAnimator = hk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                hk3Var.l0 = null;
                break;
            default:
                ni3Var.x = false;
                ni3Var.invalidate();
                break;
        }
    }
}
