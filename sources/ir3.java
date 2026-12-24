// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ir3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vp9 b;
    public final /* synthetic */ cm3 c;
    public final /* synthetic */ fo3 d;

    public /* synthetic */ ir3(fo3 fo3Var, vp9 vp9Var, cm3 cm3Var, byte b) {
        this.a = b;
        this.d = fo3Var;
        this.b = vp9Var;
        this.c = cm3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vp9 vp9Var = this.b;
        fo3 fo3Var = this.d;
        cm3 cm3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                cm3Var.setClipProgress(0.0f);
                cm3Var.setElevation(0.0f);
                fo3Var.d(vp9Var);
                fo3Var.x.remove(vp9Var);
                fo3Var.A();
                break;
            default:
                animator.removeAllListeners();
                cm3Var.setClipProgress(0.0f);
                cm3Var.setElevation(0.0f);
                fo3Var.d(vp9Var);
                fo3Var.x.remove(vp9Var);
                fo3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        fo3 fo3Var = this.d;
        switch (b) {
            case 0:
                fo3Var.y();
                break;
            default:
                fo3Var.y();
                break;
        }
    }
}
