// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class te5 extends AnimatorListenerAdapter {
    public final /* synthetic */ se5 a;
    public final /* synthetic */ hd b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ y81 e;
    public final /* synthetic */ ue5 f;

    public te5(ue5 ue5Var, se5 se5Var, hd hdVar, WindowManager windowManager, FrameLayout frameLayout, y81 y81Var) {
        this.f = ue5Var;
        this.a = se5Var;
        this.b = hdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = y81Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        rt7.f(this.f.h).d(new l05((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
