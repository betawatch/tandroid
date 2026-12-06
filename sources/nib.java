// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class nib implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;

    public /* synthetic */ nib(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.d1.m();
                break;
            default:
                kjbVar.n0();
                break;
        }
    }
}
