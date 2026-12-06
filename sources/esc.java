// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class esc implements RendererCommon.RendererEvents {
    public final /* synthetic */ msc a;

    public esc(msc mscVar) {
        this.a = mscVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        ul.e3(new unc(this, (byte) 5));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        ul.e3(new eva((byte) 14));
    }
}
