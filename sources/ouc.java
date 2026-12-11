// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ouc extends lvb {
    public final /* synthetic */ puc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ouc(puc pucVar, Context context) {
        super(context);
        this.M = pucVar;
    }

    @Override // lvb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
