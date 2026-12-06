// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class seb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zeb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ seb(zeb zebVar, float f, float f2, byte b) {
        this.a = b;
        this.b = zebVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        zeb zebVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zebVar.setScrollY((int) ul.T1(f2, 0.0f, floatValue));
                yeb yebVar = zebVar.b0;
                yebVar.x = ul.T1(f, 0.0f, floatValue);
                yebVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zebVar.setScrollY((int) ul.T1(f2, Math.min((zebVar.getMeasuredHeight() - zebVar.u0) - ul.M(64.0f), zebVar.r0.getBottom() - zebVar.getMeasuredHeight()), floatValue2));
                yeb yebVar2 = zebVar.b0;
                yebVar2.x = ul.T1(f, 1.0f, floatValue2);
                yebVar2.invalidate();
                break;
        }
    }
}
