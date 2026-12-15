// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nh5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ oh5 a;

    public nh5(oh5 oh5Var) {
        this.a = oh5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.f3(new ra5(this.a, (byte) 9));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new ra5(this.a, (byte) 9));
    }
}
