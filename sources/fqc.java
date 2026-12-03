// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fqc implements RendererCommon.RendererEvents {
    public final /* synthetic */ pqc a;

    public fqc(pqc pqcVar) {
        this.a = pqcVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        ol.d3(new cyb(this, (byte) 28));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
