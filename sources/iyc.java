// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class iyc extends AnimatorListenerAdapter {
    public final /* synthetic */ jyc a;

    public iyc(jyc jycVar) {
        this.a = jycVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        jyc jycVar = this.a;
        jycVar.e = jycVar.c;
        jycVar.f = jycVar.d;
        SecureRandom secureRandom = Utilities.b;
        jycVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        jycVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = jycVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
