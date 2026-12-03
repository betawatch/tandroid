// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class u2c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v2c b;

    public /* synthetic */ u2c(v2c v2cVar, byte b) {
        this.a = b;
        this.b = v2cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v2c v2cVar = this.b;
        switch (b) {
            case 0:
                v2cVar.b.s.setVisibility(8);
                break;
            default:
                v2cVar.b.a.setVisibility(8);
                break;
        }
    }
}
