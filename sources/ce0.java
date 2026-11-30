// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ce0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ce0(Object obj, byte b) {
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
                ((mb0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                gr0 gr0Var = (gr0) obj;
                gr0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gr0Var.f.invalidate();
                break;
            case 2:
                cv1 cv1Var = (cv1) obj;
                cv1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.m1.invalidate();
                break;
            case 3:
                tl2 tl2Var = (tl2) obj;
                tl2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl2Var.p.invalidate();
                break;
            case 4:
                gk3 gk3Var = (gk3) obj;
                gk3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = gk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                gq3 gq3Var = (gq3) obj;
                gq3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gq3Var.I = true;
                gq3Var.invalidate();
                break;
            case 6:
                yz9 yz9Var = ((nv5) obj).e.n1;
                int i = yz9Var.D1;
                if (i != -1 && (view = yz9Var.E1) != null) {
                    yz9Var.o1(i, view);
                    yz9Var.invalidate();
                    break;
                }
                break;
            case 7:
                ((lw5) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                break;
            case 9:
                hf7 hf7Var = (hf7) obj;
                hf7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    hf7Var.c[i2].setTranslationX(hl.V1(hf7Var.e, 0, -hl.M(62.0f)));
                    hf7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    hf7Var.c[i2].setAlpha(hl.S1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, hf7Var.e));
                    hf7Var.d[i2].setTranslationX(hl.V1(hf7Var.e, 0, -hl.M(62.0f)));
                    hf7Var.d[i2].setVisibility(0);
                    TextView textView = hf7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(hl.S1(f2, f, hf7Var.e));
                    i2++;
                }
                break;
            case 10:
                zn8 zn8Var = (zn8) obj;
                zn8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn8Var.e();
                break;
            case 11:
                ((wn8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                z6a z6aVar = (z6a) obj;
                z6aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z6aVar.invalidate();
                break;
            case 13:
                cna cnaVar = (cna) obj;
                cnaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cnaVar.invalidate();
                break;
            case 14:
                zta ztaVar = (zta) obj;
                ztaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ztaVar.I = true;
                ztaVar.invalidate();
                break;
            case 15:
                ((nub) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                umc umcVar = (umc) obj;
                View[] viewArr = umcVar.e;
                if (umcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    umcVar.c = abs;
                    kmc kmcVar = umcVar.N;
                    if (kmcVar != null) {
                        kmcVar.f(abs, umcVar.d, umcVar.b);
                    }
                }
                umcVar.y(false);
                break;
            default:
                vnc vncVar = (vnc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vncVar.K = floatValue;
                unc uncVar = vncVar.j0;
                if (uncVar != null) {
                    ((xnc) uncVar).b.e0.d(vncVar.Q, floatValue);
                }
                vncVar.invalidate();
                break;
        }
    }
}
