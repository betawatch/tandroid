// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q25 b;

    public /* synthetic */ m25(q25 q25Var, byte b) {
        this.a = b;
        this.b = q25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        q25 q25Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = q25Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = q25Var.g0) != null && valueAnimator.isRunning())) {
                    q25Var.j(q25Var.P);
                    break;
                } else {
                    q25Var.n();
                    break;
                }
                break;
            default:
                q25Var.l();
                break;
        }
    }
}
