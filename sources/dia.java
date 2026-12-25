// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dia implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gia b;

    public /* synthetic */ dia(gia giaVar, byte b) {
        this.a = b;
        this.b = giaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gia giaVar = this.b;
        switch (b) {
            case 0:
                giaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                giaVar.a0.l0.invalidate();
                break;
            case 1:
                giaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                giaVar.a0.l0.invalidate();
                break;
            default:
                giaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                giaVar.a0.l0.invalidate();
                break;
        }
    }
}
