// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class gdb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jdb b;

    public /* synthetic */ gdb(jdb jdbVar, byte b) {
        this.a = b;
        this.b = jdbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                jdbVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jdbVar.d(jdbVar.f0);
                break;
            case 1:
                float y = y50.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                jdbVar.E0 = y;
                FrameLayout frameLayout = jdbVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(jdbVar.E0);
                jdbVar.invalidate();
                break;
            default:
                jdbVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jdbVar.d(jdbVar.f0);
                break;
        }
    }
}
