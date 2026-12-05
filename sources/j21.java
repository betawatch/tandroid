// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u31 b;

    public /* synthetic */ j21(u31 u31Var, byte b) {
        this.a = b;
        this.b = u31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u31 u31Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = u31Var.h;
                y21 y21Var = u31Var.e;
                q21 q21Var = u31Var.q;
                if (q21Var != null && !y21Var.top) {
                    q21Var.b(0.0f);
                    u31Var.q.c(u31Var);
                }
                y21Var.transitionRunningExit = false;
                y21Var.onExitTransitionEnd();
                y21Var.onHide();
                frameLayout.removeView(u31Var.f);
                frameLayout.removeOnLayoutChangeListener(u31Var.c);
                y21Var.onDetach();
                Runnable runnable = u31Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = u31Var.h;
                frameLayout2.removeView(u31Var.f);
                frameLayout2.removeOnLayoutChangeListener(u31Var.c);
                break;
            default:
                u31Var.b();
                break;
        }
    }
}
