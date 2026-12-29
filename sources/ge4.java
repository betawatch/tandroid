// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ge4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ge4(Object obj, int i, Object obj2, byte b) {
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
                ne4 ne4Var = (ne4) obj2;
                ne4Var.K = i;
                ne4Var.L = 0.0f;
                ((xy3) obj).run();
                for (int i2 = 0; i2 < ne4Var.getChildCount(); i2++) {
                    ne4Var.getChildAt(i2).setAlpha(0.0f);
                    ne4Var.getChildAt(i2).setTranslationY(nm.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ne4Var.N = ofFloat;
                ofFloat.addUpdateListener(new od4((Object) this, (byte) 3));
                ofFloat.addListener(new dh2((Object) this, (byte) 28));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(i63.h);
                ofFloat.start();
                break;
            default:
                wq wqVar = (wq) obj2;
                ((ch9) wqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                wqVar.c = null;
                break;
        }
    }
}
