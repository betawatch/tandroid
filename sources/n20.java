// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n20 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n20(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        d3a d3aVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ne0 ne0Var = (ne0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne0Var.setScaleX(floatValue);
                ne0Var.setScaleY(floatValue);
                if (!z) {
                    ne0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    break;
                }
                break;
            case 1:
                yb0 yb0Var = (yb0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yb0Var.m0(false, floatValue2);
                if (z) {
                    pb0 pb0Var = yb0Var.a;
                    pb0Var.x = floatValue2;
                    pb0Var.invalidate();
                    break;
                }
                break;
            case 2:
                yc2 yc2Var = (yc2) obj;
                yc2Var.Fb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yc2Var.invalidate();
                if (z && yc2Var.getParent() != null) {
                    ((View) yc2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 3:
                k63 k63Var = (k63) obj;
                k63Var.y = null;
                k63Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k63Var.k();
                k63Var.l();
                k63Var.n.setCustomEmojiEnterProgress(Utilities.i(k63Var.j, 1.0f, 0.0f));
                k63Var.a.invalidate();
                k63Var.m.invalidateOutline();
                if (k63Var.x) {
                    k63Var.j(z, k63Var.j);
                    break;
                }
                break;
            case 4:
                x16 x16Var = (x16) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x16Var.e = floatValue3;
                if (!z) {
                    x16Var.c.setAlpha(1.0f - floatValue3);
                }
                x16Var.b.invalidate();
                break;
            case 5:
                v67 v67Var = (v67) obj;
                v67Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v67Var.invalidate();
                if (z) {
                    v67Var.requestLayout();
                    break;
                }
                break;
            case 6:
                aa7 aa7Var = (aa7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aa7Var.E = floatValue4;
                aa7Var.H.setAlpha(floatValue4);
                aa7Var.K.setAlpha(aa7Var.E);
                if (!z && (viewGroup = aa7Var.Z) != null) {
                    viewGroup.setAlpha(aa7Var.E);
                }
                aa7Var.F.invalidate();
                aa7Var.G.invalidate();
                break;
            case 7:
                j18 j18Var = (j18) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j18Var.e = floatValue5;
                if (!z) {
                    j18Var.c.setAlpha(1.0f - floatValue5);
                }
                j18Var.b.invalidate();
                break;
            case 8:
                e3a e3aVar = (e3a) obj;
                e3aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e3aVar.b.invalidate();
                e3aVar.c.invalidate();
                if (e3aVar.T) {
                    e3aVar.O.invalidate();
                }
                e3aVar.e();
                TextView textView = e3aVar.E;
                if (textView != null) {
                    textView.setAlpha(e3aVar.s);
                }
                if (!e3aVar.T && (d3aVar = e3aVar.O) != null && d3aVar.getSeekBarWaveform() != null) {
                    r3a seekBarWaveform = e3aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? q53.g : q53.i).getInterpolation(Utilities.i(e3aVar.s * 1.25f, 1.0f, 0.0f));
                    yc2 yc2Var2 = seekBarWaveform.n;
                    if (yc2Var2 != null) {
                        yc2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ucb ucbVar = (ucb) obj;
                ucbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ucbVar.invalidate();
                if (z) {
                    ucbVar.requestLayout();
                    break;
                }
                break;
            case 10:
                frb frbVar = (frb) obj;
                frbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                prb prbVar = frbVar.C;
                if (prbVar != null) {
                    prbVar.invalidate();
                }
                lrb lrbVar = frbVar.W;
                if (lrbVar != null && ((yc2) lrbVar).getCurrentMessagesGroup() == null && z) {
                    ((yc2) frbVar.W).setSelectedBackgroundProgress(1.0f - frbVar.U);
                    break;
                }
                break;
            default:
                qrc qrcVar = (qrc) obj;
                TextView[] textViewArr = qrcVar.h;
                qrcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qrcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - qrcVar.s);
                    textViewArr[0].setScaleX(1.0f - qrcVar.s);
                    textViewArr[0].setScaleY(1.0f - qrcVar.s);
                    textViewArr[1].setAlpha(qrcVar.s);
                    textViewArr[1].setScaleX(qrcVar.s);
                    textViewArr[1].setScaleY(qrcVar.s);
                    break;
                }
                break;
        }
    }
}
