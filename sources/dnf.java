// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dnf extends ble {
    public final /* synthetic */ enf P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnf(enf enfVar, Context context) {
        super(context);
        this.P = enfVar;
    }

    @Override // ble, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.P.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
