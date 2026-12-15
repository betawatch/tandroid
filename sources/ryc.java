// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ryc extends AnimatorListenerAdapter {
    public final /* synthetic */ syc a;

    public ryc(syc sycVar) {
        this.a = sycVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        syc sycVar = this.a;
        sycVar.e = sycVar.c;
        sycVar.f = sycVar.d;
        SecureRandom secureRandom = Utilities.b;
        sycVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        sycVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = sycVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
