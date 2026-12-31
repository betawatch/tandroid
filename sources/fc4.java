// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fc4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fc4(Object obj, int i, Object obj2, byte b) {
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
                mc4 mc4Var = (mc4) obj2;
                mc4Var.K = i;
                mc4Var.L = 0.0f;
                ((xx3) obj).run();
                for (int i2 = 0; i2 < mc4Var.getChildCount(); i2++) {
                    mc4Var.getChildAt(i2).setAlpha(0.0f);
                    mc4Var.getChildAt(i2).setTranslationY(pm.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                mc4Var.N = ofFloat;
                ofFloat.addUpdateListener(new nb4((Object) this, (byte) 3));
                ofFloat.addListener(new qf2((Object) this, (byte) 28));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(t43.h);
                ofFloat.start();
                break;
            default:
                yq yqVar = (yq) obj2;
                ((rb9) yqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                yqVar.c = null;
                break;
        }
    }
}
