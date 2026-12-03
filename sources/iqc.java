// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class iqc implements RendererCommon.RendererEvents {
    public final /* synthetic */ qqc a;

    public iqc(qqc qqcVar) {
        this.a = qqcVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        pl.e3(new hqc(this, (byte) 0));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pl.e3(new hya((byte) 12));
    }
}
