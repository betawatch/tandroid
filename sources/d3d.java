// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d3d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p3d b;

    public /* synthetic */ d3d(p3d p3dVar, byte b) {
        this.a = b;
        this.b = p3dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p3d p3dVar = this.b;
        switch (b) {
            case 0:
                p3dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = p3dVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (p3dVar.H) {
                        p3dVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        p3dVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        p3dVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        p3dVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    p3dVar.c = floatValue;
                    p3dVar.x(true);
                    f3d f3dVar = p3dVar.Q;
                    if (f3dVar != null) {
                        f3dVar.w.invalidate();
                        p3dVar.Q.w.m1();
                        p3dVar.Q.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                p3dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                p3dVar.R.onAnimationUpdate(valueAnimator);
                p3dVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p3dVar.Q.w.m1();
                p3dVar.Q.invalidate();
                break;
            default:
                p3dVar.getClass();
                p3dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
