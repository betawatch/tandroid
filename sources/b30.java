// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b30 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b30(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        c5a c5aVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                bf0 bf0Var = (bf0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf0Var.setScaleX(floatValue);
                bf0Var.setScaleY(floatValue);
                if (!z) {
                    bf0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    break;
                }
                break;
            case 1:
                mc0 mc0Var = (mc0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mc0Var.n0(false, floatValue2);
                if (z) {
                    dc0 dc0Var = mc0Var.a;
                    dc0Var.x = floatValue2;
                    dc0Var.invalidate();
                    break;
                }
                break;
            case 2:
                ld2 ld2Var = (ld2) obj;
                ld2Var.Ib = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld2Var.invalidate();
                if (z && ld2Var.getParent() != null) {
                    ((View) ld2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 3:
                d73 d73Var = (d73) obj;
                d73Var.y = null;
                d73Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d73Var.k();
                d73Var.l();
                d73Var.n.setCustomEmojiEnterProgress(Utilities.i(d73Var.j, 1.0f, 0.0f));
                d73Var.a.invalidate();
                d73Var.m.invalidateOutline();
                if (d73Var.x) {
                    d73Var.j(z, d73Var.j);
                    break;
                }
                break;
            case 4:
                b36 b36Var = (b36) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b36Var.e = floatValue3;
                if (!z) {
                    b36Var.c.setAlpha(1.0f - floatValue3);
                }
                b36Var.b.invalidate();
                break;
            case 5:
                z77 z77Var = (z77) obj;
                z77Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z77Var.invalidate();
                if (z) {
                    z77Var.requestLayout();
                    break;
                }
                break;
            case 6:
                eb7 eb7Var = (eb7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eb7Var.E = floatValue4;
                eb7Var.H.setAlpha(floatValue4);
                eb7Var.K.setAlpha(eb7Var.E);
                if (!z && (viewGroup = eb7Var.Z) != null) {
                    viewGroup.setAlpha(eb7Var.E);
                }
                eb7Var.F.invalidate();
                eb7Var.G.invalidate();
                break;
            case 7:
                h38 h38Var = (h38) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h38Var.e = floatValue5;
                if (!z) {
                    h38Var.c.setAlpha(1.0f - floatValue5);
                }
                h38Var.b.invalidate();
                break;
            case 8:
                d5a d5aVar = (d5a) obj;
                d5aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d5aVar.b.invalidate();
                d5aVar.c.invalidate();
                if (d5aVar.T) {
                    d5aVar.O.invalidate();
                }
                d5aVar.e();
                TextView textView = d5aVar.E;
                if (textView != null) {
                    textView.setAlpha(d5aVar.s);
                }
                if (!d5aVar.T && (c5aVar = d5aVar.O) != null && c5aVar.getSeekBarWaveform() != null) {
                    q5a seekBarWaveform = d5aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? j63.g : j63.i).getInterpolation(Utilities.i(d5aVar.s * 1.25f, 1.0f, 0.0f));
                    ld2 ld2Var2 = seekBarWaveform.n;
                    if (ld2Var2 != null) {
                        ld2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                dfb dfbVar = (dfb) obj;
                dfbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dfbVar.invalidate();
                if (z) {
                    dfbVar.requestLayout();
                    break;
                }
                break;
            case 10:
                ntb ntbVar = (ntb) obj;
                ntbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xtb xtbVar = ntbVar.C;
                if (xtbVar != null) {
                    xtbVar.invalidate();
                }
                ttb ttbVar = ntbVar.W;
                if (ttbVar != null && ((ld2) ttbVar).getCurrentMessagesGroup() == null && z) {
                    ((ld2) ntbVar.W).setSelectedBackgroundProgress(1.0f - ntbVar.U);
                    break;
                }
                break;
            default:
                cuc cucVar = (cuc) obj;
                TextView[] textViewArr = cucVar.h;
                cucVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cucVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - cucVar.s);
                    textViewArr[0].setScaleX(1.0f - cucVar.s);
                    textViewArr[0].setScaleY(1.0f - cucVar.s);
                    textViewArr[1].setAlpha(cucVar.s);
                    textViewArr[1].setScaleX(cucVar.s);
                    textViewArr[1].setScaleY(cucVar.s);
                    break;
                }
                break;
        }
    }
}
