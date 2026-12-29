// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bg0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((od0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                yv1 yv1Var = (yv1) obj;
                yv1Var.Ua = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.q1.invalidate();
                break;
            case 2:
                en2 en2Var = (en2) obj;
                en2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en2Var.p.invalidate();
                break;
            case 3:
                an3 an3Var = (an3) obj;
                an3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = an3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 4:
                jt3 jt3Var = (jt3) obj;
                jt3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jt3Var.L = true;
                jt3Var.invalidate();
                break;
            case 5:
                ((k06) obj).e.m1.G1();
                break;
            case 6:
                ((j16) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 8:
                pk7 pk7Var = (pk7) obj;
                pk7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pk7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    pk7Var.c[i].setTranslationX(nm.Y1(pk7Var.e, 0, -nm.M(62.0f)));
                    pk7Var.c[i].setVisibility(0);
                    float f = 0.0f;
                    pk7Var.c[i].setAlpha(nm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, pk7Var.e));
                    pk7Var.d[i].setTranslationX(nm.Y1(pk7Var.e, 0, -nm.M(62.0f)));
                    pk7Var.d[i].setVisibility(0);
                    TextView textView = pk7Var.d[i];
                    float f2 = i == 0 ? 1.0f : 0.0f;
                    if (i == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(nm.V1(f2, f, pk7Var.e));
                    i++;
                }
                break;
            case 9:
                uu8 uu8Var = (uu8) obj;
                uu8Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uu8Var.e();
                break;
            case 10:
                ((qu8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                eda edaVar = (eda) obj;
                edaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                edaVar.invalidate();
                break;
            case 12:
                qsa qsaVar = (qsa) obj;
                qsaVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qsaVar.invalidate();
                break;
            case 13:
                c0b c0bVar = (c0b) obj;
                c0bVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c0bVar.L = true;
                c0bVar.invalidate();
                break;
            case 14:
                ((ooe) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                qjf qjfVar = (qjf) obj;
                View[] viewArr = qjfVar.e;
                if (qjfVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    qjfVar.c = abs;
                    gjf gjfVar = qjfVar.Q;
                    if (gjfVar != null) {
                        gjfVar.g(abs, qjfVar.d, qjfVar.b);
                    }
                }
                qjfVar.x(false);
                break;
            default:
                skf skfVar = (skf) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                skfVar.N = floatValue;
                rkf rkfVar = skfVar.m0;
                if (rkfVar != null) {
                    ((ukf) rkfVar).b.h0.d(skfVar.T, floatValue);
                }
                skfVar.invalidate();
                break;
        }
    }
}
