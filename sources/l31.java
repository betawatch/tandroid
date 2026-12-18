// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w41 b;

    public /* synthetic */ l31(w41 w41Var, byte b) {
        this.a = b;
        this.b = w41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w41 w41Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = w41Var.h;
                a41 a41Var = w41Var.e;
                s31 s31Var = w41Var.q;
                if (s31Var != null && !a41Var.top) {
                    s31Var.b(0.0f);
                    w41Var.q.c(w41Var);
                }
                a41Var.transitionRunningExit = false;
                a41Var.onExitTransitionEnd();
                a41Var.onHide();
                frameLayout.removeView(w41Var.f);
                frameLayout.removeOnLayoutChangeListener(w41Var.c);
                a41Var.onDetach();
                Runnable runnable = w41Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = w41Var.h;
                frameLayout2.removeView(w41Var.f);
                frameLayout2.removeOnLayoutChangeListener(w41Var.c);
                break;
            default:
                w41Var.b();
                break;
        }
    }
}
