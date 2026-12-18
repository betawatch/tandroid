// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;

    public /* synthetic */ gr1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f22 f22Var;
        FrameLayout frameLayout;
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                if (zw1Var.g3 == this && (f22Var = zw1Var.e1) != null && (frameLayout = zw1Var.f3) != null) {
                    f22Var.j(frameLayout, false, true);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = zw1Var.Ba;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    zw1Var.Ba.start();
                    break;
                }
                break;
        }
    }
}
