// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jte extends AnimatorListenerAdapter {
    public final /* synthetic */ kte a;

    public jte(kte kteVar) {
        this.a = kteVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        kte kteVar = this.a;
        kteVar.e = kteVar.c;
        kteVar.f = kteVar.d;
        SecureRandom secureRandom = Utilities.b;
        kteVar.c = an.M(12.0f) + secureRandom.nextInt(an.M(16.0f));
        kteVar.d = an.M(12.0f) + secureRandom.nextInt(an.M(16.0f));
        ValueAnimator valueAnimator = kteVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
