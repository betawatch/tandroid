// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e41 b;

    public /* synthetic */ t21(e41 e41Var, byte b) {
        this.a = b;
        this.b = e41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e41 e41Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = e41Var.h;
                i31 i31Var = e41Var.e;
                a31 a31Var = e41Var.q;
                if (a31Var != null && !i31Var.top) {
                    a31Var.b(0.0f);
                    e41Var.q.c(e41Var);
                }
                i31Var.transitionRunningExit = false;
                i31Var.onExitTransitionEnd();
                i31Var.onHide();
                frameLayout.removeView(e41Var.f);
                frameLayout.removeOnLayoutChangeListener(e41Var.c);
                i31Var.onDetach();
                Runnable runnable = e41Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = e41Var.h;
                frameLayout2.removeView(e41Var.f);
                frameLayout2.removeOnLayoutChangeListener(e41Var.c);
                break;
            default:
                e41Var.b();
                break;
        }
    }
}
