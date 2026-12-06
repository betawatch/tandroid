// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ff0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ff0(Object obj, byte b) {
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
                ((pc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                js0 js0Var = (js0) obj;
                js0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                js0Var.f.invalidate();
                break;
            case 2:
                gw1 gw1Var = (gw1) obj;
                gw1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.m1.invalidate();
                break;
            case 3:
                en2 en2Var = (en2) obj;
                en2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en2Var.p.invalidate();
                break;
            case 4:
                xl3 xl3Var = (xl3) obj;
                xl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = xl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                as3 as3Var = (as3) obj;
                as3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                as3Var.I = true;
                as3Var.invalidate();
                break;
            case 6:
                j3a j3aVar = ((ux5) obj).e.j1;
                int i = j3aVar.D1;
                if (i != -1 && (view = j3aVar.E1) != null) {
                    j3aVar.s1(i, view);
                    j3aVar.invalidate();
                    break;
                }
                break;
            case 7:
                ((uy5) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                break;
            case 9:
                th7 th7Var = (th7) obj;
                th7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    th7Var.c[i2].setTranslationX(ul.W1(th7Var.e, 0, -ul.M(62.0f)));
                    th7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    th7Var.c[i2].setAlpha(ul.T1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, th7Var.e));
                    th7Var.d[i2].setTranslationX(ul.W1(th7Var.e, 0, -ul.M(62.0f)));
                    th7Var.d[i2].setVisibility(0);
                    TextView textView = th7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(ul.T1(f2, f, th7Var.e));
                    i2++;
                }
                break;
            case 10:
                kr8 kr8Var = (kr8) obj;
                kr8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr8Var.e();
                break;
            case 11:
                ((hr8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                kaa kaaVar = (kaa) obj;
                kaaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kaaVar.invalidate();
                break;
            case 13:
                sqa sqaVar = (sqa) obj;
                sqaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sqaVar.invalidate();
                break;
            case 14:
                txa txaVar = (txa) obj;
                txaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                txaVar.I = true;
                txaVar.invalidate();
                break;
            case 15:
                ((jyb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                tqc tqcVar = (tqc) obj;
                View[] viewArr = tqcVar.e;
                if (tqcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    tqcVar.c = abs;
                    iqc iqcVar = tqcVar.N;
                    if (iqcVar != null) {
                        iqcVar.f(abs, tqcVar.d, tqcVar.b);
                    }
                }
                tqcVar.x(false);
                break;
            default:
                urc urcVar = (urc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urcVar.K = floatValue;
                trc trcVar = urcVar.j0;
                if (trcVar != null) {
                    ((wrc) trcVar).b.e0.d(urcVar.Q, floatValue);
                }
                urcVar.invalidate();
                break;
        }
    }
}
