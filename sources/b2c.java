// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b2c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f2c b;

    public /* synthetic */ b2c(f2c f2cVar, byte b) {
        this.a = b;
        this.b = f2cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f2c f2cVar = this.b;
        switch (b) {
            case 0:
                f2cVar.w = 0;
                f2cVar.n.setVisibility(8);
                break;
            case 1:
                f2cVar.w = 0;
                break;
            default:
                f2cVar.G.setVisibility(8);
                break;
        }
    }
}
