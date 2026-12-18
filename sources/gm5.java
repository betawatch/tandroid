// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gm5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ hm5 a;

    public gm5(hm5 hm5Var) {
        this.a = hm5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        cm.f3(new ff5(this.a, (byte) 9));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        cm.f3(new ff5(this.a, (byte) 9));
    }
}
