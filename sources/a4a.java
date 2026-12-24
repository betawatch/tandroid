// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a4a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d4a b;

    public /* synthetic */ a4a(d4a d4aVar, byte b) {
        this.a = b;
        this.b = d4aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d4a d4aVar = this.b;
        switch (b) {
            case 0:
                d4aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d4aVar.g();
                break;
            default:
                d4aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d4aVar.g();
                break;
        }
    }
}
