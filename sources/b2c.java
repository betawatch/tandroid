// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class b2c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c2c b;

    public /* synthetic */ b2c(c2c c2cVar, byte b) {
        this.a = b;
        this.b = c2cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c2c c2cVar = this.b;
        switch (b) {
            case 0:
                c2cVar.b.s.setVisibility(8);
                break;
            default:
                c2cVar.b.a.setVisibility(8);
                break;
        }
    }
}
