// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class isc extends AnimatorListenerAdapter {
    public final /* synthetic */ jsc a;

    public isc(jsc jscVar) {
        this.a = jscVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        jsc jscVar = this.a;
        jscVar.e = jscVar.c;
        jscVar.f = jscVar.d;
        SecureRandom secureRandom = Utilities.b;
        jscVar.c = hl.M(12.0f) + secureRandom.nextInt(hl.M(16.0f));
        jscVar.d = hl.M(12.0f) + secureRandom.nextInt(hl.M(16.0f));
        ValueAnimator valueAnimator = jscVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
