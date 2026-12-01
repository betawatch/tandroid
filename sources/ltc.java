// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ltc extends AnimatorListenerAdapter {
    public final /* synthetic */ mtc a;

    public ltc(mtc mtcVar) {
        this.a = mtcVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        mtc mtcVar = this.a;
        mtcVar.e = mtcVar.c;
        mtcVar.f = mtcVar.d;
        SecureRandom secureRandom = Utilities.b;
        mtcVar.c = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        mtcVar.d = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        ValueAnimator valueAnimator = mtcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
