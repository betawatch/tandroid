// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ rh5 a;
    public final /* synthetic */ ie b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ t91 e;
    public final /* synthetic */ th5 f;

    public sh5(th5 th5Var, rh5 rh5Var, ie ieVar, WindowManager windowManager, FrameLayout frameLayout, t91 t91Var) {
        this.f = th5Var;
        this.a = rh5Var;
        this.b = ieVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = t91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ex7.f(this.f.h).d(new j35((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 8));
    }
}
