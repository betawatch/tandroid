// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b41 b;

    public /* synthetic */ q21(b41 b41Var, byte b) {
        this.a = b;
        this.b = b41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b41 b41Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = b41Var.h;
                f31 f31Var = b41Var.e;
                x21 x21Var = b41Var.q;
                if (x21Var != null && !f31Var.top) {
                    x21Var.b(0.0f);
                    b41Var.q.c(b41Var);
                }
                f31Var.transitionRunningExit = false;
                f31Var.onExitTransitionEnd();
                f31Var.onHide();
                frameLayout.removeView(b41Var.f);
                frameLayout.removeOnLayoutChangeListener(b41Var.c);
                f31Var.onDetach();
                Runnable runnable = b41Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = b41Var.h;
                frameLayout2.removeView(b41Var.f);
                frameLayout2.removeOnLayoutChangeListener(b41Var.c);
                break;
            default:
                b41Var.b();
                break;
        }
    }
}
