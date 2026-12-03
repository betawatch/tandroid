// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ke5 extends AnimatorListenerAdapter {
    public final /* synthetic */ je5 a;
    public final /* synthetic */ gd b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ x81 e;
    public final /* synthetic */ le5 f;

    public ke5(le5 le5Var, je5 je5Var, gd gdVar, WindowManager windowManager, FrameLayout frameLayout, x81 x81Var) {
        this.f = le5Var;
        this.a = je5Var;
        this.b = gdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = x81Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ds7.f(this.f.h).d(new b05((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
