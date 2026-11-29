// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ kc5 a;
    public final /* synthetic */ zd b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ a91 e;
    public final /* synthetic */ mc5 f;

    public lc5(mc5 mc5Var, kc5 kc5Var, zd zdVar, WindowManager windowManager, FrameLayout frameLayout, a91 a91Var) {
        this.f = mc5Var;
        this.a = kc5Var;
        this.b = zdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = a91Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        op7.f(this.f.h).d(new my4((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
