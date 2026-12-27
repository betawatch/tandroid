// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cn5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ dn5 a;

    public cn5(dn5 dn5Var) {
        this.a = dn5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        an.h3(new kb5(this.a, (byte) 15));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        an.h3(new kb5(this.a, (byte) 15));
    }
}
