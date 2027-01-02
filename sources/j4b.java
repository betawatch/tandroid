// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class j4b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ j4b(p4b p4bVar, float f, float f2, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p4bVar.setScrollY((int) pm.V1(f2, 0.0f, floatValue));
                o4b o4bVar = p4bVar.e0;
                o4bVar.x = pm.V1(f, 0.0f, floatValue);
                o4bVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p4bVar.setScrollY((int) pm.V1(f2, Math.min((p4bVar.getMeasuredHeight() - p4bVar.x0) - pm.M(64.0f), p4bVar.u0.getBottom() - p4bVar.getMeasuredHeight()), floatValue2));
                o4b o4bVar2 = p4bVar.e0;
                o4bVar2.x = pm.V1(f, 1.0f, floatValue2);
                o4bVar2.invalidate();
                break;
        }
    }
}
