// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oub implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gvb b;

    public /* synthetic */ oub(gvb gvbVar, byte b) {
        this.a = b;
        this.b = gvbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gvb gvbVar = this.b;
        switch (b) {
            case 0:
                gvbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gvbVar.l();
                uub uubVar = gvbVar.s;
                if (uubVar != null) {
                    uubVar.invalidate();
                }
                wm6 wm6Var = gvbVar.E0;
                if (wm6Var != null) {
                    wm6Var.F((1.0f - gvbVar.Z) * gvbVar.Y);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gvbVar.Y = floatValue;
                vub vubVar = gvbVar.w;
                if (vubVar != null && floatValue > 0.6f && su5.c && vubVar.a) {
                    vubVar.a(false);
                }
                wm6 wm6Var2 = gvbVar.E0;
                if (wm6Var2 != null) {
                    wm6Var2.F((1.0f - gvbVar.Z) * gvbVar.Y);
                }
                gvbVar.l();
                uub uubVar2 = gvbVar.s;
                if (uubVar2 != null) {
                    uubVar2.invalidate();
                    break;
                }
                break;
            case 2:
                gvbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gvbVar.h0 = Utilities.i(gvbVar.d0 / an.M(200.0f), 1.0f, 0.0f);
                wub wubVar = gvbVar.r0;
                fm8 currentPeerView = wubVar == null ? null : wubVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                gvbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gvbVar.w.invalidate();
                break;
        }
    }
}
