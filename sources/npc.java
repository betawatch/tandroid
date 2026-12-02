// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class npc implements RendererCommon.RendererEvents {
    public final /* synthetic */ vpc a;

    public npc(vpc vpcVar) {
        this.a = vpcVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        gl.d3(new lpc(this, (byte) 1));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new oxa((byte) 12));
    }
}
