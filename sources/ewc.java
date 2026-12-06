// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ewc extends AnimatorListenerAdapter {
    public final /* synthetic */ fwc a;

    public ewc(fwc fwcVar) {
        this.a = fwcVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        fwc fwcVar = this.a;
        fwcVar.e = fwcVar.c;
        fwcVar.f = fwcVar.d;
        SecureRandom secureRandom = Utilities.b;
        fwcVar.c = ul.M(12.0f) + secureRandom.nextInt(ul.M(16.0f));
        fwcVar.d = ul.M(12.0f) + secureRandom.nextInt(ul.M(16.0f));
        ValueAnimator valueAnimator = fwcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
