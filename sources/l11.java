// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w21 b;

    public /* synthetic */ l11(w21 w21Var, byte b) {
        this.a = b;
        this.b = w21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w21 w21Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = w21Var.h;
                a21 a21Var = w21Var.e;
                s11 s11Var = w21Var.q;
                if (s11Var != null && !a21Var.top) {
                    s11Var.b(0.0f);
                    w21Var.q.c(w21Var);
                }
                a21Var.transitionRunningExit = false;
                a21Var.onExitTransitionEnd();
                a21Var.onHide();
                frameLayout.removeView(w21Var.f);
                frameLayout.removeOnLayoutChangeListener(w21Var.c);
                a21Var.onDetach();
                Runnable runnable = w21Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = w21Var.h;
                frameLayout2.removeView(w21Var.f);
                frameLayout2.removeOnLayoutChangeListener(w21Var.c);
                break;
            default:
                w21Var.b();
                break;
        }
    }
}
