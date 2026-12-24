// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nn5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ on5 a;

    public nn5(on5 on5Var) {
        this.a = on5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        cn.g3(new rb5(this.a, (byte) 15));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cn.g3(new rb5(this.a, (byte) 15));
    }
}
