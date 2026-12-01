// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ae5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ be5 a;

    public ae5(be5 be5Var) {
        this.a = be5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        gl.d3(new tb5(this.a, (byte) 6));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new tb5(this.a, (byte) 6));
    }
}
