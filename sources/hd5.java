// default package

import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hd5 implements RendererCommon.RendererEvents {
    public final /* synthetic */ id5 a;

    public hd5(id5 id5Var) {
        this.a = id5Var;
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        pm.h3(new c55(this.a, (byte) 13));
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pm.h3(new c55(this.a, (byte) 13));
    }
}
