// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ug0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ug0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ee0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                qx1 qx1Var = (qx1) obj;
                qx1Var.Ua = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qx1Var.q1.invalidate();
                break;
            case 2:
                rp2 rp2Var = (rp2) obj;
                rp2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rp2Var.p.invalidate();
                break;
            case 3:
                yp3 yp3Var = (yp3) obj;
                yp3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = yp3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 4:
                jw3 jw3Var = (jw3) obj;
                jw3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw3Var.L = true;
                jw3Var.invalidate();
                break;
            case 5:
                ((z56) obj).e.m1.G1();
                break;
            case 6:
                ((y66) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 8:
                zp7 zp7Var = (zp7) obj;
                zp7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zp7Var.invalidate();
                int i = 0;
                while (i < 2) {
                    zp7Var.c[i].setTranslationX(an.Y1(zp7Var.e, 0, -an.M(62.0f)));
                    zp7Var.c[i].setVisibility(0);
                    float f = 0.0f;
                    zp7Var.c[i].setAlpha(an.V1(i == 0 ? 1.0f : 0.0f, i == 1 ? 1.0f : 0.0f, zp7Var.e));
                    zp7Var.d[i].setTranslationX(an.Y1(zp7Var.e, 0, -an.M(62.0f)));
                    zp7Var.d[i].setVisibility(0);
                    TextView textView = zp7Var.d[i];
                    float f2 = i == 0 ? 1.0f : 0.0f;
                    if (i == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(an.V1(f2, f, zp7Var.e));
                    i++;
                }
                break;
            case 9:
                n09 n09Var = (n09) obj;
                n09Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n09Var.e();
                break;
            case 10:
                ((j09) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                mka mkaVar = (mka) obj;
                mkaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkaVar.invalidate();
                break;
            case 12:
                w0b w0bVar = (w0b) obj;
                w0bVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w0bVar.invalidate();
                break;
            case 13:
                k8b k8bVar = (k8b) obj;
                k8bVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k8bVar.L = true;
                k8bVar.invalidate();
                break;
            case 14:
                ((atd) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                qne qneVar = (qne) obj;
                View[] viewArr = qneVar.e;
                if (qneVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    qneVar.c = abs;
                    gne gneVar = qneVar.Q;
                    if (gneVar != null) {
                        gneVar.g(abs, qneVar.d, qneVar.b);
                    }
                }
                qneVar.w(false);
                break;
            default:
                roe roeVar = (roe) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                roeVar.N = floatValue;
                qoe qoeVar = roeVar.m0;
                if (qoeVar != null) {
                    ((toe) qoeVar).b.h0.d(roeVar.T, floatValue);
                }
                roeVar.invalidate();
                break;
        }
    }
}
