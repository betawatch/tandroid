// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class h9b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k9b b;

    public /* synthetic */ h9b(k9b k9bVar, byte b) {
        this.a = b;
        this.b = k9bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k9b k9bVar = this.b;
        switch (b) {
            case 0:
                v9b v9bVar = k9bVar.m0;
                v9bVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9bVar.V();
                break;
            default:
                v9b v9bVar2 = k9bVar.m0;
                v9bVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9bVar2.V();
                break;
        }
    }
}
