// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q51 b;

    public /* synthetic */ f41(q51 q51Var, byte b) {
        this.a = b;
        this.b = q51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q51 q51Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = q51Var.h;
                u41 u41Var = q51Var.e;
                m41 m41Var = q51Var.q;
                if (m41Var != null && !u41Var.top) {
                    m41Var.b(0.0f);
                    q51Var.q.c(q51Var);
                }
                u41Var.transitionRunningExit = false;
                u41Var.onExitTransitionEnd();
                u41Var.onHide();
                frameLayout.removeView(q51Var.f);
                frameLayout.removeOnLayoutChangeListener(q51Var.c);
                u41Var.onDetach();
                Runnable runnable = q51Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = q51Var.h;
                frameLayout2.removeView(q51Var.f);
                frameLayout2.removeOnLayoutChangeListener(q51Var.c);
                break;
            default:
                q51Var.b();
                break;
        }
    }
}
