// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ih5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ jh5 a;

    public ih5(jh5 jh5Var) {
        this.a = jh5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        bm.f3(new ub5(this.a, (byte) 8));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.f3(new ub5(this.a, (byte) 8));
    }
}
