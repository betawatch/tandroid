// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a5d implements RendererCommon.RendererEvents {
    public final /* synthetic */ i5d a;

    public a5d(i5d i5dVar) {
        this.a = i5dVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        cm.f3(new noc(this, (byte) 24));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cm.f3(new f5b((byte) 14));
    }
}
