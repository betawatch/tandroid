// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ox0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ tw0 c;
    public final /* synthetic */ xx0 d;

    public ox0(xx0 xx0Var, int i, int i2, tw0 tw0Var) {
        this.d = xx0Var;
        this.a = i;
        this.b = i2;
        this.c = tw0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = im2.f(1.0f, this.a, this.b);
        xx0 xx0Var = this.d;
        xx0Var.V = f;
        xx0Var.i();
        wx0 wx0Var = xx0Var.f;
        wx0Var.invalidate();
        ux0 ux0Var = xx0Var.b0;
        ux0Var.setBackgroundColor(xx0Var.V);
        tw0 tw0Var = this.c;
        tw0Var.h(ux0Var, 1.0f);
        xx0Var.a = tw0Var.c(eve.rj);
        wx0Var.invalidate();
    }
}
