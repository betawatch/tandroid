// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
