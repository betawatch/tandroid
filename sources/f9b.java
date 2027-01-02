// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class f9b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v9b b;

    public /* synthetic */ f9b(v9b v9bVar, byte b) {
        this.a = b;
        this.b = v9bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v9b v9bVar = this.b;
        switch (b) {
            case 0:
                v9bVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9bVar.l();
                k9b k9bVar = v9bVar.s;
                if (k9bVar != null) {
                    k9bVar.invalidate();
                }
                gb6 gb6Var = v9bVar.E0;
                if (gb6Var != null) {
                    gb6Var.F((1.0f - v9bVar.Z) * v9bVar.Y);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9bVar.Y = floatValue;
                l9b l9bVar = v9bVar.w;
                if (l9bVar != null && floatValue > 0.6f && fk5.c && l9bVar.a) {
                    l9bVar.a(false);
                }
                gb6 gb6Var2 = v9bVar.E0;
                if (gb6Var2 != null) {
                    gb6Var2.F((1.0f - v9bVar.Z) * v9bVar.Y);
                }
                v9bVar.l();
                k9b k9bVar2 = v9bVar.s;
                if (k9bVar2 != null) {
                    k9bVar2.invalidate();
                    break;
                }
                break;
            case 2:
                v9bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9bVar.h0 = Utilities.i(v9bVar.d0 / pm.M(200.0f), 1.0f, 0.0f);
                m9b m9bVar = v9bVar.r0;
                f98 currentPeerView = m9bVar == null ? null : m9bVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                v9bVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9bVar.w.invalidate();
                break;
        }
    }
}
