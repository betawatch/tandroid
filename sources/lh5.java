// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lh5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ mh5 a;

    public lh5(mh5 mh5Var) {
        this.a = mh5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.f3(new xb5(this.a, (byte) 8));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new xb5(this.a, (byte) 8));
    }
}
