// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t31 b;

    public /* synthetic */ i21(t31 t31Var, byte b) {
        this.a = b;
        this.b = t31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t31 t31Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = t31Var.h;
                x21 x21Var = t31Var.e;
                p21 p21Var = t31Var.q;
                if (p21Var != null && !x21Var.top) {
                    p21Var.b(0.0f);
                    t31Var.q.c(t31Var);
                }
                x21Var.transitionRunningExit = false;
                x21Var.onExitTransitionEnd();
                x21Var.onHide();
                frameLayout.removeView(t31Var.f);
                frameLayout.removeOnLayoutChangeListener(t31Var.c);
                x21Var.onDetach();
                Runnable runnable = t31Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = t31Var.h;
                frameLayout2.removeView(t31Var.f);
                frameLayout2.removeOnLayoutChangeListener(t31Var.c);
                break;
            default:
                t31Var.b();
                break;
        }
    }
}
