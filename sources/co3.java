// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class co3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci9 b;
    public final /* synthetic */ yi3 c;
    public final /* synthetic */ bl3 d;

    public /* synthetic */ co3(bl3 bl3Var, ci9 ci9Var, yi3 yi3Var, byte b) {
        this.a = b;
        this.d = bl3Var;
        this.b = ci9Var;
        this.c = yi3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ci9 ci9Var = this.b;
        bl3 bl3Var = this.d;
        yi3 yi3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                yi3Var.setClipProgress(0.0f);
                yi3Var.setElevation(0.0f);
                bl3Var.d(ci9Var);
                bl3Var.x.remove(ci9Var);
                bl3Var.A();
                break;
            default:
                animator.removeAllListeners();
                yi3Var.setClipProgress(0.0f);
                yi3Var.setElevation(0.0f);
                bl3Var.d(ci9Var);
                bl3Var.x.remove(ci9Var);
                bl3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        bl3 bl3Var = this.d;
        switch (b) {
            case 0:
                bl3Var.y();
                break;
            default:
                bl3Var.y();
                break;
        }
    }
}
