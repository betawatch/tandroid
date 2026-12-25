// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ds1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;

    public /* synthetic */ ds1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a32 a32Var;
        FrameLayout frameLayout;
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                if (wx1Var.h3 == this && (a32Var = wx1Var.f1) != null && (frameLayout = wx1Var.g3) != null) {
                    a32Var.j(frameLayout, false, true);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = wx1Var.Da;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    wx1Var.Da.start();
                    break;
                }
                break;
        }
    }
}
