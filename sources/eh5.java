// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class eh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ dh5 a;
    public final /* synthetic */ kd b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ m91 e;
    public final /* synthetic */ fh5 f;

    public eh5(fh5 fh5Var, dh5 dh5Var, kd kdVar, WindowManager windowManager, FrameLayout frameLayout, m91 m91Var) {
        this.f = fh5Var;
        this.a = dh5Var;
        this.b = kdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = m91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        uv7.f(this.f.h).d(new o25((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
