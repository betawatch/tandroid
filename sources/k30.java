// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        g7a g7aVar;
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
                i56 i56Var = (i56) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i56Var.e = floatValue3;
                if (!z) {
                    i56Var.c.setAlpha(1.0f - floatValue3);
                }
                i56Var.b.invalidate();
                break;
            case 5:
                w97 w97Var = (w97) obj;
                w97Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w97Var.invalidate();
                if (z) {
                    w97Var.requestLayout();
                    break;
                }
                break;
            case 6:
                cd7 cd7Var = (cd7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cd7Var.E = floatValue4;
                cd7Var.H.setAlpha(floatValue4);
                cd7Var.K.setAlpha(cd7Var.E);
                if (!z && (viewGroup = cd7Var.Z) != null) {
                    viewGroup.setAlpha(cd7Var.E);
                }
                cd7Var.F.invalidate();
                cd7Var.G.invalidate();
                break;
            case 7:
                q58 q58Var = (q58) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q58Var.e = floatValue5;
                if (!z) {
                    q58Var.c.setAlpha(1.0f - floatValue5);
                }
                q58Var.b.invalidate();
                break;
            case 8:
                h7a h7aVar = (h7a) obj;
                h7aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7aVar.b.invalidate();
                h7aVar.c.invalidate();
                if (h7aVar.T) {
                    h7aVar.O.invalidate();
                }
                h7aVar.e();
                TextView textView = h7aVar.E;
                if (textView != null) {
                    textView.setAlpha(h7aVar.s);
                }
                if (!h7aVar.T && (g7aVar = h7aVar.O) != null && g7aVar.getSeekBarWaveform() != null) {
                    w7a seekBarWaveform = h7aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? f73.g : f73.i).getInterpolation(Utilities.i(h7aVar.s * 1.25f, 1.0f, 0.0f));
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                yhb yhbVar = (yhb) obj;
                yhbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yhbVar.invalidate();
                if (z) {
                    yhbVar.requestLayout();
                    break;
                }
                break;
            case 10:
                iwb iwbVar = (iwb) obj;
                iwbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                swb swbVar = iwbVar.C;
                if (swbVar != null) {
                    swbVar.invalidate();
                }
                owb owbVar = iwbVar.W;
                if (owbVar != null && ((yd2) owbVar).getCurrentMessagesGroup() == null && z) {
                    ((yd2) iwbVar.W).setSelectedBackgroundProgress(1.0f - iwbVar.U);
                    break;
                }
                break;
            default:
                wwc wwcVar = (wwc) obj;
                TextView[] textViewArr = wwcVar.h;
                wwcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wwcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - wwcVar.s);
                    textViewArr[0].setScaleX(1.0f - wwcVar.s);
                    textViewArr[0].setScaleY(1.0f - wwcVar.s);
                    textViewArr[1].setAlpha(wwcVar.s);
                    textViewArr[1].setScaleX(wwcVar.s);
                    textViewArr[1].setScaleY(wwcVar.s);
                    break;
                }
                break;
        }
    }
}
