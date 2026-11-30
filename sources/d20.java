// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        u0a u0aVar;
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
                ob0Var.l0(false, floatValue2);
                if (z) {
                    fb0 fb0Var = ob0Var.a;
                    fb0Var.x = floatValue2;
                    fb0Var.invalidate();
                    break;
                }
                break;
            case 2:
                ec2 ec2Var = (ec2) obj;
                ec2Var.Fb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ec2Var.invalidate();
                if (z && ec2Var.getParent() != null) {
                    ((View) ec2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 3:
                n53 n53Var = (n53) obj;
                n53Var.y = null;
                n53Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n53Var.k();
                n53Var.l();
                n53Var.n.setCustomEmojiEnterProgress(Utilities.i(n53Var.j, 1.0f, 0.0f));
                n53Var.a.invalidate();
                n53Var.m.invalidateOutline();
                if (n53Var.x) {
                    n53Var.j(z, n53Var.j);
                    break;
                }
                break;
            case 4:
                wz5 wz5Var = (wz5) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wz5Var.e = floatValue3;
                if (!z) {
                    wz5Var.c.setAlpha(1.0f - floatValue3);
                }
                wz5Var.b.invalidate();
                break;
            case 5:
                u47 u47Var = (u47) obj;
                u47Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u47Var.invalidate();
                if (z) {
                    u47Var.requestLayout();
                    break;
                }
                break;
            case 6:
                x77 x77Var = (x77) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x77Var.E = floatValue4;
                x77Var.H.setAlpha(floatValue4);
                x77Var.K.setAlpha(x77Var.E);
                if (!z && (viewGroup = x77Var.Z) != null) {
                    viewGroup.setAlpha(x77Var.E);
                }
                x77Var.F.invalidate();
                x77Var.G.invalidate();
                break;
            case 7:
                yy7 yy7Var = (yy7) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yy7Var.e = floatValue5;
                if (!z) {
                    yy7Var.c.setAlpha(1.0f - floatValue5);
                }
                yy7Var.b.invalidate();
                break;
            case 8:
                v0a v0aVar = (v0a) obj;
                v0aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v0aVar.b.invalidate();
                v0aVar.c.invalidate();
                if (v0aVar.T) {
                    v0aVar.O.invalidate();
                }
                v0aVar.e();
                TextView textView = v0aVar.E;
                if (textView != null) {
                    textView.setAlpha(v0aVar.s);
                }
                if (!v0aVar.T && (u0aVar = v0aVar.O) != null && u0aVar.getSeekBarWaveform() != null) {
                    i1a seekBarWaveform = v0aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? t43.g : t43.i).getInterpolation(Utilities.i(v0aVar.s * 1.25f, 1.0f, 0.0f));
                    ec2 ec2Var2 = seekBarWaveform.n;
                    if (ec2Var2 != null) {
                        ec2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                jab jabVar = (jab) obj;
                jabVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jabVar.invalidate();
                if (z) {
                    jabVar.requestLayout();
                    break;
                }
                break;
            case 10:
                rob robVar = (rob) obj;
                robVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bpb bpbVar = robVar.C;
                if (bpbVar != null) {
                    bpbVar.invalidate();
                }
                xob xobVar = robVar.W;
                if (xobVar != null && ((ec2) xobVar).getCurrentMessagesGroup() == null && z) {
                    ((ec2) robVar.W).setSelectedBackgroundProgress(1.0f - robVar.U);
                    break;
                }
                break;
            default:
                dpc dpcVar = (dpc) obj;
                TextView[] textViewArr = dpcVar.h;
                dpcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dpcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - dpcVar.s);
                    textViewArr[0].setScaleX(1.0f - dpcVar.s);
                    textViewArr[0].setScaleY(1.0f - dpcVar.s);
                    textViewArr[1].setAlpha(dpcVar.s);
                    textViewArr[1].setScaleX(dpcVar.s);
                    textViewArr[1].setScaleY(dpcVar.s);
                    break;
                }
                break;
        }
    }
}
