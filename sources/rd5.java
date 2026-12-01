// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rd5 extends AnimatorListenerAdapter {
    public final /* synthetic */ qd5 a;
    public final /* synthetic */ yc b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ l81 e;
    public final /* synthetic */ sd5 f;

    public rd5(sd5 sd5Var, qd5 qd5Var, yc ycVar, WindowManager windowManager, FrameLayout frameLayout, l81 l81Var) {
        this.f = sd5Var;
        this.a = qd5Var;
        this.b = ycVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = l81Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nr7.f(this.f.h).d(new iz4((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
