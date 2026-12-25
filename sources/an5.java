// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class an5 extends AnimatorListenerAdapter {
    public final /* synthetic */ zm5 a;
    public final /* synthetic */ me b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ bb1 e;
    public final /* synthetic */ bn5 f;

    public an5(bn5 bn5Var, zm5 zm5Var, me meVar, WindowManager windowManager, FrameLayout frameLayout, bb1 bb1Var) {
        this.f = bn5Var;
        this.a = zm5Var;
        this.b = meVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = bb1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        v28.f(this.f.h).d(new m75((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 8));
    }
}
