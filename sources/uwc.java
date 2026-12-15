// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uwc extends jxb {
    public final /* synthetic */ vwc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwc(vwc vwcVar, Context context) {
        super(context);
        this.M = vwcVar;
    }

    @Override // jxb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
