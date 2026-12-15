// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ jq1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d12 d12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                if (gw1Var.d3 == this && (d12Var = gw1Var.b1) != null && (frameLayout = gw1Var.c3) != null) {
                    d12Var.j(frameLayout, false, true);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = gw1Var.xa;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    gw1Var.xa.start();
                    break;
                }
                break;
        }
    }
}
