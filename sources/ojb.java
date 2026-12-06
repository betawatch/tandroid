// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ojb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjb b;

    public /* synthetic */ ojb(rjb rjbVar, byte b) {
        this.a = b;
        this.b = rjbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rjb rjbVar = this.b;
        switch (b) {
            case 0:
                dkb dkbVar = rjbVar.i0;
                dkbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkbVar.V();
                break;
            default:
                dkb dkbVar2 = rjbVar.i0;
                dkbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkbVar2.V();
                break;
        }
    }
}
