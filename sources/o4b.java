// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class o4b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r4b b;

    public /* synthetic */ o4b(r4b r4bVar, byte b) {
        this.a = b;
        this.b = r4bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
            case 0:
                r4bVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r4bVar.d(r4bVar.f0);
                break;
            case 1:
                float y = h50.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                r4bVar.E0 = y;
                FrameLayout frameLayout = r4bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(r4bVar.E0);
                r4bVar.invalidate();
                break;
            default:
                r4bVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r4bVar.d(r4bVar.f0);
                break;
        }
    }
}
