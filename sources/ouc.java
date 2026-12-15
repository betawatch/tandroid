// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ouc implements RendererCommon.RendererEvents {
    public final /* synthetic */ wuc a;

    public ouc(wuc wucVar) {
        this.a = wucVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.f3(new roc(this, (byte) 12));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new gxa((byte) 14));
    }
}
