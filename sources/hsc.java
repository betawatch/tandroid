// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hsc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jsc b;

    public /* synthetic */ hsc(jsc jscVar, byte b) {
        this.a = b;
        this.b = jscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        jsc jscVar = this.b;
        switch (b) {
            case 0:
                jscVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jscVar.k.invalidate();
                if (jscVar.n > 1.0f && jscVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(hl.M(12.0f), 0);
                    jscVar.r = ofInt;
                    ofInt.addUpdateListener(new hsc(jscVar, b2));
                    jscVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    jscVar.r.start();
                    break;
                }
                break;
            case 1:
                jscVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jscVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (jscVar.i <= jscVar.o / 2) {
                    intValue = -intValue;
                }
                jscVar.p = intValue;
                jscVar.k.invalidate();
                break;
        }
    }
}
