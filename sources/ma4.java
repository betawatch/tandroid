// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ma4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ma4(Object obj, int i, Object obj2, byte b) {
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
                ta4 ta4Var = (ta4) obj2;
                ta4Var.K = i;
                ta4Var.L = 0.0f;
                ((mw3) obj).run();
                for (int i2 = 0; i2 < ta4Var.getChildCount(); i2++) {
                    ta4Var.getChildAt(i2).setAlpha(0.0f);
                    ta4Var.getChildAt(i2).setTranslationY(pm.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ta4Var.N = ofFloat;
                ofFloat.addUpdateListener(new v94(this, (byte) 3));
                ofFloat.addListener(new ve2((Object) this, (byte) 28));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(q33.h);
                ofFloat.start();
                break;
            default:
                yq yqVar = (yq) obj2;
                ((a89) yqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                yqVar.c = null;
                break;
        }
    }
}
