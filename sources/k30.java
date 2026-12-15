// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k30 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k30(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        i7a i7aVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                mf0 mf0Var = (mf0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mf0Var.setScaleX(floatValue);
                mf0Var.setScaleY(floatValue);
                if (!z) {
                    mf0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    break;
                }
                break;
            case 1:
                xc0 xc0Var = (xc0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc0Var.q0(false, floatValue2);
                if (z) {
                    oc0 oc0Var = xc0Var.a;
                    oc0Var.x = floatValue2;
                    oc0Var.invalidate();
                    break;
                }
                break;
            case 2:
                yd2 yd2Var = (yd2) obj;
                yd2Var.Kb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yd2Var.invalidate();
                if (z && yd2Var.getParent() != null) {
                    ((View) yd2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 3:
                z73 z73Var = (z73) obj;
                z73Var.y = null;
                z73Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z73Var.k();
                z73Var.l();
                z73Var.n.setCustomEmojiEnterProgress(Utilities.i(z73Var.j, 1.0f, 0.0f));
                z73Var.a.invalidate();
                z73Var.m.invalidateOutline();
                if (z73Var.x) {
                    z73Var.j(z, z73Var.j);
                    break;
                }
                break;
            case 4:
                k56 k56Var = (k56) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k56Var.e = floatValue3;
                if (!z) {
                    k56Var.c.setAlpha(1.0f - floatValue3);
                }
                k56Var.b.invalidate();
                break;
            case 5:
                y97 y97Var = (y97) obj;
                y97Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y97Var.invalidate();
                if (z) {
                    y97Var.requestLayout();
                    break;
                }
                break;
            case 6:
                ed7 ed7Var = (ed7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ed7Var.E = floatValue4;
                ed7Var.H.setAlpha(floatValue4);
                ed7Var.K.setAlpha(ed7Var.E);
                if (!z && (viewGroup = ed7Var.Z) != null) {
                    viewGroup.setAlpha(ed7Var.E);
                }
                ed7Var.F.invalidate();
                ed7Var.G.invalidate();
                break;
            case 7:
                s58 s58Var = (s58) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s58Var.e = floatValue5;
                if (!z) {
                    s58Var.c.setAlpha(1.0f - floatValue5);
                }
                s58Var.b.invalidate();
                break;
            case 8:
                j7a j7aVar = (j7a) obj;
                j7aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j7aVar.b.invalidate();
                j7aVar.c.invalidate();
                if (j7aVar.T) {
                    j7aVar.O.invalidate();
                }
                j7aVar.e();
                TextView textView = j7aVar.E;
                if (textView != null) {
                    textView.setAlpha(j7aVar.s);
                }
                if (!j7aVar.T && (i7aVar = j7aVar.O) != null && i7aVar.getSeekBarWaveform() != null) {
                    y7a seekBarWaveform = j7aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? f73.g : f73.i).getInterpolation(Utilities.i(j7aVar.s * 1.25f, 1.0f, 0.0f));
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                aib aibVar = (aib) obj;
                aibVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aibVar.invalidate();
                if (z) {
                    aibVar.requestLayout();
                    break;
                }
                break;
            case 10:
                kwb kwbVar = (kwb) obj;
                kwbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uwb uwbVar = kwbVar.C;
                if (uwbVar != null) {
                    uwbVar.invalidate();
                }
                qwb qwbVar = kwbVar.W;
                if (qwbVar != null && ((yd2) qwbVar).getCurrentMessagesGroup() == null && z) {
                    ((yd2) kwbVar.W).setSelectedBackgroundProgress(1.0f - kwbVar.U);
                    break;
                }
                break;
            default:
                ywc ywcVar = (ywc) obj;
                TextView[] textViewArr = ywcVar.h;
                ywcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - ywcVar.s);
                    textViewArr[0].setScaleX(1.0f - ywcVar.s);
                    textViewArr[0].setScaleY(1.0f - ywcVar.s);
                    textViewArr[1].setAlpha(ywcVar.s);
                    textViewArr[1].setScaleX(ywcVar.s);
                    textViewArr[1].setScaleY(ywcVar.s);
                    break;
                }
                break;
        }
    }
}
