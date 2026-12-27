// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pqe implements RendererCommon.RendererEvents {
    public final /* synthetic */ yqe a;

    public pqe(yqe yqeVar) {
        this.a = yqeVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        an.h3(new g8e(this, (byte) 26));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
