// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class iuc extends AnimatorListenerAdapter {
    public final /* synthetic */ juc a;

    public iuc(juc jucVar) {
        this.a = jucVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        juc jucVar = this.a;
        jucVar.e = jucVar.c;
        jucVar.f = jucVar.d;
        SecureRandom secureRandom = Utilities.b;
        jucVar.c = ol.M(12.0f) + secureRandom.nextInt(ol.M(16.0f));
        jucVar.d = ol.M(12.0f) + secureRandom.nextInt(ol.M(16.0f));
        ValueAnimator valueAnimator = jucVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
