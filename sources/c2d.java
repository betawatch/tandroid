// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c2d extends AnimatorListenerAdapter {
    public final /* synthetic */ d2d a;

    public c2d(d2d d2dVar) {
        this.a = d2dVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        d2d d2dVar = this.a;
        d2dVar.e = d2dVar.c;
        d2dVar.f = d2dVar.d;
        SecureRandom secureRandom = Utilities.b;
        d2dVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        d2dVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = d2dVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
