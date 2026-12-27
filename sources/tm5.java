// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ sm5 a;
    public final /* synthetic */ me b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ wa1 e;
    public final /* synthetic */ um5 f;

    public tm5(um5 um5Var, sm5 sm5Var, me meVar, WindowManager windowManager, FrameLayout frameLayout, wa1 wa1Var) {
        this.f = um5Var;
        this.a = sm5Var;
        this.b = meVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = wa1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        q28.f(this.f.h).d(new i75((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 8));
    }
}
