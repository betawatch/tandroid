// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tyc extends AnimatorListenerAdapter {
    public final /* synthetic */ uyc a;

    public tyc(uyc uycVar) {
        this.a = uycVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        uyc uycVar = this.a;
        uycVar.e = uycVar.c;
        uycVar.f = uycVar.d;
        SecureRandom secureRandom = Utilities.b;
        uycVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        uycVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = uycVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
