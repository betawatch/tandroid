// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kob implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kob(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                lob lobVar = (lob) obj2;
                gf5[] gf5VarArr = (gf5[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < gf5VarArr.length; i++) {
                    lobVar.c[i] = (lobVar.d[i] * floatValue) + ((1.0f - floatValue) * lobVar.e[i]);
                }
                lobVar.invalidate();
                break;
            case 1:
                mzb mzbVar = (mzb) obj2;
                mzbVar.getClass();
                ((lzb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mzbVar.i();
                break;
            case 2:
                ((View) ((a9f) ((qs8) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(an.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-an.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                mte mteVar = (mte) obj2;
                upe upeVar = (upe) obj;
                upeVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                upeVar.c();
                int i2 = upeVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && mteVar.V) {
                    mteVar.U.pause();
                    AnimatorSet animatorSet = mteVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((rue) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((xg7) obj).invalidate();
                break;
            default:
                yue yueVar = (yue) obj2;
                yueVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (yueVar.c - r0)) + yueVar.e);
                yueVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (yueVar.d - r0)) + yueVar.f);
                ((jte) obj).invalidate();
                break;
        }
    }
}
