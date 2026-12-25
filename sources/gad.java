// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gad extends AnimatorListenerAdapter {
    public final /* synthetic */ had a;

    public gad(had hadVar) {
        this.a = hadVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        had hadVar = this.a;
        hadVar.e = hadVar.c;
        hadVar.f = hadVar.d;
        SecureRandom secureRandom = Utilities.b;
        hadVar.c = cn.M(12.0f) + secureRandom.nextInt(cn.M(16.0f));
        hadVar.d = cn.M(12.0f) + secureRandom.nextInt(cn.M(16.0f));
        ValueAnimator valueAnimator = hadVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
