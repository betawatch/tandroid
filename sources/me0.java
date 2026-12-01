// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class me0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ me0(Object obj, byte b) {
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
                ((wb0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                rr0 rr0Var = (rr0) obj;
                rr0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rr0Var.f.invalidate();
                break;
            case 2:
                ov1 ov1Var = (ov1) obj;
                ov1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.m1.invalidate();
                break;
            case 3:
                mm2 mm2Var = (mm2) obj;
                mm2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mm2Var.p.invalidate();
                break;
            case 4:
                yk3 yk3Var = (yk3) obj;
                yk3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = yk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                br3 br3Var = (br3) obj;
                br3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                br3Var.I = true;
                br3Var.invalidate();
                break;
            case 6:
                b1a b1aVar = ((mw5) obj).e.j1;
                int i = b1aVar.D1;
                if (i != -1 && (view = b1aVar.E1) != null) {
                    b1aVar.r1(i, view);
                    b1aVar.invalidate();
                    break;
                }
                break;
            case 7:
                ((kx5) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                break;
            case 9:
                jg7 jg7Var = (jg7) obj;
                jg7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    jg7Var.c[i2].setTranslationX(gl.V1(jg7Var.e, 0, -gl.M(62.0f)));
                    jg7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    jg7Var.c[i2].setAlpha(gl.S1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, jg7Var.e));
                    jg7Var.d[i2].setTranslationX(gl.V1(jg7Var.e, 0, -gl.M(62.0f)));
                    jg7Var.d[i2].setVisibility(0);
                    TextView textView = jg7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(gl.S1(f2, f, jg7Var.e));
                    i2++;
                }
                break;
            case 10:
                ep8 ep8Var = (ep8) obj;
                ep8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ep8Var.e();
                break;
            case 11:
                ((bp8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                c8a c8aVar = (c8a) obj;
                c8aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8aVar.invalidate();
                break;
            case 13:
                ioa ioaVar = (ioa) obj;
                ioaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ioaVar.invalidate();
                break;
            case 14:
                dva dvaVar = (dva) obj;
                dvaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvaVar.I = true;
                dvaVar.invalidate();
                break;
            case 15:
                ((svb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                xnc xncVar = (xnc) obj;
                View[] viewArr = xncVar.e;
                if (xncVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    xncVar.c = abs;
                    nnc nncVar = xncVar.N;
                    if (nncVar != null) {
                        nncVar.f(abs, xncVar.d, xncVar.b);
                    }
                }
                xncVar.x(false);
                break;
            default:
                zoc zocVar = (zoc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zocVar.K = floatValue;
                yoc yocVar = zocVar.j0;
                if (yocVar != null) {
                    ((bpc) yocVar).b.e0.d(zocVar.Q, floatValue);
                }
                zocVar.invalidate();
                break;
        }
    }
}
