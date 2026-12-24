// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fi4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fi4(Object obj, int i, Object obj2, byte b) {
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
                mi4 mi4Var = (mi4) obj2;
                mi4Var.K = i;
                mi4Var.L = 0.0f;
                ((j24) obj).run();
                for (int i2 = 0; i2 < mi4Var.getChildCount(); i2++) {
                    mi4Var.getChildAt(i2).setAlpha(0.0f);
                    mi4Var.getChildAt(i2).setTranslationY(cn.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                mi4Var.N = ofFloat;
                ofFloat.addUpdateListener(new nh4((Object) this, (byte) 3));
                ofFloat.addListener(new zi2((Object) this, (byte) 27));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(m93.h);
                ofFloat.start();
                break;
            default:
                lr lrVar = (lr) obj2;
                ((uo9) lrVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                lrVar.c = null;
                break;
        }
    }
}
