// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pn3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj9 b;
    public final /* synthetic */ ii3 c;
    public final /* synthetic */ mk3 d;

    public /* synthetic */ pn3(mk3 mk3Var, cj9 cj9Var, ii3 ii3Var, byte b) {
        this.a = b;
        this.d = mk3Var;
        this.b = cj9Var;
        this.c = ii3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cj9 cj9Var = this.b;
        mk3 mk3Var = this.d;
        ii3 ii3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                ii3Var.setClipProgress(0.0f);
                ii3Var.setElevation(0.0f);
                mk3Var.d(cj9Var);
                mk3Var.x.remove(cj9Var);
                mk3Var.A();
                break;
            default:
                animator.removeAllListeners();
                ii3Var.setClipProgress(0.0f);
                ii3Var.setElevation(0.0f);
                mk3Var.d(cj9Var);
                mk3Var.x.remove(cj9Var);
                mk3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        mk3 mk3Var = this.d;
        switch (b) {
            case 0:
                mk3Var.y();
                break;
            default:
                mk3Var.y();
                break;
        }
    }
}
