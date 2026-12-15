// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                ps0 ps0Var = (ps0) obj;
                ps0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ps0Var.f.invalidate();
                break;
            case 2:
                gw1 gw1Var = (gw1) obj;
                gw1Var.Na = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.m1.invalidate();
                break;
            case 3:
                vn2 vn2Var = (vn2) obj;
                vn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn2Var.p.invalidate();
                break;
            case 4:
                om3 om3Var = (om3) obj;
                om3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = om3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                ts3 ts3Var = (ts3) obj;
                ts3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ts3Var.I = true;
                ts3Var.invalidate();
                break;
            case 6:
                xc9 xc9Var = ((wz5) obj).e.j1;
                int i = xc9Var.D1;
                if (i != -1 && (view = xc9Var.E1) != null) {
                    xc9Var.s1(i, view);
                    xc9Var.invalidate();
                    break;
                }
                break;
            case 7:
                ((v06) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.D1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 9:
                pj7 pj7Var = (pj7) obj;
                pj7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pj7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    pj7Var.c[i2].setTranslationX(bm.X1(pj7Var.e, 0, -bm.M(62.0f)));
                    pj7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    pj7Var.c[i2].setAlpha(bm.U1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, pj7Var.e));
                    pj7Var.d[i2].setTranslationX(bm.X1(pj7Var.e, 0, -bm.M(62.0f)));
                    pj7Var.d[i2].setVisibility(0);
                    TextView textView = pj7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(bm.U1(f2, f, pj7Var.e));
                    i2++;
                }
                break;
            case 10:
                jt8 jt8Var = (jt8) obj;
                jt8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jt8Var.e();
                break;
            case 11:
                ((gt8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                gca gcaVar = (gca) obj;
                gcaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gcaVar.invalidate();
                break;
            case 13:
                usa usaVar = (usa) obj;
                usaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                usaVar.invalidate();
                break;
            case 14:
                xza xzaVar = (xza) obj;
                xzaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xzaVar.I = true;
                xzaVar.invalidate();
                break;
            case 15:
                ((y0c) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                ftc ftcVar = (ftc) obj;
                View[] viewArr = ftcVar.e;
                if (ftcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    ftcVar.c = abs;
                    vsc vscVar = ftcVar.N;
                    if (vscVar != null) {
                        vscVar.g(abs, ftcVar.d, ftcVar.b);
                    }
                }
                ftcVar.x(false);
                break;
            default:
                guc gucVar = (guc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gucVar.K = floatValue;
                fuc fucVar = gucVar.j0;
                if (fucVar != null) {
                    ((iuc) fucVar).b.e0.d(gucVar.Q, floatValue);
                }
                gucVar.invalidate();
                break;
        }
    }
}
