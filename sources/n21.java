// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w31 b;

    public /* synthetic */ n21(w31 w31Var, byte b) {
        this.a = b;
        this.b = w31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w31 w31Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = w31Var.h;
                c31 c31Var = w31Var.e;
                u21 u21Var = w31Var.q;
                if (u21Var != null && !c31Var.top) {
                    u21Var.b(0.0f);
                    w31Var.q.c(w31Var);
                }
                c31Var.transitionRunningExit = false;
                c31Var.onExitTransitionEnd();
                c31Var.onHide();
                frameLayout.removeView(w31Var.f);
                frameLayout.removeOnLayoutChangeListener(w31Var.c);
                c31Var.onDetach();
                Runnable runnable = w31Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = w31Var.h;
                frameLayout2.removeView(w31Var.f);
                frameLayout2.removeOnLayoutChangeListener(w31Var.c);
                break;
            default:
                w31Var.b();
                break;
        }
    }
}
