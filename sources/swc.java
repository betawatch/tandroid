// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class swc extends hxb {
    public final /* synthetic */ twc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public swc(twc twcVar, Context context) {
        super(context);
        this.M = twcVar;
    }

    @Override // hxb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
