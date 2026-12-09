// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uuc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vuc b;

    public /* synthetic */ uuc(vuc vucVar, byte b) {
        this.a = b;
        this.b = vucVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vuc vucVar = this.b;
        switch (b) {
            case 0:
                vucVar.b.setVisibility(8);
                break;
            default:
                vucVar.c.setVisibility(8);
                break;
        }
    }
}
