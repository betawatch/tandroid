// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow4 b;

    public /* synthetic */ kw4(ow4 ow4Var, byte b) {
        this.a = b;
        this.b = ow4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ow4 ow4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ow4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ow4Var.d0) != null && valueAnimator.isRunning())) {
                    ow4Var.j(ow4Var.M);
                    break;
                } else {
                    ow4Var.n();
                    break;
                }
                break;
            default:
                ow4Var.l();
                break;
        }
    }
}
