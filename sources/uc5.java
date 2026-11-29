// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uc5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ vc5 a;

    public uc5(vc5 vc5Var) {
        this.a = vc5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        hm.c3(new na5(this.a, (byte) 6));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        hm.c3(new na5(this.a, (byte) 6));
    }
}
