// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d7g extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7g b;

    public /* synthetic */ d7g(e7g e7gVar, byte b) {
        this.a = b;
        this.b = e7gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e7g e7gVar = this.b;
        switch (b) {
            case 0:
                e7gVar.H = null;
                break;
            default:
                e7gVar.H = null;
                break;
        }
    }
}
