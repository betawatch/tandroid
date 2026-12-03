// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class me5 extends AnimatorListenerAdapter {
    public final /* synthetic */ le5 a;
    public final /* synthetic */ hd b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ y81 e;
    public final /* synthetic */ ne5 f;

    public me5(ne5 ne5Var, le5 le5Var, hd hdVar, WindowManager windowManager, FrameLayout frameLayout, y81 y81Var) {
        this.f = ne5Var;
        this.a = le5Var;
        this.b = hdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = y81Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        es7.f(this.f.h).d(new d05((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
