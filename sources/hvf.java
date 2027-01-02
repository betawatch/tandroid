// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hvf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ivf b;

    public /* synthetic */ hvf(ivf ivfVar, byte b) {
        this.a = b;
        this.b = ivfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ivf ivfVar = this.b;
        switch (b) {
            case 0:
                ivfVar.getClass();
                ivfVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ivfVar.a(ivfVar.V, ivfVar.W);
                break;
            default:
                ivfVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ivfVar.invalidate();
                break;
        }
    }
}
