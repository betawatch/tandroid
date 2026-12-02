// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class d2c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h2c b;

    public /* synthetic */ d2c(h2c h2cVar, byte b) {
        this.a = b;
        this.b = h2cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h2c h2cVar = this.b;
        switch (b) {
            case 0:
                h2cVar.w = 0;
                h2cVar.n.setVisibility(8);
                break;
            case 1:
                h2cVar.w = 0;
                break;
            default:
                h2cVar.G.setVisibility(8);
                break;
        }
    }
}
