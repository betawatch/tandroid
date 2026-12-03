// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ue5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ ve5 a;

    public ue5(ve5 ve5Var) {
        this.a = ve5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        ol.d3(new qc5(this.a, (byte) 5));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        ol.d3(new qc5(this.a, (byte) 5));
    }
}
