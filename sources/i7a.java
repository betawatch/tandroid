// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i7a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7a b;

    public /* synthetic */ i7a(z7a z7aVar, byte b) {
        this.a = b;
        this.b = z7aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z7a z7aVar = this.b;
        switch (b) {
            case 0:
                z7aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                z7aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                z7aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z7aVar.f.requestLayout();
                break;
            default:
                z7aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o3b o3bVar = z7aVar.I;
                if (o3bVar.getTitleTextView() != null) {
                    o3bVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
