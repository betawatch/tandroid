// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ lq1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d12 d12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                if (hw1Var.d3 == this && (d12Var = hw1Var.b1) != null && (frameLayout = hw1Var.c3) != null) {
                    d12Var.j(frameLayout, false, true);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = hw1Var.ya;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    hw1Var.ya.start();
                    break;
                }
                break;
        }
    }
}
