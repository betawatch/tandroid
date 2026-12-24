// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lf0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lf0(Object obj, byte b) {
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
                ((vc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                zv1 zv1Var = (zv1) obj;
                zv1Var.Pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.n1.invalidate();
                break;
            case 2:
                tn2 tn2Var = (tn2) obj;
                tn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn2Var.p.invalidate();
                break;
            case 3:
                om3 om3Var = (om3) obj;
                om3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = om3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 4:
                ws3 ws3Var = (ws3) obj;
                ws3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ws3Var.I = true;
                ws3Var.invalidate();
                break;
            case 5:
                r6a r6aVar = ((j06) obj).e.j1;
                int i = r6aVar.D1;
                if (i != -1 && (view = r6aVar.E1) != null) {
                    r6aVar.t1(i, view);
                    r6aVar.invalidate();
                    break;
                }
                break;
            case 6:
                ((i16) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.D1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 8:
                sk7 sk7Var = (sk7) obj;
                sk7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sk7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    sk7Var.c[i2].setTranslationX(bm.Y1(sk7Var.e, 0, -bm.M(62.0f)));
                    sk7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    sk7Var.c[i2].setAlpha(bm.V1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, sk7Var.e));
                    sk7Var.d[i2].setTranslationX(bm.Y1(sk7Var.e, 0, -bm.M(62.0f)));
                    sk7Var.d[i2].setVisibility(0);
                    TextView textView = sk7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(bm.V1(f2, f, sk7Var.e));
                    i2++;
                }
                break;
            case 9:
                cv8 cv8Var = (cv8) obj;
                cv8Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.e();
                break;
            case 10:
                ((yu8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                dea deaVar = (dea) obj;
                deaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                deaVar.invalidate();
                break;
            case 12:
                nua nuaVar = (nua) obj;
                nuaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nuaVar.invalidate();
                break;
            case 13:
                v1b v1bVar = (v1b) obj;
                v1bVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v1bVar.I = true;
                v1bVar.invalidate();
                break;
            case 14:
                ((k3c) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                owc owcVar = (owc) obj;
                View[] viewArr = owcVar.e;
                if (owcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    owcVar.c = abs;
                    ewc ewcVar = owcVar.N;
                    if (ewcVar != null) {
                        ewcVar.g(abs, owcVar.d, owcVar.b);
                    }
                }
                owcVar.x(false);
                break;
            default:
                oxc oxcVar = (oxc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxcVar.K = floatValue;
                nxc nxcVar = oxcVar.j0;
                if (nxcVar != null) {
                    ((qxc) nxcVar).b.e0.d(oxcVar.Q, floatValue);
                }
                oxcVar.invalidate();
                break;
        }
    }
}
