// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class af0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ af0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((kc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                es0 es0Var = (es0) obj;
                es0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es0Var.f.invalidate();
                break;
            case 2:
                bw1 bw1Var = (bw1) obj;
                bw1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.m1.invalidate();
                break;
            case 3:
                an2 an2Var = (an2) obj;
                an2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                an2Var.p.invalidate();
                break;
            case 4:
                rl3 rl3Var = (rl3) obj;
                rl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = rl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                wr3 wr3Var = (wr3) obj;
                wr3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wr3Var.I = true;
                wr3Var.invalidate();
                break;
            case 6:
                y2a y2aVar = ((px5) obj).e.j1;
                int i = y2aVar.D1;
                if (i != -1 && (view = y2aVar.E1) != null) {
                    y2aVar.r1(i, view);
                    y2aVar.invalidate();
                    break;
                }
                break;
            case 7:
                ((py5) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                break;
            case 9:
                nh7 nh7Var = (nh7) obj;
                nh7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    nh7Var.c[i2].setTranslationX(pl.W1(nh7Var.e, 0, -pl.M(62.0f)));
                    nh7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    nh7Var.c[i2].setAlpha(pl.T1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, nh7Var.e));
                    nh7Var.d[i2].setTranslationX(pl.W1(nh7Var.e, 0, -pl.M(62.0f)));
                    nh7Var.d[i2].setVisibility(0);
                    TextView textView = nh7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(pl.T1(f2, f, nh7Var.e));
                    i2++;
                }
                break;
            case 10:
                dr8 dr8Var = (dr8) obj;
                dr8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dr8Var.e();
                break;
            case 11:
                ((ar8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                z9a z9aVar = (z9a) obj;
                z9aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z9aVar.invalidate();
                break;
            case 13:
                fqa fqaVar = (fqa) obj;
                fqaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fqaVar.invalidate();
                break;
            case 14:
                kxa kxaVar = (kxa) obj;
                kxaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kxaVar.I = true;
                kxaVar.invalidate();
                break;
            case 15:
                ((cyb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                mqc mqcVar = (mqc) obj;
                View[] viewArr = mqcVar.e;
                if (mqcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    mqcVar.c = abs;
                    bqc bqcVar = mqcVar.N;
                    if (bqcVar != null) {
                        bqcVar.f(abs, mqcVar.d, mqcVar.b);
                    }
                }
                mqcVar.w(false);
                break;
            default:
                mrc mrcVar = (mrc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mrcVar.K = floatValue;
                lrc lrcVar = mrcVar.j0;
                if (lrcVar != null) {
                    ((orc) lrcVar).b.e0.d(mrcVar.Q, floatValue);
                }
                mrcVar.invalidate();
                break;
        }
    }
}
