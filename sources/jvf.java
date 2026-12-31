// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jvf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kvf b;

    public /* synthetic */ jvf(kvf kvfVar, byte b) {
        this.a = b;
        this.b = kvfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kvf kvfVar = this.b;
        switch (b) {
            case 0:
                kvfVar.getClass();
                kvfVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kvfVar.a(kvfVar.V, kvfVar.W);
                break;
            default:
                kvfVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kvfVar.invalidate();
                break;
        }
    }
}
