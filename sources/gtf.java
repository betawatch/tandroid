// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gtf implements RendererCommon.RendererEvents {
    public final /* synthetic */ mtf a;

    public gtf(mtf mtfVar) {
        this.a = mtfVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        pm.h3(new tof(this, (byte) 5));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pm.h3(new doa((byte) 16));
    }
}
