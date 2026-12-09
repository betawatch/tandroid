// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;

    public /* synthetic */ gt1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g12 g12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = kw1Var.ua;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    kw1Var.ua.start();
                    break;
                }
                break;
            default:
                if (kw1Var.d3 == this && (g12Var = kw1Var.b1) != null && (frameLayout = kw1Var.c3) != null) {
                    g12Var.j(frameLayout, false, true);
                    break;
                }
                break;
        }
    }
}
