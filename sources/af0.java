// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class af0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ af0(Object obj, byte b) {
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
                ((kc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                es0 es0Var = (es0) obj;
                es0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es0Var.f.invalidate();
                break;
            case 2:
                cw1 cw1Var = (cw1) obj;
                cw1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.m1.invalidate();
                break;
            case 3:
                bn2 bn2Var = (bn2) obj;
                bn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn2Var.p.invalidate();
                break;
            case 4:
                sl3 sl3Var = (sl3) obj;
                sl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = sl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                vr3 vr3Var = (vr3) obj;
                vr3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vr3Var.I = true;
                vr3Var.invalidate();
                break;
            case 6:
                s1a s1aVar = ((hx5) obj).e.j1;
                int i = s1aVar.D1;
                if (i != -1 && (view = s1aVar.E1) != null) {
                    s1aVar.s1(i, view);
                    s1aVar.invalidate();
                    break;
                }
                break;
            case 7:
                ((fy5) obj).y = valueAnimator.getAnimatedFraction();
                break;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                break;
            case 9:
                dh7 dh7Var = (dh7) obj;
                dh7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dh7Var.invalidate();
                int i2 = 0;
                while (i2 < 2) {
                    dh7Var.c[i2].setTranslationX(pl.W1(dh7Var.e, 0, -pl.M(62.0f)));
                    dh7Var.c[i2].setVisibility(0);
                    float f = 0.0f;
                    dh7Var.c[i2].setAlpha(pl.T1(i2 == 0 ? 1.0f : 0.0f, i2 == 1 ? 1.0f : 0.0f, dh7Var.e));
                    dh7Var.d[i2].setTranslationX(pl.W1(dh7Var.e, 0, -pl.M(62.0f)));
                    dh7Var.d[i2].setVisibility(0);
                    TextView textView = dh7Var.d[i2];
                    float f2 = i2 == 0 ? 1.0f : 0.0f;
                    if (i2 == 1) {
                        f = 1.0f;
                    }
                    textView.setAlpha(pl.T1(f2, f, dh7Var.e));
                    i2++;
                }
                break;
            case 10:
                up8 up8Var = (up8) obj;
                up8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up8Var.e();
                break;
            case 11:
                ((rp8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                s8a s8aVar = (s8a) obj;
                s8aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s8aVar.invalidate();
                break;
            case 13:
                yoa yoaVar = (yoa) obj;
                yoaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yoaVar.invalidate();
                break;
            case 14:
                xva xvaVar = (xva) obj;
                xvaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xvaVar.I = true;
                xvaVar.invalidate();
                break;
            case 15:
                ((mwb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                woc wocVar = (woc) obj;
                View[] viewArr = wocVar.e;
                if (wocVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    wocVar.c = abs;
                    moc mocVar = wocVar.N;
                    if (mocVar != null) {
                        mocVar.f(abs, wocVar.d, wocVar.b);
                    }
                }
                wocVar.w(false);
                break;
            default:
                xpc xpcVar = (xpc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xpcVar.K = floatValue;
                wpc wpcVar = xpcVar.j0;
                if (wpcVar != null) {
                    ((zpc) wpcVar).b.e0.d(xpcVar.Q, floatValue);
                }
                xpcVar.invalidate();
                break;
        }
    }
}
