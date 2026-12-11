// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ng5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ og5 a;

    public ng5(og5 og5Var) {
        this.a = og5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        am.f3(new cb5(this.a, (byte) 7));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        am.f3(new cb5(this.a, (byte) 7));
    }
}
