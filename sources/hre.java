// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hre extends ipd {
    public final /* synthetic */ ire P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hre(ire ireVar, Context context) {
        super(context);
        this.P = ireVar;
    }

    @Override // ipd, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.P.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
