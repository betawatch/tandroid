// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w51 b;

    public /* synthetic */ l41(w51 w51Var, byte b) {
        this.a = b;
        this.b = w51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w51 w51Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = w51Var.h;
                a51 a51Var = w51Var.e;
                s41 s41Var = w51Var.q;
                if (s41Var != null && !a51Var.top) {
                    s41Var.b(0.0f);
                    w51Var.q.c(w51Var);
                }
                a51Var.transitionRunningExit = false;
                a51Var.onExitTransitionEnd();
                a51Var.onHide();
                frameLayout.removeView(w51Var.f);
                frameLayout.removeOnLayoutChangeListener(w51Var.c);
                a51Var.onDetach();
                Runnable runnable = w51Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = w51Var.h;
                frameLayout2.removeView(w51Var.f);
                frameLayout2.removeOnLayoutChangeListener(w51Var.c);
                break;
            default:
                w51Var.b();
                break;
        }
    }
}
