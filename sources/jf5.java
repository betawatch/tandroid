// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jf5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ kf5 a;

    public jf5(kf5 kf5Var) {
        this.a = kf5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        ul.e3(new dd5(this.a, (byte) 6));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        ul.e3(new dd5(this.a, (byte) 6));
    }
}
