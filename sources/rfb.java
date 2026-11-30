// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rfb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jgb b;

    public /* synthetic */ rfb(jgb jgbVar, byte b) {
        this.a = b;
        this.b = jgbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                jgbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar.l();
                xfb xfbVar = jgbVar.s;
                if (xfbVar != null) {
                    xfbVar.invalidate();
                }
                fc6 fc6Var = jgbVar.B0;
                if (fc6Var != null) {
                    fc6Var.F((1.0f - jgbVar.W) * jgbVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar.V = floatValue;
                yfb yfbVar = jgbVar.w;
                if (yfbVar != null && floatValue > 0.6f && vk5.c && yfbVar.a) {
                    yfbVar.a(false);
                }
                fc6 fc6Var2 = jgbVar.B0;
                if (fc6Var2 != null) {
                    fc6Var2.F((1.0f - jgbVar.W) * jgbVar.V);
                }
                jgbVar.l();
                xfb xfbVar2 = jgbVar.s;
                if (xfbVar2 != null) {
                    xfbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                jgbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar.e0 = Utilities.i(jgbVar.a0 / hl.M(200.0f), 1.0f, 0.0f);
                zfb zfbVar = jgbVar.o0;
                t98 currentPeerView = zfbVar == null ? null : zfbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                jgbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar.w.invalidate();
                break;
        }
    }
}
