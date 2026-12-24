// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t9d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u9d b;

    public /* synthetic */ t9d(u9d u9dVar, byte b) {
        this.a = b;
        this.b = u9dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u9d u9dVar = this.b;
        switch (b) {
            case 0:
                u9dVar.getClass();
                u9dVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9dVar.a(u9dVar.V, u9dVar.W);
                break;
            default:
                u9dVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9dVar.invalidate();
                break;
        }
    }
}
