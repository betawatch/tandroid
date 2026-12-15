// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                nm3 nm3Var = (nm3) obj;
                nm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = nm3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                qs3 qs3Var = (qs3) obj;
                qs3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qs3Var.I = true;
                qs3Var.invalidate();
                break;
            case 6:
                tc9 tc9Var = ((tz5) obj).e.j1;
                int i = tc9Var.D1;
                if (i != -1 && (view = tc9Var.E1) != null) {
                    tc9Var.s1(i, view);
                    tc9Var.invalidate();
                    break;
                }
                break;
            case 7:
                ((s06) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.D1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                break;
            case 9:
                lj7 lj7Var = (lj7) obj;
                lj7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lj7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    lj7Var.c[i2].setTranslationX(bm.X1(lj7Var.e, 0, -bm.M(62.0f)));
                    lj7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    lj7Var.c[i2].setAlpha(bm.U1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, lj7Var.e));
                    lj7Var.d[i2].setTranslationX(bm.X1(lj7Var.e, 0, -bm.M(62.0f)));
                    lj7Var.d[i2].setVisibility(0);
                    TextView textView = lj7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(bm.U1(f2, f, lj7Var.e));
                    i2++;
                }
                break;
            case 10:
                ft8 ft8Var = (ft8) obj;
                ft8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ft8Var.e();
                break;
            case 11:
                ((ct8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                cca ccaVar = (cca) obj;
                ccaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ccaVar.invalidate();
                break;
            case 13:
                qsa qsaVar = (qsa) obj;
                qsaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qsaVar.invalidate();
                break;
            case 14:
                tza tzaVar = (tza) obj;
                tzaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tzaVar.I = true;
                tzaVar.invalidate();
                break;
            case 15:
                ((p0c) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                vsc vscVar = (vsc) obj;
                View[] viewArr = vscVar.e;
                if (vscVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    vscVar.c = abs;
                    lsc lscVar = vscVar.N;
                    if (lscVar != null) {
                        lscVar.g(abs, vscVar.d, vscVar.b);
                    }
                }
                vscVar.x(false);
                break;
            default:
                wtc wtcVar = (wtc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wtcVar.K = floatValue;
                vtc vtcVar = wtcVar.j0;
                if (vtcVar != null) {
                    ((ytc) vtcVar).b.e0.d(wtcVar.Q, floatValue);
                }
                wtcVar.invalidate();
                break;
        }
    }
}
