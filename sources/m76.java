// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m76 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p76 b;
    public final /* synthetic */ o76 c;

    public /* synthetic */ m76(p76 p76Var, o76 o76Var, byte b) {
        this.a = b;
        this.b = p76Var;
        this.c = o76Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o76 o76Var = this.c;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                o76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p76Var.invalidate();
                break;
            default:
                p76Var.getClass();
                o76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p76Var.invalidate();
                break;
        }
    }
}
