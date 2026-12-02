// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf1 b;

    public /* synthetic */ rf1(sf1 sf1Var, byte b) {
        this.a = b;
        this.b = sf1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sf1 sf1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sf1Var.n = floatValue;
                sf1Var.f.setTranslationX(floatValue * ol.M(16.0f));
                sf1Var.d.setAlpha(sf1Var.n);
                break;
            default:
                sf1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = xtb.z6;
                stb stbVar = sf1Var.b;
                int f = lo2.f(sf1Var.F, xtb.v0(i, stbVar), xtb.v0(xtb.n6, stbVar));
                sf1Var.e.b(f);
                sf1Var.f.setTextColor(f);
                break;
        }
    }
}
