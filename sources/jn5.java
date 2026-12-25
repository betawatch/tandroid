// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jn5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ kn5 a;

    public jn5(kn5 kn5Var) {
        this.a = kn5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        cn.g3(new w85(this.a, (byte) 17));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cn.g3(new w85(this.a, (byte) 17));
    }
}
