// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uf0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uf0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((id0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                ku1 ku1Var = (ku1) obj;
                ku1Var.Ua = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ku1Var.q1.invalidate();
                break;
            case 2:
                uk2 uk2Var = (uk2) obj;
                uk2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uk2Var.p.invalidate();
                break;
            case 3:
                dk3 dk3Var = (dk3) obj;
                dk3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = dk3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 4:
                jq3 jq3Var = (jq3) obj;
                jq3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jq3Var.L = true;
                jq3Var.invalidate();
                break;
            case 5:
                ((wu5) obj).e.m1.G1();
                break;
            case 6:
                ((wv5) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 8:
                ud7 ud7Var = (ud7) obj;
                ud7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ud7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    ud7Var.c[i].setTranslationX(pm.Y1(ud7Var.e, 0, -pm.M(62.0f)));
                    ud7Var.c[i].setVisibility(0);
                    float f = 0.0f;
                    ud7Var.c[i].setAlpha(pm.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, ud7Var.e));
                    ud7Var.d[i].setTranslationX(pm.Y1(ud7Var.e, 0, -pm.M(62.0f)));
                    ud7Var.d[i].setVisibility(0);
                    TextView textView = ud7Var.d[i];
                    float f2 = i == 0 ? 1.0f : 0.0f;
                    if (i == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(pm.V1(f2, f, ud7Var.e));
                    i++;
                }
                break;
            case 9:
                xm8 xm8Var = (xm8) obj;
                xm8Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xm8Var.e();
                break;
            case 10:
                ((tm8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                s2a s2aVar = (s2a) obj;
                s2aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s2aVar.invalidate();
                break;
            case 12:
                bha bhaVar = (bha) obj;
                bhaVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bhaVar.invalidate();
                break;
            case 13:
                ooa ooaVar = (ooa) obj;
                ooaVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ooaVar.L = true;
                ooaVar.invalidate();
                break;
            case 14:
                ((oxe) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                srf srfVar = (srf) obj;
                View[] viewArr = srfVar.e;
                if (srfVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    srfVar.c = abs;
                    irf irfVar = srfVar.Q;
                    if (irfVar != null) {
                        irfVar.g(abs, srfVar.d, srfVar.b);
                    }
                }
                srfVar.x(false);
                break;
            default:
                usf usfVar = (usf) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                usfVar.N = floatValue;
                tsf tsfVar = usfVar.m0;
                if (tsfVar != null) {
                    ((wsf) tsfVar).b.h0.d(usfVar.T, floatValue);
                }
                usfVar.invalidate();
                break;
        }
    }
}
