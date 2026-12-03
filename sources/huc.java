// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class huc extends AnimatorListenerAdapter {
    public final /* synthetic */ iuc a;

    public huc(iuc iucVar) {
        this.a = iucVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        iuc iucVar = this.a;
        iucVar.e = iucVar.c;
        iucVar.f = iucVar.d;
        SecureRandom secureRandom = Utilities.b;
        iucVar.c = ol.M(12.0f) + secureRandom.nextInt(ol.M(16.0f));
        iucVar.d = ol.M(12.0f) + secureRandom.nextInt(ol.M(16.0f));
        ValueAnimator valueAnimator = iucVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
