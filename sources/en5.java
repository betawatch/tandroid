// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class en5 extends AnimatorListenerAdapter {
    public final /* synthetic */ dn5 a;
    public final /* synthetic */ me b;
    public final /* synthetic */ WindowManager c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ db1 e;
    public final /* synthetic */ fn5 f;

    public en5(fn5 fn5Var, dn5 dn5Var, me meVar, WindowManager windowManager, FrameLayout frameLayout, db1 db1Var) {
        this.f = fn5Var;
        this.a = dn5Var;
        this.b = meVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = db1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        j38.f(this.f.h).d(new p75((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (Object) this.e, (byte) 8));
    }
}
