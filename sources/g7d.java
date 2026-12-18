// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g7d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7d b;

    public /* synthetic */ g7d(h7d h7dVar, byte b) {
        this.a = b;
        this.b = h7dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h7d h7dVar = this.b;
        switch (b) {
            case 0:
                h7dVar.getClass();
                h7dVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7dVar.a(h7dVar.V, h7dVar.W);
                break;
            default:
                h7dVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7dVar.invalidate();
                break;
        }
    }
}
