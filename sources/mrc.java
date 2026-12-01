// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mrc extends esb {
    public final /* synthetic */ nrc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mrc(nrc nrcVar, Context context) {
        super(context);
        this.M = nrcVar;
    }

    @Override // esb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
