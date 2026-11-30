// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class keb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cfb b;

    public /* synthetic */ keb(cfb cfbVar, byte b) {
        this.a = b;
        this.b = cfbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cfb cfbVar = this.b;
        switch (b) {
            case 0:
                cfbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar.l();
                qeb qebVar = cfbVar.s;
                if (qebVar != null) {
                    qebVar.invalidate();
                }
                ab6 ab6Var = cfbVar.B0;
                if (ab6Var != null) {
                    ab6Var.F((1.0f - cfbVar.W) * cfbVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar.V = floatValue;
                reb rebVar = cfbVar.w;
                if (rebVar != null && floatValue > 0.6f && rj5.c && rebVar.a) {
                    rebVar.a(false);
                }
                ab6 ab6Var2 = cfbVar.B0;
                if (ab6Var2 != null) {
                    ab6Var2.F((1.0f - cfbVar.W) * cfbVar.V);
                }
                cfbVar.l();
                qeb qebVar2 = cfbVar.s;
                if (qebVar2 != null) {
                    qebVar2.invalidate();
                    break;
                }
                break;
            case 2:
                cfbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar.e0 = Utilities.i(cfbVar.a0 / gl.M(200.0f), 1.0f, 0.0f);
                seb sebVar = cfbVar.o0;
                m88 currentPeerView = sebVar == null ? null : sebVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                cfbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar.w.invalidate();
                break;
        }
    }
}
