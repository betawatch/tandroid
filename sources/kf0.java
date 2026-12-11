// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kf0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kf0(Object obj, byte b) {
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
                ((uc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                ps0 ps0Var = (ps0) obj;
                ps0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ps0Var.f.invalidate();
                break;
            case 2:
                hw1 hw1Var = (hw1) obj;
                hw1Var.Oa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.m1.invalidate();
                break;
            case 3:
                jn2 jn2Var = (jn2) obj;
                jn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jn2Var.p.invalidate();
                break;
            case 4:
                am3 am3Var = (am3) obj;
                am3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = am3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                cs3 cs3Var = (cs3) obj;
                cs3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cs3Var.I = true;
                cs3Var.invalidate();
                break;
            case 6:
                k3a k3aVar = ((xy5) obj).e.j1;
                int i = k3aVar.D1;
                if (i != -1 && (view = k3aVar.E1) != null) {
                    k3aVar.s1(i, view);
                    k3aVar.invalidate();
                    break;
                }
                break;
            case 7:
                ((wz5) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.D1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.m0();
                break;
            case 9:
                oi7 oi7Var = (oi7) obj;
                oi7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oi7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    oi7Var.c[i2].setTranslationX(am.X1(oi7Var.e, 0, -am.M(62.0f)));
                    oi7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    oi7Var.c[i2].setAlpha(am.U1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, oi7Var.e));
                    oi7Var.d[i2].setTranslationX(am.X1(oi7Var.e, 0, -am.M(62.0f)));
                    oi7Var.d[i2].setVisibility(0);
                    TextView textView = oi7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(am.U1(f2, f, oi7Var.e));
                    i2++;
                }
                break;
            case 10:
                fs8 fs8Var = (fs8) obj;
                fs8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fs8Var.e();
                break;
            case 11:
                ((cs8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                yaa yaaVar = (yaa) obj;
                yaaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yaaVar.invalidate();
                break;
            case 13:
                hra hraVar = (hra) obj;
                hraVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hraVar.invalidate();
                break;
            case 14:
                jya jyaVar = (jya) obj;
                jyaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jyaVar.I = true;
                jyaVar.invalidate();
                break;
            case 15:
                ((zyb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                crc crcVar = (crc) obj;
                View[] viewArr = crcVar.e;
                if (crcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    crcVar.c = abs;
                    sqc sqcVar = crcVar.N;
                    if (sqcVar != null) {
                        sqcVar.g(abs, crcVar.d, crcVar.b);
                    }
                }
                crcVar.v(false);
                break;
            default:
                dsc dscVar = (dsc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dscVar.K = floatValue;
                csc cscVar = dscVar.j0;
                if (cscVar != null) {
                    ((fsc) cscVar).b.e0.d(dscVar.Q, floatValue);
                }
                dscVar.invalidate();
                break;
        }
    }
}
