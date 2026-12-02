// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jsc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lsc b;

    public /* synthetic */ jsc(lsc lscVar, byte b) {
        this.a = b;
        this.b = lscVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lsc lscVar = this.b;
        switch (b) {
            case 0:
                lscVar.r = 0;
                lscVar.invalidate();
                break;
            default:
                lscVar.s = 0;
                lscVar.invalidate();
                break;
        }
    }
}
