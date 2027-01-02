// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class etf implements RendererCommon.RendererEvents {
    public final /* synthetic */ ktf a;

    public etf(ktf ktfVar) {
        this.a = ktfVar;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        pm.h3(new fpf(this, (byte) 4));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pm.h3(new hja((byte) 16));
    }
}
