// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ ph5 a;
    public final /* synthetic */ ie b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ s91 e;
    public final /* synthetic */ rh5 f;

    public qh5(rh5 rh5Var, ph5 ph5Var, ie ieVar, WindowManager windowManager, FrameLayout frameLayout, s91 s91Var) {
        this.f = rh5Var;
        this.a = ph5Var;
        this.b = ieVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = s91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yv7.f(this.f.h).d(new i35((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 8));
    }
}
