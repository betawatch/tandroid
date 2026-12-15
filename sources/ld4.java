// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ld4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ld4(Object obj, int i, Object obj2, byte b) {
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
                sd4 sd4Var = (sd4) obj2;
                sd4Var.H = i;
                sd4Var.I = 0.0f;
                ((ty3) obj).run();
                for (int i2 = 0; i2 < sd4Var.getChildCount(); i2++) {
                    sd4Var.getChildAt(i2).setAlpha(0.0f);
                    sd4Var.getChildAt(i2).setTranslationY(bm.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                sd4Var.K = ofFloat;
                ofFloat.addUpdateListener(new kd4((Object) this, (byte) 1));
                ofFloat.addListener(new zi2(this, (byte) 24));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
                break;
            default:
                kq kqVar = (kq) obj2;
                ((ag9) kqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                kqVar.c = null;
                break;
        }
    }
}
