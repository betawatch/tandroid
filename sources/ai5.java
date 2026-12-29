// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ai5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ bi5 a;

    public ai5(bi5 bi5Var) {
        this.a = bi5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        nm.h3(new s45(this.a, (byte) 17));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        nm.h3(new s45(this.a, (byte) 17));
    }
}
