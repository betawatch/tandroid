// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                ss3 ss3Var = (ss3) obj;
                ss3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ss3Var.I = true;
                ss3Var.invalidate();
                break;
            case 6:
                wc9 wc9Var = ((vz5) obj).e.j1;
                int i = wc9Var.D1;
                if (i != -1 && (view = wc9Var.E1) != null) {
                    wc9Var.s1(i, view);
                    wc9Var.invalidate();
                    break;
                }
                break;
            case 7:
                ((u06) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.D1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 9:
                oj7 oj7Var = (oj7) obj;
                oj7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oj7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    oj7Var.c[i2].setTranslationX(bm.X1(oj7Var.e, 0, -bm.M(62.0f)));
                    oj7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    oj7Var.c[i2].setAlpha(bm.U1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, oj7Var.e));
                    oj7Var.d[i2].setTranslationX(bm.X1(oj7Var.e, 0, -bm.M(62.0f)));
                    oj7Var.d[i2].setVisibility(0);
                    TextView textView = oj7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(bm.U1(f2, f, oj7Var.e));
                    i2++;
                }
                break;
            case 10:
                it8 it8Var = (it8) obj;
                it8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                it8Var.e();
                break;
            case 11:
                ((ft8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                fca fcaVar = (fca) obj;
                fcaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fcaVar.invalidate();
                break;
            case 13:
                tsa tsaVar = (tsa) obj;
                tsaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tsaVar.invalidate();
                break;
            case 14:
                wza wzaVar = (wza) obj;
                wzaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wzaVar.I = true;
                wzaVar.invalidate();
                break;
            case 15:
                ((w0c) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                dtc dtcVar = (dtc) obj;
                View[] viewArr = dtcVar.e;
                if (dtcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    dtcVar.c = abs;
                    tsc tscVar = dtcVar.N;
                    if (tscVar != null) {
                        tscVar.g(abs, dtcVar.d, dtcVar.b);
                    }
                }
                dtcVar.x(false);
                break;
            default:
                euc eucVar = (euc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eucVar.K = floatValue;
                duc ducVar = eucVar.j0;
                if (ducVar != null) {
                    ((guc) ducVar).b.e0.d(eucVar.Q, floatValue);
                }
                eucVar.invalidate();
                break;
        }
    }
}
