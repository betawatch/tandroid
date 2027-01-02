// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b4f extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e4f b;

    public /* synthetic */ b4f(e4f e4fVar, byte b) {
        this.a = b;
        this.b = e4fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e4f e4fVar = this.b;
        switch (b) {
            case 0:
                e4fVar.w = 0;
                e4fVar.n.setVisibility(8);
                break;
            case 1:
                e4fVar.w = 0;
                break;
            default:
                e4fVar.J.setVisibility(8);
                break;
        }
    }
}
