// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nsc implements RendererCommon.RendererEvents {
    public final /* synthetic */ vsc a;

    public nsc(vsc vscVar) {
        this.a = vscVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        am.f3(new jnc(this, (byte) 9));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        am.f3(new fta((byte) 15));
    }
}
