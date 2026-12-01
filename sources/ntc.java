// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ntc extends AnimatorListenerAdapter {
    public final /* synthetic */ otc a;

    public ntc(otc otcVar) {
        this.a = otcVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        otc otcVar = this.a;
        otcVar.e = otcVar.c;
        otcVar.f = otcVar.d;
        SecureRandom secureRandom = Utilities.b;
        otcVar.c = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        otcVar.d = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        ValueAnimator valueAnimator = otcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
