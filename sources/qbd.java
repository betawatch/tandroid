// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qbd extends AnimatorListenerAdapter {
    public final /* synthetic */ rbd a;

    public qbd(rbd rbdVar) {
        this.a = rbdVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        rbd rbdVar = this.a;
        rbdVar.e = rbdVar.c;
        rbdVar.f = rbdVar.d;
        SecureRandom secureRandom = Utilities.b;
        rbdVar.c = cn.M(12.0f) + secureRandom.nextInt(cn.M(16.0f));
        rbdVar.d = cn.M(12.0f) + secureRandom.nextInt(cn.M(16.0f));
        ValueAnimator valueAnimator = rbdVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
