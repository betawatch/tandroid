// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
