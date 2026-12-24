// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p9d extends n7c {
    public final /* synthetic */ r9d P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9d(r9d r9dVar, Context context) {
        super(context);
        this.P = r9dVar;
    }

    @Override // n7c, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.P.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
