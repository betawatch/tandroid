// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cjb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ujb b;

    public /* synthetic */ cjb(ujb ujbVar, byte b) {
        this.a = b;
        this.b = ujbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ujb ujbVar = this.b;
        switch (b) {
            case 0:
                ujbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar.l();
                ijb ijbVar = ujbVar.s;
                if (ijbVar != null) {
                    ijbVar.invalidate();
                }
                ie6 ie6Var = ujbVar.B0;
                if (ie6Var != null) {
                    ie6Var.F((1.0f - ujbVar.W) * ujbVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar.V = floatValue;
                jjb jjbVar = ujbVar.w;
                if (jjbVar != null && floatValue > 0.6f && vm5.c && jjbVar.a) {
                    jjbVar.a(false);
                }
                ie6 ie6Var2 = ujbVar.B0;
                if (ie6Var2 != null) {
                    ie6Var2.F((1.0f - ujbVar.W) * ujbVar.V);
                }
                ujbVar.l();
                ijb ijbVar2 = ujbVar.s;
                if (ijbVar2 != null) {
                    ijbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                ujbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar.e0 = Utilities.i(ujbVar.a0 / pl.M(200.0f), 1.0f, 0.0f);
                kjb kjbVar = ujbVar.o0;
                wc8 currentPeerView = kjbVar == null ? null : kjbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                ujbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar.w.invalidate();
                break;
        }
    }
}
