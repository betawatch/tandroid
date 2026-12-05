// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class df5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ ef5 a;

    public df5(ef5 ef5Var) {
        this.a = ef5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        pl.e3(new xc5(this.a, (byte) 6));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pl.e3(new xc5(this.a, (byte) 6));
    }
}
