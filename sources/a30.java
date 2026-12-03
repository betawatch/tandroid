// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        t3a t3aVar;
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
                q26 q26Var = (q26) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q26Var.e = floatValue3;
                if (!z) {
                    q26Var.c.setAlpha(1.0f - floatValue3);
                }
                q26Var.b.invalidate();
                break;
            case 5:
                n77 n77Var = (n77) obj;
                n77Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n77Var.invalidate();
                if (z) {
                    n77Var.requestLayout();
                    break;
                }
                break;
            case 6:
                sa7 sa7Var = (sa7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sa7Var.E = floatValue4;
                sa7Var.H.setAlpha(floatValue4);
                sa7Var.K.setAlpha(sa7Var.E);
                if (!z && (viewGroup = sa7Var.Z) != null) {
                    viewGroup.setAlpha(sa7Var.E);
                }
                sa7Var.F.invalidate();
                sa7Var.G.invalidate();
                break;
            case 7:
                z18 z18Var = (z18) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z18Var.e = floatValue5;
                if (!z) {
                    z18Var.c.setAlpha(1.0f - floatValue5);
                }
                z18Var.b.invalidate();
                break;
            case 8:
                u3a u3aVar = (u3a) obj;
                u3aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u3aVar.b.invalidate();
                u3aVar.c.invalidate();
                if (u3aVar.T) {
                    u3aVar.O.invalidate();
                }
                u3aVar.e();
                TextView textView = u3aVar.E;
                if (textView != null) {
                    textView.setAlpha(u3aVar.s);
                }
                if (!u3aVar.T && (t3aVar = u3aVar.O) != null && t3aVar.getSeekBarWaveform() != null) {
                    h4a seekBarWaveform = u3aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? j63.g : j63.i).getInterpolation(Utilities.i(u3aVar.s * 1.25f, 1.0f, 0.0f));
                    ld2 ld2Var2 = seekBarWaveform.n;
                    if (ld2Var2 != null) {
                        ld2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ndb ndbVar = (ndb) obj;
                ndbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ndbVar.invalidate();
                if (z) {
                    ndbVar.requestLayout();
                    break;
                }
                break;
            case 10:
                zrb zrbVar = (zrb) obj;
                zrbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jsb jsbVar = zrbVar.C;
                if (jsbVar != null) {
                    jsbVar.invalidate();
                }
                fsb fsbVar = zrbVar.W;
                if (fsbVar != null && ((ld2) fsbVar).getCurrentMessagesGroup() == null && z) {
                    ((ld2) zrbVar.W).setSelectedBackgroundProgress(1.0f - zrbVar.U);
                    break;
                }
                break;
            default:
                msc mscVar = (msc) obj;
                TextView[] textViewArr = mscVar.h;
                mscVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - mscVar.s);
                    textViewArr[0].setScaleX(1.0f - mscVar.s);
                    textViewArr[0].setScaleY(1.0f - mscVar.s);
                    textViewArr[1].setAlpha(mscVar.s);
                    textViewArr[1].setScaleX(mscVar.s);
                    textViewArr[1].setScaleY(mscVar.s);
                    break;
                }
                break;
        }
    }
}
