// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class foc implements RendererCommon.RendererEvents {
    public final /* synthetic */ noc a;

    public foc(noc nocVar) {
        this.a = nocVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        hl.d3(new y1c(this, (byte) 27));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        hl.d3(new jwa((byte) 12));
    }
}
