// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d8d extends g6c {
    public final /* synthetic */ f8d P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8d(f8d f8dVar, Context context) {
        super(context);
        this.P = f8dVar;
    }

    @Override // g6c, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.P.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
