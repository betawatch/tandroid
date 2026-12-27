// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s3e implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3e b;

    public /* synthetic */ s3e(u3e u3eVar, byte b) {
        this.a = b;
        this.b = u3eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u3e u3eVar = this.b;
        switch (b) {
            case 0:
                dd ddVar = u3eVar.f;
                ddVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.invalidate();
                break;
            default:
                u3eVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u3eVar.h();
                break;
        }
    }
}
