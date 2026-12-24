// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dn3 b;

    public /* synthetic */ cn3(dn3 dn3Var, byte b) {
        this.a = b;
        this.b = dn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dn3 dn3Var = this.b;
        switch (b) {
            case 0:
                vo3 vo3Var = dn3Var.f0;
                ValueAnimator valueAnimator = vo3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                vo3Var.o0 = null;
                break;
            default:
                dn3Var.x = false;
                dn3Var.invalidate();
                break;
        }
    }
}
