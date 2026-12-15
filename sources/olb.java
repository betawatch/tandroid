// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class olb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gmb b;

    public /* synthetic */ olb(gmb gmbVar, byte b) {
        this.a = b;
        this.b = gmbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gmb gmbVar = this.b;
        switch (b) {
            case 0:
                gmbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar.l();
                ulb ulbVar = gmbVar.s;
                if (ulbVar != null) {
                    ulbVar.invalidate();
                }
                ng6 ng6Var = gmbVar.B0;
                if (ng6Var != null) {
                    ng6Var.F((1.0f - gmbVar.W) * gmbVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar.V = floatValue;
                vlb vlbVar = gmbVar.w;
                if (vlbVar != null && floatValue > 0.6f && zo5.c && vlbVar.a) {
                    vlbVar.a(false);
                }
                ng6 ng6Var2 = gmbVar.B0;
                if (ng6Var2 != null) {
                    ng6Var2.F((1.0f - gmbVar.W) * gmbVar.V);
                }
                gmbVar.l();
                ulb ulbVar2 = gmbVar.s;
                if (ulbVar2 != null) {
                    ulbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                gmbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar.e0 = Utilities.i(gmbVar.a0 / bm.M(200.0f), 1.0f, 0.0f);
                wlb wlbVar = gmbVar.o0;
                bf8 currentPeerView = wlbVar == null ? null : wlbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                gmbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar.w.invalidate();
                break;
        }
    }
}
