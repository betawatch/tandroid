// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fs1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ fs1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c32 c32Var;
        FrameLayout frameLayout;
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                if (yx1Var.h3 == this && (c32Var = yx1Var.f1) != null && (frameLayout = yx1Var.g3) != null) {
                    c32Var.j(frameLayout, false, true);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = yx1Var.Da;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    yx1Var.Da.start();
                    break;
                }
                break;
        }
    }
}
