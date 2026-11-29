// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class irc extends AnimatorListenerAdapter {
    public final /* synthetic */ jrc a;

    public irc(jrc jrcVar) {
        this.a = jrcVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        jrc jrcVar = this.a;
        jrcVar.e = jrcVar.c;
        jrcVar.f = jrcVar.d;
        SecureRandom secureRandom = Utilities.b;
        jrcVar.c = hm.L(12.0f) + secureRandom.nextInt(hm.L(16.0f));
        jrcVar.d = hm.L(12.0f) + secureRandom.nextInt(hm.L(16.0f));
        ValueAnimator valueAnimator = jrcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
