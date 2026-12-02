// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class le5 extends AnimatorListenerAdapter {
    public final /* synthetic */ ke5 a;
    public final /* synthetic */ gd b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ x81 e;
    public final /* synthetic */ me5 f;

    public le5(me5 me5Var, ke5 ke5Var, gd gdVar, WindowManager windowManager, FrameLayout frameLayout, x81 x81Var) {
        this.f = me5Var;
        this.a = ke5Var;
        this.b = gdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = x81Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        es7.f(this.f.h).d(new c05((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
