// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff1 b;

    public /* synthetic */ ef1(ff1 ff1Var, byte b) {
        this.a = b;
        this.b = ff1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ff1 ff1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ff1Var.n = floatValue;
                ff1Var.f.setTranslationX(floatValue * gl.M(16.0f));
                ff1Var.d.setAlpha(ff1Var.n);
                break;
            default:
                ff1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = etb.z6;
                atb atbVar = ff1Var.b;
                int f = yn2.f(ff1Var.F, etb.v0(i, atbVar), etb.v0(etb.n6, atbVar));
                ff1Var.e.b(f);
                ff1Var.f.setTextColor(f);
                break;
        }
    }
}
