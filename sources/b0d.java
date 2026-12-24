// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class b0d extends qzb {
    public final /* synthetic */ c0d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0d(c0d c0dVar, Context context) {
        super(context);
        this.M = c0dVar;
    }

    @Override // qzb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
