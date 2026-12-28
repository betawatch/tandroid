// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ oq1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a12 a12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                if (yv1Var.h3 == this && (a12Var = yv1Var.f1) != null && (frameLayout = yv1Var.g3) != null) {
                    a12Var.j(frameLayout, false, true);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = yv1Var.Ea;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    yv1Var.Ea.start();
                    break;
                }
                break;
        }
    }
}
