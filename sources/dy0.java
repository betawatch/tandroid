// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dy0(Object obj, int i, byte b) {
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
                ((ny0) obj).t0(i2, intValue, intValue);
                break;
            case 1:
                zu3 zu3Var = (zu3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zu3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                zu3Var.b0 = f;
                if (i2 > 0 && ((i = zu3Var.O) == 2 || i == 3)) {
                    zu3Var.d.setAlpha(f);
                }
                zu3Var.c();
                break;
            case 2:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                f79 f79Var = (f79) ((i32) obj).d;
                f79Var.b.put(i2, f2);
                f79Var.d = true;
                f79Var.a.invalidate();
                break;
            case 3:
                wna wnaVar = (wna) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wnaVar.n = floatValue2;
                wnaVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                wnaVar.p = true;
                wnaVar.invalidateSelf();
                break;
            default:
                nb2 nb2Var = (nb2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (nb2Var.getMessageObject() != null && nb2Var.getMessageObject().j1() == i2) {
                    nb2Var.setSelectedBackgroundProgress(floatValue3);
                    break;
                }
                break;
        }
    }
}
