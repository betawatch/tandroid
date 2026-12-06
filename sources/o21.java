// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z31 b;

    public /* synthetic */ o21(z31 z31Var, byte b) {
        this.a = b;
        this.b = z31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z31 z31Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = z31Var.h;
                d31 d31Var = z31Var.e;
                v21 v21Var = z31Var.q;
                if (v21Var != null && !d31Var.top) {
                    v21Var.b(0.0f);
                    z31Var.q.c(z31Var);
                }
                d31Var.transitionRunningExit = false;
                d31Var.onExitTransitionEnd();
                d31Var.onHide();
                frameLayout.removeView(z31Var.f);
                frameLayout.removeOnLayoutChangeListener(z31Var.c);
                d31Var.onDetach();
                Runnable runnable = z31Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = z31Var.h;
                frameLayout2.removeView(z31Var.f);
                frameLayout2.removeOnLayoutChangeListener(z31Var.c);
                break;
            default:
                z31Var.b();
                break;
        }
    }
}
