// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qa b;
    public final /* synthetic */ m73 c;

    public /* synthetic */ pa(qa qaVar, m73 m73Var, byte b) {
        this.a = b;
        this.b = qaVar;
        this.c = m73Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m73 m73Var = this.c;
        qa qaVar = this.b;
        switch (b) {
            case 0:
                qaVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                m73Var.invalidate();
                break;
            default:
                qaVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                m73Var.invalidate();
                break;
        }
    }
}
