// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pwc extends AnimatorListenerAdapter {
    public final /* synthetic */ qwc a;

    public pwc(qwc qwcVar) {
        this.a = qwcVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        qwc qwcVar = this.a;
        qwcVar.e = qwcVar.c;
        qwcVar.f = qwcVar.d;
        SecureRandom secureRandom = Utilities.b;
        qwcVar.c = am.M(12.0f) + secureRandom.nextInt(am.M(16.0f));
        qwcVar.d = am.M(12.0f) + secureRandom.nextInt(am.M(16.0f));
        ValueAnimator valueAnimator = qwcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
