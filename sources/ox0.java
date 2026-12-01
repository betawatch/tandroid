// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ox0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((yx0) obj).s0(i2, intValue, intValue);
                break;
            case 1:
                uv3 uv3Var = (uv3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uv3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                uv3Var.V = f;
                if (i2 > 0 && ((i = uv3Var.L) == 2 || i == 3)) {
                    uv3Var.d.setAlpha(f);
                }
                uv3Var.c();
                break;
            case 2:
                r rVar = (r) obj;
                if (i2 == rVar.v0) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (floatValue2 >= 0.5f) {
                        floatValue2 -= 1.0f;
                    }
                    rVar.y.setRotationY(floatValue2 * 180.0f);
                    break;
                }
                break;
            case 3:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                xa9 xa9Var = (xa9) ((m42) obj).d;
                xa9Var.b.put(i2, f2);
                xa9Var.d = true;
                xa9Var.a.invalidate();
                break;
            case 4:
                lua luaVar = (lua) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                luaVar.n = floatValue3;
                luaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                luaVar.p = true;
                luaVar.invalidateSelf();
                break;
            default:
                yc2 yc2Var = (yc2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (yc2Var.getMessageObject() != null && yc2Var.getMessageObject().e1() == i2) {
                    yc2Var.setSelectedBackgroundProgress(floatValue4);
                    break;
                }
                break;
        }
    }
}
