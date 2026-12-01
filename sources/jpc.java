// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jpc implements RendererCommon.RendererEvents {
    public final /* synthetic */ spc a;

    public jpc(spc spcVar) {
        this.a = spcVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        gl.d3(new ixb(this, (byte) 29));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new nxa((byte) 12));
    }
}
