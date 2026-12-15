// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        f7a f7aVar;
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
                h56 h56Var = (h56) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h56Var.e = floatValue3;
                if (!z) {
                    h56Var.c.setAlpha(1.0f - floatValue3);
                }
                h56Var.b.invalidate();
                break;
            case 5:
                v97 v97Var = (v97) obj;
                v97Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v97Var.invalidate();
                if (z) {
                    v97Var.requestLayout();
                    break;
                }
                break;
            case 6:
                bd7 bd7Var = (bd7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bd7Var.E = floatValue4;
                bd7Var.H.setAlpha(floatValue4);
                bd7Var.K.setAlpha(bd7Var.E);
                if (!z && (viewGroup = bd7Var.Z) != null) {
                    viewGroup.setAlpha(bd7Var.E);
                }
                bd7Var.F.invalidate();
                bd7Var.G.invalidate();
                break;
            case 7:
                p58 p58Var = (p58) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p58Var.e = floatValue5;
                if (!z) {
                    p58Var.c.setAlpha(1.0f - floatValue5);
                }
                p58Var.b.invalidate();
                break;
            case 8:
                g7a g7aVar = (g7a) obj;
                g7aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g7aVar.b.invalidate();
                g7aVar.c.invalidate();
                if (g7aVar.T) {
                    g7aVar.O.invalidate();
                }
                g7aVar.e();
                TextView textView = g7aVar.E;
                if (textView != null) {
                    textView.setAlpha(g7aVar.s);
                }
                if (!g7aVar.T && (f7aVar = g7aVar.O) != null && f7aVar.getSeekBarWaveform() != null) {
                    v7a seekBarWaveform = g7aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? f73.g : f73.i).getInterpolation(Utilities.i(g7aVar.s * 1.25f, 1.0f, 0.0f));
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                vhb vhbVar = (vhb) obj;
                vhbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vhbVar.invalidate();
                if (z) {
                    vhbVar.requestLayout();
                    break;
                }
                break;
            case 10:
                gwb gwbVar = (gwb) obj;
                gwbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qwb qwbVar = gwbVar.C;
                if (qwbVar != null) {
                    qwbVar.invalidate();
                }
                mwb mwbVar = gwbVar.W;
                if (mwbVar != null && ((yd2) mwbVar).getCurrentMessagesGroup() == null && z) {
                    ((yd2) gwbVar.W).setSelectedBackgroundProgress(1.0f - gwbVar.U);
                    break;
                }
                break;
            default:
                twc twcVar = (twc) obj;
                TextView[] textViewArr = twcVar.h;
                twcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - twcVar.s);
                    textViewArr[0].setScaleX(1.0f - twcVar.s);
                    textViewArr[0].setScaleY(1.0f - twcVar.s);
                    textViewArr[1].setAlpha(twcVar.s);
                    textViewArr[1].setScaleX(twcVar.s);
                    textViewArr[1].setScaleY(twcVar.s);
                    break;
                }
                break;
        }
    }
}
