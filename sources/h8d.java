// default package

import android.animation.ValueAnimator;
import android.view.WindowManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h8d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k8d b;

    public /* synthetic */ h8d(k8d k8dVar, byte b) {
        this.a = b;
        this.b = k8dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k8d k8dVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = k8dVar.d;
                layoutParams.x = (int) floatValue;
                cn.R3(k8dVar.c, k8dVar.a, layoutParams);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = k8dVar.d;
                layoutParams2.y = (int) floatValue2;
                cn.R3(k8dVar.c, k8dVar.a, layoutParams2);
                break;
        }
    }
}
