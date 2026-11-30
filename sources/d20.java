// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d20 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d20(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        b2a b2aVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                de0 de0Var = (de0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                de0Var.setScaleX(floatValue);
                de0Var.setScaleY(floatValue);
                if (!z) {
                    de0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    break;
                }
                break;
            case 1:
                ob0 ob0Var = (ob0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ob0Var.m0(false, floatValue2);
                if (z) {
                    fb0 fb0Var = ob0Var.a;
                    fb0Var.x = floatValue2;
                    fb0Var.invalidate();
                    break;
                }
                break;
            case 2:
                fc2 fc2Var = (fc2) obj;
                fc2Var.Fb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fc2Var.invalidate();
                if (z && fc2Var.getParent() != null) {
                    ((View) fc2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 3:
                p53 p53Var = (p53) obj;
                p53Var.y = null;
                p53Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p53Var.k();
                p53Var.l();
                p53Var.n.setCustomEmojiEnterProgress(Utilities.i(p53Var.j, 1.0f, 0.0f));
                p53Var.a.invalidate();
                p53Var.m.invalidateOutline();
                if (p53Var.x) {
                    p53Var.j(z, p53Var.j);
                    break;
                }
                break;
            case 4:
                z06 z06Var = (z06) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z06Var.e = floatValue3;
                if (!z) {
                    z06Var.c.setAlpha(1.0f - floatValue3);
                }
                z06Var.b.invalidate();
                break;
            case 5:
                w57 w57Var = (w57) obj;
                w57Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w57Var.invalidate();
                if (z) {
                    w57Var.requestLayout();
                    break;
                }
                break;
            case 6:
                z87 z87Var = (z87) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z87Var.E = floatValue4;
                z87Var.H.setAlpha(floatValue4);
                z87Var.K.setAlpha(z87Var.E);
                if (!z && (viewGroup = z87Var.Z) != null) {
                    viewGroup.setAlpha(z87Var.E);
                }
                z87Var.F.invalidate();
                z87Var.G.invalidate();
                break;
            case 7:
                f08 f08Var = (f08) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f08Var.e = floatValue5;
                if (!z) {
                    f08Var.c.setAlpha(1.0f - floatValue5);
                }
                f08Var.b.invalidate();
                break;
            case 8:
                c2a c2aVar = (c2a) obj;
                c2aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c2aVar.b.invalidate();
                c2aVar.c.invalidate();
                if (c2aVar.T) {
                    c2aVar.O.invalidate();
                }
                c2aVar.e();
                TextView textView = c2aVar.E;
                if (textView != null) {
                    textView.setAlpha(c2aVar.s);
                }
                if (!c2aVar.T && (b2aVar = c2aVar.O) != null && b2aVar.getSeekBarWaveform() != null) {
                    p2a seekBarWaveform = c2aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? v43.g : v43.i).getInterpolation(Utilities.i(c2aVar.s * 1.25f, 1.0f, 0.0f));
                    fc2 fc2Var2 = seekBarWaveform.n;
                    if (fc2Var2 != null) {
                        fc2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                rbb rbbVar = (rbb) obj;
                rbbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rbbVar.invalidate();
                if (z) {
                    rbbVar.requestLayout();
                    break;
                }
                break;
            case 10:
                zpb zpbVar = (zpb) obj;
                zpbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jqb jqbVar = zpbVar.C;
                if (jqbVar != null) {
                    jqbVar.invalidate();
                }
                fqb fqbVar = zpbVar.W;
                if (fqbVar != null && ((fc2) fqbVar).getCurrentMessagesGroup() == null && z) {
                    ((fc2) zpbVar.W).setSelectedBackgroundProgress(1.0f - zpbVar.U);
                    break;
                }
                break;
            default:
                nqc nqcVar = (nqc) obj;
                TextView[] textViewArr = nqcVar.h;
                nqcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - nqcVar.s);
                    textViewArr[0].setScaleX(1.0f - nqcVar.s);
                    textViewArr[0].setScaleY(1.0f - nqcVar.s);
                    textViewArr[1].setAlpha(nqcVar.s);
                    textViewArr[1].setScaleX(nqcVar.s);
                    textViewArr[1].setScaleY(nqcVar.s);
                    break;
                }
                break;
        }
    }
}
