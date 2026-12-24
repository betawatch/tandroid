// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qqb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xqb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ qqb(xqb xqbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = xqbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        xqb xqbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xqbVar.setScrollY((int) cn.V1(f2, 0.0f, floatValue));
                wqb wqbVar = xqbVar.e0;
                wqbVar.x = cn.V1(f, 0.0f, floatValue);
                wqbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xqbVar.setScrollY((int) cn.V1(f2, Math.min((xqbVar.getMeasuredHeight() - xqbVar.x0) - cn.M(64.0f), xqbVar.u0.getBottom() - xqbVar.getMeasuredHeight()), floatValue2));
                wqb wqbVar2 = xqbVar.e0;
                wqbVar2.x = cn.V1(f, 1.0f, floatValue2);
                wqbVar2.invalidate();
                break;
        }
    }
}
