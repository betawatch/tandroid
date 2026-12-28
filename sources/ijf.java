// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ijf extends die {
    public final /* synthetic */ jjf P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijf(jjf jjfVar, Context context) {
        super(context);
        this.P = jjfVar;
    }

    @Override // die, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.P.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
