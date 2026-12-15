// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class quc implements RendererCommon.RendererEvents {
    public final /* synthetic */ yuc a;

    public quc(yuc yucVar) {
        this.a = yucVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.f3(new toc(this, (byte) 12));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new hxa((byte) 14));
    }
}
