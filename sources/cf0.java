// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cf0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cf0(Object obj, byte b) {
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
                ((mc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                gs0 gs0Var = (gs0) obj;
                gs0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gs0Var.f.invalidate();
                break;
            case 2:
                zv1 zv1Var = (zv1) obj;
                zv1Var.Ja = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.m1.invalidate();
                break;
            case 3:
                qm2 qm2Var = (qm2) obj;
                qm2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qm2Var.p.invalidate();
                break;
            case 4:
                bl3 bl3Var = (bl3) obj;
                bl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = bl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                ar3 ar3Var = (ar3) obj;
                ar3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ar3Var.I = true;
                ar3Var.invalidate();
                break;
            case 6:
                az9 az9Var = ((fv5) obj).e.n1;
                int i = az9Var.D1;
                if (i != -1 && (view = az9Var.E1) != null) {
                    az9Var.n1(i, view);
                    az9Var.invalidate();
                    break;
                }
                break;
            case 7:
                ((dw5) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                break;
            case 9:
                bf7 bf7Var = (bf7) obj;
                bf7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    bf7Var.c[i2].setTranslationX(hm.U1(bf7Var.e, 0, -hm.L(62.0f)));
                    bf7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    bf7Var.c[i2].setAlpha(hm.R1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, bf7Var.e));
                    bf7Var.d[i2].setTranslationX(hm.U1(bf7Var.e, 0, -hm.L(62.0f)));
                    bf7Var.d[i2].setVisibility(0);
                    TextView textView = bf7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(hm.R1(f2, f, bf7Var.e));
                    i2++;
                }
                break;
            case 10:
                an8 an8Var = (an8) obj;
                an8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                an8Var.e();
                break;
            case 11:
                ((xm8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                z5a z5aVar = (z5a) obj;
                z5aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z5aVar.invalidate();
                break;
            case 13:
                dma dmaVar = (dma) obj;
                dmaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dmaVar.invalidate();
                break;
            case 14:
                ata ataVar = (ata) obj;
                ataVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ataVar.I = true;
                ataVar.invalidate();
                break;
            case 15:
                ((stb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                xlc xlcVar = (xlc) obj;
                View[] viewArr = xlcVar.e;
                if (xlcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    xlcVar.c = abs;
                    nlc nlcVar = xlcVar.N;
                    if (nlcVar != null) {
                        nlcVar.f(abs, xlcVar.d, xlcVar.b);
                    }
                }
                xlcVar.y(false);
                break;
            default:
                wmc wmcVar = (wmc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wmcVar.K = floatValue;
                vmc vmcVar = wmcVar.j0;
                if (vmcVar != null) {
                    ((zmc) vmcVar).b.e0.d(wmcVar.Q, floatValue);
                }
                wmcVar.invalidate();
                break;
        }
    }
}
