// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a30 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a30(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        u3a u3aVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                af0 af0Var = (af0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                af0Var.setScaleX(floatValue);
                af0Var.setScaleY(floatValue);
                if (!z) {
                    af0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    break;
                }
                break;
            case 1:
                lc0 lc0Var = (lc0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lc0Var.n0(false, floatValue2);
                if (z) {
                    cc0 cc0Var = lc0Var.a;
                    cc0Var.x = floatValue2;
                    cc0Var.invalidate();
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
                r26 r26Var = (r26) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r26Var.e = floatValue3;
                if (!z) {
                    r26Var.c.setAlpha(1.0f - floatValue3);
                }
                r26Var.b.invalidate();
                break;
            case 5:
                o77 o77Var = (o77) obj;
                o77Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o77Var.invalidate();
                if (z) {
                    o77Var.requestLayout();
                    break;
                }
                break;
            case 6:
                ta7 ta7Var = (ta7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ta7Var.E = floatValue4;
                ta7Var.H.setAlpha(floatValue4);
                ta7Var.K.setAlpha(ta7Var.E);
                if (!z && (viewGroup = ta7Var.Z) != null) {
                    viewGroup.setAlpha(ta7Var.E);
                }
                ta7Var.F.invalidate();
                ta7Var.G.invalidate();
                break;
            case 7:
                a28 a28Var = (a28) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a28Var.e = floatValue5;
                if (!z) {
                    a28Var.c.setAlpha(1.0f - floatValue5);
                }
                a28Var.b.invalidate();
                break;
            case 8:
                v3a v3aVar = (v3a) obj;
                v3aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v3aVar.b.invalidate();
                v3aVar.c.invalidate();
                if (v3aVar.T) {
                    v3aVar.O.invalidate();
                }
                v3aVar.e();
                TextView textView = v3aVar.E;
                if (textView != null) {
                    textView.setAlpha(v3aVar.s);
                }
                if (!v3aVar.T && (u3aVar = v3aVar.O) != null && u3aVar.getSeekBarWaveform() != null) {
                    i4a seekBarWaveform = v3aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? j63.g : j63.i).getInterpolation(Utilities.i(v3aVar.s * 1.25f, 1.0f, 0.0f));
                    ld2 ld2Var2 = seekBarWaveform.n;
                    if (ld2Var2 != null) {
                        ld2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                odb odbVar = (odb) obj;
                odbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                odbVar.invalidate();
                if (z) {
                    odbVar.requestLayout();
                    break;
                }
                break;
            case 10:
                asb asbVar = (asb) obj;
                asbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ksb ksbVar = asbVar.C;
                if (ksbVar != null) {
                    ksbVar.invalidate();
                }
                gsb gsbVar = asbVar.W;
                if (gsbVar != null && ((ld2) gsbVar).getCurrentMessagesGroup() == null && z) {
                    ((ld2) asbVar.W).setSelectedBackgroundProgress(1.0f - asbVar.U);
                    break;
                }
                break;
            default:
                nsc nscVar = (nsc) obj;
                TextView[] textViewArr = nscVar.h;
                nscVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nscVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - nscVar.s);
                    textViewArr[0].setScaleX(1.0f - nscVar.s);
                    textViewArr[0].setScaleY(1.0f - nscVar.s);
                    textViewArr[1].setAlpha(nscVar.s);
                    textViewArr[1].setScaleX(nscVar.s);
                    textViewArr[1].setScaleY(nscVar.s);
                    break;
                }
                break;
        }
    }
}
