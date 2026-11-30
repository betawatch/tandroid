// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cd5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ dd5 a;

    public cd5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        hl.d3(new ub5(this.a, (byte) 3));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        hl.d3(new ub5(this.a, (byte) 3));
    }
}
