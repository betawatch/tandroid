// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kh5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ lh5 a;

    public kh5(lh5 lh5Var) {
        this.a = lh5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.f3(new wb5(this.a, (byte) 8));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new wb5(this.a, (byte) 8));
    }
}
