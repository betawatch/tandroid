// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jqb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qqb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ jqb(qqb qqbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = qqbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        qqb qqbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qqbVar.setScrollY((int) an.V1(f2, 0.0f, floatValue));
                pqb pqbVar = qqbVar.e0;
                pqbVar.x = an.V1(f, 0.0f, floatValue);
                pqbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qqbVar.setScrollY((int) an.V1(f2, Math.min((qqbVar.getMeasuredHeight() - qqbVar.x0) - an.M(64.0f), qqbVar.u0.getBottom() - qqbVar.getMeasuredHeight()), floatValue2));
                pqb pqbVar2 = qqbVar.e0;
                pqbVar2.x = an.V1(f, 1.0f, floatValue2);
                pqbVar2.invalidate();
                break;
        }
    }
}
