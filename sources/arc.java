// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class arc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mrc b;

    public /* synthetic */ arc(mrc mrcVar, byte b) {
        this.a = b;
        this.b = mrcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mrc mrcVar = this.b;
        switch (b) {
            case 0:
                mrcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = mrcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (mrcVar.E) {
                        mrcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        mrcVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        mrcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        mrcVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    mrcVar.c = floatValue;
                    mrcVar.w(true);
                    crc crcVar = mrcVar.N;
                    if (crcVar != null) {
                        crcVar.w.invalidate();
                        mrcVar.N.w.m1();
                        mrcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                mrcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                mrcVar.O.onAnimationUpdate(valueAnimator);
                mrcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mrcVar.N.w.m1();
                mrcVar.N.invalidate();
                break;
            default:
                mrcVar.getClass();
                mrcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
