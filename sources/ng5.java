// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ng5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ og5 a;

    public ng5(og5 og5Var) {
        this.a = og5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.f3(new k75(this.a, (byte) 10));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new k75(this.a, (byte) 10));
    }
}
