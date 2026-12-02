// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hqc implements RendererCommon.RendererEvents {
    public final /* synthetic */ qqc a;

    public hqc(qqc qqcVar) {
        this.a = qqcVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        ol.d3(new dyb(this, (byte) 29));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        ol.d3(new hya((byte) 12));
    }
}
