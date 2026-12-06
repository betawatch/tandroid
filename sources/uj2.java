// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uj2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yj2 yj2Var = (yj2) obj2;
                wj2 wj2Var = (wj2) obj;
                yj2.b(floatValue, wj2Var);
                yj2Var.a(floatValue, wj2Var, false);
                yj2Var.invalidateSelf();
                break;
            case 1:
                lbb lbbVar = (lbb) obj2;
                lbbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lbbVar.invalidate();
                ((z1a) obj).invalidate();
                break;
            default:
                ((tqc) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
