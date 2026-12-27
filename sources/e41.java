// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p51 b;

    public /* synthetic */ e41(p51 p51Var, byte b) {
        this.a = b;
        this.b = p51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p51 p51Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = p51Var.h;
                t41 t41Var = p51Var.e;
                l41 l41Var = p51Var.q;
                if (l41Var != null && !t41Var.top) {
                    l41Var.b(0.0f);
                    p51Var.q.c(p51Var);
                }
                t41Var.transitionRunningExit = false;
                t41Var.onExitTransitionEnd();
                t41Var.onHide();
                frameLayout.removeView(p51Var.f);
                frameLayout.removeOnLayoutChangeListener(p51Var.c);
                t41Var.onDetach();
                Runnable runnable = p51Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = p51Var.h;
                frameLayout2.removeView(p51Var.f);
                frameLayout2.removeOnLayoutChangeListener(p51Var.c);
                break;
            default:
                p51Var.b();
                break;
        }
    }
}
