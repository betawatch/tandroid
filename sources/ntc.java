// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
