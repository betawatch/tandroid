// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ rc5 a;
    public final /* synthetic */ zc b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ a81 e;
    public final /* synthetic */ tc5 f;

    public sc5(tc5 tc5Var, rc5 rc5Var, zc zcVar, WindowManager windowManager, FrameLayout frameLayout, a81 a81Var) {
        this.f = tc5Var;
        this.a = rc5Var;
        this.b = zcVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = a81Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        lq7.f(this.f.h).d(new ly4((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
