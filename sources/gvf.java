// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gvf extends due {
    public final /* synthetic */ hvf P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gvf(hvf hvfVar, Context context) {
        super(context);
        this.P = hvfVar;
    }

    @Override // due, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.P.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
