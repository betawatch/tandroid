// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gr3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo9 b;
    public final /* synthetic */ am3 c;
    public final /* synthetic */ do3 d;

    public /* synthetic */ gr3(do3 do3Var, vo9 vo9Var, am3 am3Var, byte b) {
        this.a = b;
        this.d = do3Var;
        this.b = vo9Var;
        this.c = am3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vo9 vo9Var = this.b;
        do3 do3Var = this.d;
        am3 am3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                am3Var.setClipProgress(0.0f);
                am3Var.setElevation(0.0f);
                do3Var.d(vo9Var);
                do3Var.x.remove(vo9Var);
                do3Var.A();
                break;
            default:
                animator.removeAllListeners();
                am3Var.setClipProgress(0.0f);
                am3Var.setElevation(0.0f);
                do3Var.d(vo9Var);
                do3Var.x.remove(vo9Var);
                do3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        do3 do3Var = this.d;
        switch (b) {
            case 0:
                do3Var.y();
                break;
            default:
                do3Var.y();
                break;
        }
    }
}
