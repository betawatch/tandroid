// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class eg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ dg5 a;
    public final /* synthetic */ jd b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ j91 e;
    public final /* synthetic */ fg5 f;

    public eg5(fg5 fg5Var, dg5 dg5Var, jd jdVar, WindowManager windowManager, FrameLayout frameLayout, j91 j91Var) {
        this.f = fg5Var;
        this.a = dg5Var;
        this.b = jdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = j91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ru7.f(this.f.h).d(new v15((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
