// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class orc extends gsb {
    public final /* synthetic */ prc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public orc(prc prcVar, Context context) {
        super(context);
        this.M = prcVar;
    }

    @Override // gsb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
