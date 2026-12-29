// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class slb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lmb b;

    public /* synthetic */ slb(lmb lmbVar, byte b) {
        this.a = b;
        this.b = lmbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lmb lmbVar = this.b;
        switch (b) {
            case 0:
                lmbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar.l();
                zlb zlbVar = lmbVar.s;
                if (zlbVar != null) {
                    zlbVar.invalidate();
                }
                wg6 wg6Var = lmbVar.E0;
                if (wg6Var != null) {
                    wg6Var.F((1.0f - lmbVar.Z) * lmbVar.Y);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar.Y = floatValue;
                amb ambVar = lmbVar.w;
                if (ambVar != null && floatValue > 0.6f && hp5.c && ambVar.a) {
                    ambVar.a(false);
                }
                wg6 wg6Var2 = lmbVar.E0;
                if (wg6Var2 != null) {
                    wg6Var2.F((1.0f - lmbVar.Z) * lmbVar.Y);
                }
                lmbVar.l();
                zlb zlbVar2 = lmbVar.s;
                if (zlbVar2 != null) {
                    zlbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                lmbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar.h0 = Utilities.i(lmbVar.d0 / nm.M(200.0f), 1.0f, 0.0f);
                bmb bmbVar = lmbVar.r0;
                tg8 currentPeerView = bmbVar == null ? null : bmbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                lmbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar.w.invalidate();
                break;
        }
    }
}
