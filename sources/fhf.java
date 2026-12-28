// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fhf implements RendererCommon.RendererEvents {
    public final /* synthetic */ lhf a;

    public fhf(lhf lhfVar) {
        this.a = lhfVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        nm.h3(new ehf(this, (byte) 0));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        nm.h3(new u0b((byte) 12));
    }
}
