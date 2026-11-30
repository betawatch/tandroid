// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lya implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oya b;

    public /* synthetic */ lya(oya oyaVar, byte b) {
        this.a = b;
        this.b = oyaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oya oyaVar = this.b;
        switch (b) {
            case 0:
                oyaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oyaVar.d(oyaVar.b0);
                break;
            case 1:
                float x = b00.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                oyaVar.A0 = x;
                FrameLayout frameLayout = oyaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(oyaVar.A0);
                oyaVar.invalidate();
                break;
            default:
                oyaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oyaVar.d(oyaVar.b0);
                break;
        }
    }
}
