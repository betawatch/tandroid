// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class df5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ ef5 a;

    public df5(ef5 ef5Var) {
        this.a = ef5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        pm.h3(new u65(this.a, (byte) 14));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pm.h3(new u65(this.a, (byte) 14));
    }
}
