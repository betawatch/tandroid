// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d7d extends l5c {
    public final /* synthetic */ e7d P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7d(e7d e7dVar, Context context) {
        super(context);
        this.P = e7dVar;
    }

    @Override // l5c, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.P.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
