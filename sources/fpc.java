// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fpc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fpc(Object obj, Object obj2, byte b) {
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
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(hm.L(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-hm.L(6.0f)) * floatValue);
                view2.setAlpha(f);
                break;
            case 1:
                zpc zpcVar = (zpc) obj2;
                mmc mmcVar = (mmc) obj;
                mmcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mmcVar.c();
                int i = mmcVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && zpcVar.S) {
                    zpcVar.R.pause();
                    AnimatorSet animatorSet = zpcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 2:
                ((crc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((n22) obj).invalidate();
                break;
            default:
                jrc jrcVar = (jrc) obj2;
                jrcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jrcVar.c - r0)) + jrcVar.e);
                jrcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jrcVar.d - r0)) + jrcVar.f);
                ((wpc) obj).invalidate();
                break;
        }
    }
}
