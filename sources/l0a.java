// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l0a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n0a b;

    public /* synthetic */ l0a(n0a n0aVar, byte b) {
        this.a = b;
        this.b = n0aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n0a n0aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                n0aVar.K = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                n0aVar.K = null;
                break;
            default:
                super.onAnimationEnd(animator);
                n0aVar.P = 0.0f;
                n0aVar.K = null;
                n0aVar.O = false;
                n0aVar.d(true, false);
                break;
        }
    }
}
