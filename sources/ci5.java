// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi5 b;

    public /* synthetic */ ci5(fi5 fi5Var, byte b) {
        this.a = b;
        this.b = fi5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fi5 fi5Var = this.b;
        switch (b) {
            case 0:
                fi5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi5Var.invalidate();
                break;
            default:
                fi5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi5Var.c = floatValue;
                mg5 mg5Var = fi5Var.n0;
                mg5Var.t3.setAlpha(1.0f - floatValue);
                a01 a01Var = mg5Var.G1;
                a01Var.setAlpha((1.0f - mg5Var.S3.c) * (a01Var.getTag() != null ? 1.0f : 0.0f));
                mg5Var.u1(mg5Var.r2);
                fi5Var.j();
                break;
        }
    }
}
