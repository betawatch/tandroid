// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class oeb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ efb b;

    public /* synthetic */ oeb(efb efbVar, byte b) {
        this.a = b;
        this.b = efbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        efb efbVar = this.b;
        switch (b) {
            case 0:
                efbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar.l();
                teb tebVar = efbVar.s;
                if (tebVar != null) {
                    tebVar.invalidate();
                }
                id6 id6Var = efbVar.E0;
                if (id6Var != null) {
                    id6Var.F((1.0f - efbVar.Z) * efbVar.Y);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar.Y = floatValue;
                ueb uebVar = efbVar.w;
                if (uebVar != null && floatValue > 0.6f && dm5.c && uebVar.a) {
                    uebVar.a(false);
                }
                id6 id6Var2 = efbVar.E0;
                if (id6Var2 != null) {
                    id6Var2.F((1.0f - efbVar.Z) * efbVar.Y);
                }
                efbVar.l();
                teb tebVar2 = efbVar.s;
                if (tebVar2 != null) {
                    tebVar2.invalidate();
                    break;
                }
                break;
            case 2:
                efbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar.h0 = Utilities.i(efbVar.d0 / pm.M(200.0f), 1.0f, 0.0f);
                veb vebVar = efbVar.r0;
                xb8 currentPeerView = vebVar == null ? null : vebVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                efbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar.w.invalidate();
                break;
        }
    }
}
