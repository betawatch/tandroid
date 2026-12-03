// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class phb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hib b;

    public /* synthetic */ phb(hib hibVar, byte b) {
        this.a = b;
        this.b = hibVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hib hibVar = this.b;
        switch (b) {
            case 0:
                hibVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar.l();
                vhb vhbVar = hibVar.s;
                if (vhbVar != null) {
                    vhbVar.invalidate();
                }
                yd6 yd6Var = hibVar.B0;
                if (yd6Var != null) {
                    yd6Var.F((1.0f - hibVar.W) * hibVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar.V = floatValue;
                whb whbVar = hibVar.w;
                if (whbVar != null && floatValue > 0.6f && om5.c && whbVar.a) {
                    whbVar.a(false);
                }
                yd6 yd6Var2 = hibVar.B0;
                if (yd6Var2 != null) {
                    yd6Var2.F((1.0f - hibVar.W) * hibVar.V);
                }
                hibVar.l();
                vhb vhbVar2 = hibVar.s;
                if (vhbVar2 != null) {
                    vhbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                hibVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar.e0 = Utilities.i(hibVar.a0 / pl.M(200.0f), 1.0f, 0.0f);
                xhb xhbVar = hibVar.o0;
                ob8 currentPeerView = xhbVar == null ? null : xhbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                hibVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar.w.invalidate();
                break;
        }
    }
}
