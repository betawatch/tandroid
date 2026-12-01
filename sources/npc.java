// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
