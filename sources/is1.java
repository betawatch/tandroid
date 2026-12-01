// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class is1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ is1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k02 k02Var;
        FrameLayout frameLayout;
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ov1Var.ua;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    ov1Var.ua.start();
                    break;
                }
                break;
            default:
                if (ov1Var.d3 == this && (k02Var = ov1Var.b1) != null && (frameLayout = ov1Var.c3) != null) {
                    k02Var.j(frameLayout, false, true);
                    break;
                }
                break;
        }
    }
}
