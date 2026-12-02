// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                xd6 xd6Var = hibVar.B0;
                if (xd6Var != null) {
                    xd6Var.F((1.0f - hibVar.W) * hibVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar.V = floatValue;
                whb whbVar = hibVar.w;
                if (whbVar != null && floatValue > 0.6f && nm5.c && whbVar.a) {
                    whbVar.a(false);
                }
                xd6 xd6Var2 = hibVar.B0;
                if (xd6Var2 != null) {
                    xd6Var2.F((1.0f - hibVar.W) * hibVar.V);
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
                hibVar.e0 = Utilities.i(hibVar.a0 / ol.M(200.0f), 1.0f, 0.0f);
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
