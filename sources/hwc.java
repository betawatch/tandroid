// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hwc extends ywb {
    public final /* synthetic */ iwc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwc(iwc iwcVar, Context context) {
        super(context);
        this.M = iwcVar;
    }

    @Override // ywb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
