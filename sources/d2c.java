// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
