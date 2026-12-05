// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qc4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qc4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        int i = this.b;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                xc4 xc4Var = (xc4) obj2;
                xc4Var.H = i;
                xc4Var.I = 0.0f;
                ((zx3) obj).run();
                for (int i2 = 0; i2 < xc4Var.getChildCount(); i2++) {
                    xc4Var.getChildAt(i2).setAlpha(0.0f);
                    xc4Var.getChildAt(i2).setTranslationY(pl.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                xc4Var.K = ofFloat;
                ofFloat.addUpdateListener(new zb4((Object) this, (byte) 2));
                ofFloat.addListener(new ei2(this, (byte) 24));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
                break;
            default:
                xp xpVar = (xp) obj2;
                ((td9) xpVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                xpVar.c = null;
                break;
        }
    }
}
