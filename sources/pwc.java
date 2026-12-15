// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pwc extends fxb {
    public final /* synthetic */ qwc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pwc(qwc qwcVar, Context context) {
        super(context);
        this.M = qwcVar;
    }

    @Override // fxb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
