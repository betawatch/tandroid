// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ch5 extends AnimatorListenerAdapter {
    public final /* synthetic */ bh5 a;
    public final /* synthetic */ kd b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ m91 e;
    public final /* synthetic */ dh5 f;

    public ch5(dh5 dh5Var, bh5 bh5Var, kd kdVar, WindowManager windowManager, FrameLayout frameLayout, m91 m91Var) {
        this.f = dh5Var;
        this.a = bh5Var;
        this.b = kdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = m91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        sv7.f(this.f.h).d(new m25((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
