// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class evf extends hue {
    public final /* synthetic */ fvf P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public evf(fvf fvfVar, Context context) {
        super(context);
        this.P = fvfVar;
    }

    @Override // hue, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.P.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
