// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        u3a u3aVar;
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
                md2 md2Var = (md2) obj;
                md2Var.Ib = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                md2Var.invalidate();
                if (z && md2Var.getParent() != null) {
                    ((View) md2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 3:
                e73 e73Var = (e73) obj;
                e73Var.y = null;
                e73Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e73Var.k();
                e73Var.l();
                e73Var.n.setCustomEmojiEnterProgress(Utilities.i(e73Var.j, 1.0f, 0.0f));
                e73Var.a.invalidate();
                e73Var.m.invalidateOutline();
                if (e73Var.x) {
                    e73Var.j(z, e73Var.j);
                    break;
                }
                break;
            case 4:
                s26 s26Var = (s26) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s26Var.e = floatValue3;
                if (!z) {
                    s26Var.c.setAlpha(1.0f - floatValue3);
                }
                s26Var.b.invalidate();
                break;
            case 5:
                p77 p77Var = (p77) obj;
                p77Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p77Var.invalidate();
                if (z) {
                    p77Var.requestLayout();
                    break;
                }
                break;
            case 6:
                ua7 ua7Var = (ua7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ua7Var.E = floatValue4;
                ua7Var.H.setAlpha(floatValue4);
                ua7Var.K.setAlpha(ua7Var.E);
                if (!z && (viewGroup = ua7Var.Z) != null) {
                    viewGroup.setAlpha(ua7Var.E);
                }
                ua7Var.F.invalidate();
                ua7Var.G.invalidate();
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
                    seekBarWaveform.L = (z ? k63.g : k63.i).getInterpolation(Utilities.i(v3aVar.s * 1.25f, 1.0f, 0.0f));
                    md2 md2Var2 = seekBarWaveform.n;
                    if (md2Var2 != null) {
                        md2Var2.invalidate();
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
                if (gsbVar != null && ((md2) gsbVar).getCurrentMessagesGroup() == null && z) {
                    ((md2) asbVar.W).setSelectedBackgroundProgress(1.0f - asbVar.U);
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
