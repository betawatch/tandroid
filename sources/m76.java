// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
