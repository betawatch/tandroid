// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l5c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p5c b;

    public /* synthetic */ l5c(p5c p5cVar, byte b) {
        this.a = b;
        this.b = p5cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p5c p5cVar = this.b;
        switch (b) {
            case 0:
                p5cVar.w = 0;
                p5cVar.n.setVisibility(8);
                break;
            case 1:
                p5cVar.w = 0;
                break;
            default:
                p5cVar.G.setVisibility(8);
                break;
        }
    }
}
