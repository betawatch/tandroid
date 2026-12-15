// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class amb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smb b;

    public /* synthetic */ amb(smb smbVar, byte b) {
        this.a = b;
        this.b = smbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        smb smbVar = this.b;
        switch (b) {
            case 0:
                smbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                smbVar.l();
                gmb gmbVar = smbVar.s;
                if (gmbVar != null) {
                    gmbVar.invalidate();
                }
                sg6 sg6Var = smbVar.B0;
                if (sg6Var != null) {
                    sg6Var.F((1.0f - smbVar.W) * smbVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                smbVar.V = floatValue;
                hmb hmbVar = smbVar.w;
                if (hmbVar != null && floatValue > 0.6f && ep5.c && hmbVar.a) {
                    hmbVar.a(false);
                }
                sg6 sg6Var2 = smbVar.B0;
                if (sg6Var2 != null) {
                    sg6Var2.F((1.0f - smbVar.W) * smbVar.V);
                }
                smbVar.l();
                gmb gmbVar2 = smbVar.s;
                if (gmbVar2 != null) {
                    gmbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                smbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                smbVar.e0 = Utilities.i(smbVar.a0 / bm.M(200.0f), 1.0f, 0.0f);
                imb imbVar = smbVar.o0;
                hf8 currentPeerView = imbVar == null ? null : imbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                smbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                smbVar.w.invalidate();
                break;
        }
    }
}
