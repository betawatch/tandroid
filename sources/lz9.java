// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ lz9(d1a d1aVar, boolean z, byte b) {
        this.a = b;
        this.b = d1aVar;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                c0a c0aVar = d1aVar.l0;
                tz9 tz9Var = d1aVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                c0aVar.setAlpha(f);
                c0aVar.setTranslationY(pm.M(8.0f) * floatValue);
                tz9Var.setAlpha(floatValue);
                tz9Var.setTranslationY(pm.M(8.0f) * f);
                d1aVar.n0.setAlpha(tz9Var.getAlpha() * floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                d1aVar.n0.setAlpha(d1aVar.m0.getAlpha() * floatValue2);
                break;
        }
    }
}
