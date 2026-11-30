// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ob5 extends AnimatorListenerAdapter {
    public final /* synthetic */ nb5 a;
    public final /* synthetic */ yc b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ a81 e;
    public final /* synthetic */ pb5 f;

    public ob5(pb5 pb5Var, nb5 nb5Var, yc ycVar, WindowManager windowManager, FrameLayout frameLayout, a81 a81Var) {
        this.f = pb5Var;
        this.a = nb5Var;
        this.b = ycVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = a81Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ep7.f(this.f.h).d(new qx4((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 7));
    }
}
