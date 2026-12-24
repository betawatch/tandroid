// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ph5 extends AnimatorListenerAdapter {
    public final /* synthetic */ oh5 a;
    public final /* synthetic */ kd b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ j91 e;
    public final /* synthetic */ qh5 f;

    public ph5(qh5 qh5Var, oh5 oh5Var, kd kdVar, WindowManager windowManager, FrameLayout frameLayout, j91 j91Var) {
        this.f = qh5Var;
        this.a = oh5Var;
        this.b = kdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = j91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        xw7.f(this.f.h).d(new n25((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 8));
    }
}
