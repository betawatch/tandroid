// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v40 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v40(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        pfa pfaVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                yg0 yg0Var = (yg0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yg0Var.setScaleX(floatValue);
                yg0Var.setScaleY(floatValue);
                if (!z) {
                    yg0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    break;
                }
                break;
            case 1:
                ie0 ie0Var = (ie0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ie0Var.x0(false, floatValue2);
                if (z) {
                    zd0 zd0Var = ie0Var.a;
                    zd0Var.x = floatValue2;
                    zd0Var.invalidate();
                    break;
                }
                break;
            case 2:
                dg2 dg2Var = (dg2) obj;
                dg2Var.Rb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dg2Var.invalidate();
                if (z && dg2Var.getParent() != null) {
                    ((View) dg2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 3:
                ea3 ea3Var = (ea3) obj;
                ea3Var.y = null;
                ea3Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ea3Var.k();
                ea3Var.l();
                ea3Var.n.setCustomEmojiEnterProgress(Utilities.i(ea3Var.j, 1.0f, 0.0f));
                ea3Var.a.invalidate();
                ea3Var.m.invalidateOutline();
                if (ea3Var.x) {
                    ea3Var.j(z, ea3Var.j);
                    break;
                }
                break;
            case 4:
                ub6 ub6Var = (ub6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ub6Var.e = floatValue3;
                if (!z) {
                    ub6Var.c.setAlpha(1.0f - floatValue3);
                }
                ub6Var.b.invalidate();
                break;
            case 5:
                mg7 mg7Var = (mg7) obj;
                mg7Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg7Var.invalidate();
                if (z) {
                    mg7Var.requestLayout();
                    break;
                }
                break;
            case 6:
                qj7 qj7Var = (qj7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj7Var.H = floatValue4;
                qj7Var.K.setAlpha(floatValue4);
                qj7Var.N.setAlpha(qj7Var.H);
                if (!z && (viewGroup = qj7Var.c0) != null) {
                    viewGroup.setAlpha(qj7Var.H);
                }
                qj7Var.I.invalidate();
                qj7Var.J.invalidate();
                break;
            case 7:
                vc8 vc8Var = (vc8) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vc8Var.e = floatValue5;
                if (!z) {
                    vc8Var.c.setAlpha(1.0f - floatValue5);
                }
                vc8Var.b.invalidate();
                break;
            case 8:
                qfa qfaVar = (qfa) obj;
                qfaVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qfaVar.b.invalidate();
                qfaVar.c.invalidate();
                if (qfaVar.W) {
                    qfaVar.R.invalidate();
                }
                qfaVar.e();
                TextView textView = qfaVar.H;
                if (textView != null) {
                    textView.setAlpha(qfaVar.s);
                }
                if (!qfaVar.W && (pfaVar = qfaVar.R) != null && pfaVar.getSeekBarWaveform() != null) {
                    gga seekBarWaveform = qfaVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? k93.g : k93.i).getInterpolation(Utilities.i(qfaVar.s * 1.25f, 1.0f, 0.0f));
                    dg2 dg2Var2 = seekBarWaveform.n;
                    if (dg2Var2 != null) {
                        dg2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                uqb uqbVar = (uqb) obj;
                uqbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uqbVar.invalidate();
                if (z) {
                    uqbVar.requestLayout();
                    break;
                }
                break;
            case 10:
                g5c g5cVar = (g5c) obj;
                g5cVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q5c q5cVar = g5cVar.C;
                if (q5cVar != null) {
                    q5cVar.invalidate();
                }
                m5c m5cVar = g5cVar.W;
                if (m5cVar != null && ((dg2) m5cVar).getCurrentMessagesGroup() == null && z) {
                    ((dg2) g5cVar.W).setSelectedBackgroundProgress(1.0f - g5cVar.U);
                    break;
                }
                break;
            default:
                i8d i8dVar = (i8d) obj;
                TextView[] textViewArr = i8dVar.h;
                i8dVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8dVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - i8dVar.s);
                    textViewArr[0].setScaleX(1.0f - i8dVar.s);
                    textViewArr[0].setScaleY(1.0f - i8dVar.s);
                    textViewArr[1].setAlpha(i8dVar.s);
                    textViewArr[1].setScaleX(i8dVar.s);
                    textViewArr[1].setScaleY(i8dVar.s);
                    break;
                }
                break;
        }
    }
}
