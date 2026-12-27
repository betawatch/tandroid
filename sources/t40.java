// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t40 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t40(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        ifa ifaVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                vg0 vg0Var = (vg0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg0Var.setScaleX(floatValue);
                vg0Var.setScaleY(floatValue);
                if (!z) {
                    vg0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    break;
                }
                break;
            case 1:
                ge0 ge0Var = (ge0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ge0Var.x0(false, floatValue2);
                if (z) {
                    xd0 xd0Var = ge0Var.a;
                    xd0Var.x = floatValue2;
                    xd0Var.invalidate();
                    break;
                }
                break;
            case 2:
                vf2 vf2Var = (vf2) obj;
                vf2Var.Rb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf2Var.invalidate();
                if (z && vf2Var.getParent() != null) {
                    ((View) vf2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 3:
                w93 w93Var = (w93) obj;
                w93Var.y = null;
                w93Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w93Var.k();
                w93Var.l();
                w93Var.n.setCustomEmojiEnterProgress(Utilities.i(w93Var.j, 1.0f, 0.0f));
                w93Var.a.invalidate();
                w93Var.m.invalidateOutline();
                if (w93Var.x) {
                    w93Var.j(z, w93Var.j);
                    break;
                }
                break;
            case 4:
                nb6 nb6Var = (nb6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb6Var.e = floatValue3;
                if (!z) {
                    nb6Var.c.setAlpha(1.0f - floatValue3);
                }
                nb6Var.b.invalidate();
                break;
            case 5:
                dg7 dg7Var = (dg7) obj;
                dg7Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dg7Var.invalidate();
                if (z) {
                    dg7Var.requestLayout();
                    break;
                }
                break;
            case 6:
                hj7 hj7Var = (hj7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hj7Var.H = floatValue4;
                hj7Var.K.setAlpha(floatValue4);
                hj7Var.N.setAlpha(hj7Var.H);
                if (!z && (viewGroup = hj7Var.c0) != null) {
                    viewGroup.setAlpha(hj7Var.H);
                }
                hj7Var.I.invalidate();
                hj7Var.J.invalidate();
                break;
            case 7:
                qc8 qc8Var = (qc8) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qc8Var.e = floatValue5;
                if (!z) {
                    qc8Var.c.setAlpha(1.0f - floatValue5);
                }
                qc8Var.b.invalidate();
                break;
            case 8:
                jfa jfaVar = (jfa) obj;
                jfaVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jfaVar.b.invalidate();
                jfaVar.c.invalidate();
                if (jfaVar.W) {
                    jfaVar.R.invalidate();
                }
                jfaVar.e();
                TextView textView = jfaVar.H;
                if (textView != null) {
                    textView.setAlpha(jfaVar.s);
                }
                if (!jfaVar.W && (ifaVar = jfaVar.R) != null && ifaVar.getSeekBarWaveform() != null) {
                    zfa seekBarWaveform = jfaVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? c93.g : c93.i).getInterpolation(Utilities.i(jfaVar.s * 1.25f, 1.0f, 0.0f));
                    vf2 vf2Var2 = seekBarWaveform.n;
                    if (vf2Var2 != null) {
                        vf2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                nqb nqbVar = (nqb) obj;
                nqbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.invalidate();
                if (z) {
                    nqbVar.requestLayout();
                    break;
                }
                break;
            case 10:
                iod iodVar = (iod) obj;
                iodVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sod sodVar = iodVar.C;
                if (sodVar != null) {
                    sodVar.invalidate();
                }
                ood oodVar = iodVar.W;
                if (oodVar != null && ((vf2) oodVar).getCurrentMessagesGroup() == null && z) {
                    ((vf2) iodVar.W).setSelectedBackgroundProgress(1.0f - iodVar.U);
                    break;
                }
                break;
            default:
                lre lreVar = (lre) obj;
                TextView[] textViewArr = lreVar.h;
                lreVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lreVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - lreVar.s);
                    textViewArr[0].setScaleX(1.0f - lreVar.s);
                    textViewArr[0].setScaleY(1.0f - lreVar.s);
                    textViewArr[1].setAlpha(lreVar.s);
                    textViewArr[1].setScaleX(lreVar.s);
                    textViewArr[1].setScaleY(lreVar.s);
                    break;
                }
                break;
        }
    }
}
