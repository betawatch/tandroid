// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class suc implements RendererCommon.RendererEvents {
    public final /* synthetic */ avc a;

    public suc(avc avcVar) {
        this.a = avcVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.f3(new tlc(this, (byte) 13));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new jxa((byte) 14));
    }
}
