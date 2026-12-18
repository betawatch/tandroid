// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sob implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zob b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ sob(zob zobVar, float f, float f2, byte b) {
        this.a = b;
        this.b = zobVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        zob zobVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zobVar.setScrollY((int) cm.U1(f2, 0.0f, floatValue));
                yob yobVar = zobVar.e0;
                yobVar.x = cm.U1(f, 0.0f, floatValue);
                yobVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zobVar.setScrollY((int) cm.U1(f2, Math.min((zobVar.getMeasuredHeight() - zobVar.x0) - cm.M(64.0f), zobVar.u0.getBottom() - zobVar.getMeasuredHeight()), floatValue2));
                yob yobVar2 = zobVar.e0;
                yobVar2.x = cm.U1(f, 1.0f, floatValue2);
                yobVar2.invalidate();
                break;
        }
    }
}
