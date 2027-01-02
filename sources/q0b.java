// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q0b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r0b b;

    public /* synthetic */ q0b(r0b r0bVar, byte b) {
        this.a = b;
        this.b = r0bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r0b r0bVar = this.b;
        switch (b) {
            case 0:
                r0bVar.s.setVisibility(8);
                break;
            case 1:
                r0bVar.s.setVisibility(8);
                break;
            default:
                r0bVar.s.setVisibility(8);
                break;
        }
    }
}
