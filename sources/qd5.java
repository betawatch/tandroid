// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qd5 extends AnimatorListenerAdapter {
    public final /* synthetic */ pd5 a;
    public final /* synthetic */ yc b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ l81 e;
    public final /* synthetic */ rd5 f;

    public qd5(rd5 rd5Var, pd5 pd5Var, yc ycVar, WindowManager windowManager, FrameLayout frameLayout, l81 l81Var) {
        this.f = rd5Var;
        this.a = pd5Var;
        this.b = ycVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = l81Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        or7.f(this.f.h).d(new hz4((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
