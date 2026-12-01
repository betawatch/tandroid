// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class be5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ ce5 a;

    public be5(ce5 ce5Var) {
        this.a = ce5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        gl.d3(new kc5(this.a, (byte) 4));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new kc5(this.a, (byte) 4));
    }
}
