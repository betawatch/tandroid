// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kpb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rpb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ kpb(rpb rpbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = rpbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        rpb rpbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rpbVar.setScrollY((int) an.V1(f2, 0.0f, floatValue));
                qpb qpbVar = rpbVar.e0;
                qpbVar.x = an.V1(f, 0.0f, floatValue);
                qpbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rpbVar.setScrollY((int) an.V1(f2, Math.min((rpbVar.getMeasuredHeight() - rpbVar.x0) - an.M(64.0f), rpbVar.u0.getBottom() - rpbVar.getMeasuredHeight()), floatValue2));
                qpb qpbVar2 = rpbVar.e0;
                qpbVar2.x = an.V1(f, 1.0f, floatValue2);
                qpbVar2.invalidate();
                break;
        }
    }
}
