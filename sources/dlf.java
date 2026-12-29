// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dlf implements RendererCommon.RendererEvents {
    public final /* synthetic */ jlf a;

    public dlf(jlf jlfVar) {
        this.a = jlfVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        nm.h3(new zff(this, (byte) 8));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        nm.h3(new uua((byte) 16));
    }
}
