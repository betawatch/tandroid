// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class el5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gl5 b;

    public /* synthetic */ el5(gl5 gl5Var, byte b) {
        this.a = b;
        this.b = gl5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        gl5 gl5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gl5Var.x = floatValue;
                gl5Var.e.setTranslationY(floatValue * bm.M(48.0f));
                gl5Var.e.setPadding(0, 0, 0, (int) (gl5Var.x * bm.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gl5Var.F = floatValue2;
                gl5Var.n.setScaleX(bm.U1(0.95f, 1.0f, floatValue2));
                gl5Var.n.setScaleY(bm.U1(0.95f, 1.0f, gl5Var.F));
                ss1 ss1Var = gl5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, gl5Var.F));
                    gl5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, gl5Var.F));
                }
                gl5Var.h.setAlpha(gl5Var.F);
                break;
        }
    }
}
