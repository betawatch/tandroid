// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tvb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lwb b;

    public /* synthetic */ tvb(lwb lwbVar, byte b) {
        this.a = b;
        this.b = lwbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lwb lwbVar = this.b;
        switch (b) {
            case 0:
                lwbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar.l();
                zvb zvbVar = lwbVar.s;
                if (zvbVar != null) {
                    zvbVar.invalidate();
                }
                fn6 fn6Var = lwbVar.E0;
                if (fn6Var != null) {
                    fn6Var.F((1.0f - lwbVar.Z) * lwbVar.Y);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar.Y = floatValue;
                awb awbVar = lwbVar.w;
                if (awbVar != null && floatValue > 0.6f && dv5.c && awbVar.a) {
                    awbVar.a(false);
                }
                fn6 fn6Var2 = lwbVar.E0;
                if (fn6Var2 != null) {
                    fn6Var2.F((1.0f - lwbVar.Z) * lwbVar.Y);
                }
                lwbVar.l();
                zvb zvbVar2 = lwbVar.s;
                if (zvbVar2 != null) {
                    zvbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                lwbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar.h0 = Utilities.i(lwbVar.d0 / cn.M(200.0f), 1.0f, 0.0f);
                bwb bwbVar = lwbVar.r0;
                jn8 currentPeerView = bwbVar == null ? null : bwbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                lwbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar.w.invalidate();
                break;
        }
    }
}
