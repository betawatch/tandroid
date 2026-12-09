// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hkb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zkb b;

    public /* synthetic */ hkb(zkb zkbVar, byte b) {
        this.a = b;
        this.b = zkbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zkb zkbVar = this.b;
        switch (b) {
            case 0:
                zkbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar.l();
                nkb nkbVar = zkbVar.s;
                if (nkbVar != null) {
                    nkbVar.invalidate();
                }
                sf6 sf6Var = zkbVar.B0;
                if (sf6Var != null) {
                    sf6Var.F((1.0f - zkbVar.W) * zkbVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar.V = floatValue;
                okb okbVar = zkbVar.w;
                if (okbVar != null && floatValue > 0.6f && fo5.c && okbVar.a) {
                    okbVar.a(false);
                }
                sf6 sf6Var2 = zkbVar.B0;
                if (sf6Var2 != null) {
                    sf6Var2.F((1.0f - zkbVar.W) * zkbVar.V);
                }
                zkbVar.l();
                nkb nkbVar2 = zkbVar.s;
                if (nkbVar2 != null) {
                    nkbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                zkbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar.e0 = Utilities.i(zkbVar.a0 / bm.M(200.0f), 1.0f, 0.0f);
                pkb pkbVar = zkbVar.o0;
                ie8 currentPeerView = pkbVar == null ? null : pkbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                zkbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar.w.invalidate();
                break;
        }
    }
}
