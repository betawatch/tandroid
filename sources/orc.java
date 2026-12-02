// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
