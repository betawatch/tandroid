// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class f2b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i2b b;

    public /* synthetic */ f2b(i2b i2bVar, byte b) {
        this.a = b;
        this.b = i2bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                i2bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i2bVar.d(i2bVar.b0);
                break;
            case 1:
                float x = f10.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                i2bVar.A0 = x;
                FrameLayout frameLayout = i2bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(i2bVar.A0);
                i2bVar.invalidate();
                break;
            default:
                i2bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i2bVar.d(i2bVar.b0);
                break;
        }
    }
}
