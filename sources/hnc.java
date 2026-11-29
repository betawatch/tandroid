// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hnc implements RendererCommon.RendererEvents {
    public final /* synthetic */ pnc a;

    public hnc(pnc pncVar) {
        this.a = pncVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        hm.c3(new l0c(this, (byte) 27));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        hm.c3(new jva((byte) 11));
    }
}
