// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c41 b;

    public /* synthetic */ s21(c41 c41Var, byte b) {
        this.a = b;
        this.b = c41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c41 c41Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = c41Var.h;
                h31 h31Var = c41Var.e;
                z21 z21Var = c41Var.q;
                if (z21Var != null && !h31Var.top) {
                    z21Var.b(0.0f);
                    c41Var.q.c(c41Var);
                }
                h31Var.transitionRunningExit = false;
                h31Var.onExitTransitionEnd();
                h31Var.onHide();
                frameLayout.removeView(c41Var.f);
                frameLayout.removeOnLayoutChangeListener(c41Var.c);
                h31Var.onDetach();
                Runnable runnable = c41Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = c41Var.h;
                frameLayout2.removeView(c41Var.f);
                frameLayout2.removeOnLayoutChangeListener(c41Var.c);
                break;
            default:
                c41Var.b();
                break;
        }
    }
}
