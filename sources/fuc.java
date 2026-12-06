// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fuc extends tub {
    public final /* synthetic */ guc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fuc(guc gucVar, Context context) {
        super(context);
        this.M = gucVar;
    }

    @Override // tub, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
