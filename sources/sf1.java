// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tf1 b;

    public /* synthetic */ sf1(tf1 tf1Var, byte b) {
        this.a = b;
        this.b = tf1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tf1 tf1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tf1Var.n = floatValue;
                tf1Var.f.setTranslationX(floatValue * pl.M(16.0f));
                tf1Var.d.setAlpha(tf1Var.n);
                break;
            default:
                tf1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = wtb.z6;
                stb stbVar = tf1Var.b;
                int f = mo2.f(tf1Var.F, wtb.v0(i, stbVar), wtb.v0(wtb.n6, stbVar));
                tf1Var.e.b(f);
                tf1Var.f.setTextColor(f);
                break;
        }
    }
}
