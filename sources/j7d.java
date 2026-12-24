// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j7d implements RendererCommon.RendererEvents {
    public final /* synthetic */ r7d a;

    public j7d(r7d r7dVar) {
        this.a = r7dVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        cn.g3(new bpc(this, (byte) 26));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cn.g3(new ccb((byte) 13));
    }
}
