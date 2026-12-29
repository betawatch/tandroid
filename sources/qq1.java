// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ qq1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b12 b12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                if (yv1Var.h3 == this && (b12Var = yv1Var.f1) != null && (frameLayout = yv1Var.g3) != null) {
                    b12Var.j(frameLayout, false, true);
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
