// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
