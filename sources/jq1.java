// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
